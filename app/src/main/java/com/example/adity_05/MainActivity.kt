package com.example.adity_05

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.adity_05.data.SortType
import com.example.adity_05.data.User
import com.example.adity_05.data.UserDatabase
import com.example.adity_05.data.UserRepository
import com.example.adity_05.databinding.ActivityMainBinding
import com.example.adity_05.databinding.DialogUserBinding
import com.example.adity_05.ui.UserAdapter
import com.example.adity_05.ui.UserViewModel
import com.example.adity_05.ui.UserViewModelFactory
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: UserViewModel by viewModels {
        val database = UserDatabase.getDatabase(applicationContext)
        val repository = UserRepository(database.userDao())
        UserViewModelFactory(repository)
    }

    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearch()
        setupSortSpinner()
        setupAddButton()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = UserAdapter(
            onEditClick = { user -> showUserDialog(user) },
            onDeleteClick = { user -> viewModel.delete(user) }
        )
        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.setSearchQuery(s?.toString() ?: "")
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupSortSpinner() {
        val sortOptions = SortType.entries.map { it.displayName }
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, sortOptions)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerSort.adapter = spinnerAdapter

        binding.spinnerSort.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                viewModel.setSortType(SortType.entries[position])
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupAddButton() {
        binding.fabAddUser.setOnClickListener {
            showUserDialog()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.users.collectLatest { users ->
                adapter.submitList(users)
                binding.tvEmptyState.visibility = if (users.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    private fun showUserDialog(user: User? = null) {
        val dialogBinding = DialogUserBinding.inflate(layoutInflater)
        
        user?.let {
            dialogBinding.tvDialogTitle.text = "Update Profile"
            dialogBinding.etName.setText(it.name)
            dialogBinding.etEmail.setText(it.email)
            dialogBinding.etPhone.setText(it.phoneNumber)
            dialogBinding.etAddress.setText(it.address)
            dialogBinding.etAge.setText(it.age.toString())
        } ?: run {
            dialogBinding.tvDialogTitle.text = "Add New User"
        }

        val dialog = MaterialAlertDialogBuilder(this)
            .setView(dialogBinding.root)
            .setPositiveButton("Save", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val name = dialogBinding.etName.text.toString()
                val email = dialogBinding.etEmail.text.toString()
                val phone = dialogBinding.etPhone.text.toString()
                val address = dialogBinding.etAddress.text.toString()
                val age = dialogBinding.etAge.text.toString().toIntOrNull() ?: 0

                if (name.isNotBlank()) {
                    val newUser = User(
                        id = user?.id ?: 0,
                        name = name,
                        email = email,
                        address = address,
                        phoneNumber = phone,
                        age = age
                    )
                    if (user == null) {
                        viewModel.insert(newUser)
                    } else {
                        viewModel.update(newUser)
                    }
                    dialog.dismiss()
                } else {
                    dialogBinding.etName.error = "Name is required"
                }
            }
        }
        dialog.show()
    }
}
