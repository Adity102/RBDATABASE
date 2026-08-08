package com.example.adity_05.ui // এটি ui ফোল্ডারে অবস্থিত।

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.adity_05.R
import com.example.adity_05.data.User
import com.example.adity_05.databinding.ItemUserBinding

// StudentAdapter থেকে নাম পরিবর্তন করে UserAdapter করা হয়েছে।
// এটি RecyclerView.Adapter কে এক্সটেন্ড করে এবং UserViewHolder ব্যবহার করে।
class UserAdapter(
    private val onEditClick: (User) -> Unit, // এডিট বাটনে ক্লিক করলে কী হবে তার ফাংশন।
    private val onDeleteClick: (User) -> Unit // ডিলিট বাটনে ক্লিক করলে কী হবে তার ফাংশন।
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    // ইউজারের লিস্টটি এখানে জমা থাকে। শুরুতে এটি খালি থাকে।
    private var userList = emptyList<User>()

    // এটি লিস্টের প্রতিটি আইটেমের জন্য নতুন ভিউ হোল্ডার তৈরি করে।
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        // ViewBinding ব্যবহার করে item_user.xml লেআউটটি ইন ফ্লেট (Inflate) করা হচ্ছে।
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    // স্ক্রিনে যখন কোনো নির্দিষ্ট পজিশনের ডেটা দেখানোর প্রয়োজন হয়, তখন এটি কল হয়।
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position] // পজিশন অনুযায়ী ইউজারকে বের করা হচ্ছে।
        holder.bind(user) // ভিউ হোল্ডারের মাধ্যমে ডেটা বাইন্ড করা হচ্ছে।
    }

    // লিস্টে মোট কয়টি আইটেম আছে তা ডাটাবেসকে জানায়।
    override fun getItemCount(): Int = userList.size

    // ভিউমডেল থেকে নতুন ডেটা আসলে এই ফাংশনটি দিয়ে লিস্ট আপডেট করা হয়।
    fun submitList(list: List<User>) {
        userList = list // নতুন লিস্টটি সেট করা হচ্ছে।
        notifyDataSetChanged() // লিস্ট যে পরিবর্তন হয়েছে তা অ্যাডাপ্টারকে জানানো হচ্ছে (স্যারের স্টাইল)।
    }

    // ইনার ক্লাস যা প্রতিটি ইউজারের কার্ড বা রো (Row) কে রিপ্রেজেন্ট করে।
    inner class UserViewHolder(private val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User) {
            // স্যারের স্টাইলে আইডি নেমিং কনভেনশন (txtName, txtEmail) ব্যবহার করা হয়েছে।
            binding.txtName.text = user.name
            binding.txtEmail.text = "Email: ${user.email}"
            binding.txtPhone.text = "Phone: ${user.phoneNumber}"
            binding.txtAge.text = "Age: ${user.age}"
            binding.txtAddress.text = "Addr: ${user.address}"

            // --- প্রিমিয়াম অবতার স্টাইলিং (রিকয়ারমেন্ট অনুযায়ী) ---
            // নামের প্রথম অক্ষর বের করে বড় হাতের অক্ষরে রূপান্তর করা হচ্ছে।
            val initial = user.name.firstOrNull()?.uppercase() ?: "?"
            binding.txtAvatarInitial.text = initial

            // ১০টি প্রিমিয়াম রঙের লিস্ট।
            val avatarColors = listOf(
                R.color.avatar_1, R.color.avatar_2, R.color.avatar_3, R.color.avatar_4, R.color.avatar_5,
                R.color.avatar_6, R.color.avatar_7, R.color.avatar_8, R.color.avatar_9, R.color.avatar_10
            )
            // নামের হ্যাশ কোড ব্যবহার করে প্রতিবার একই নামের জন্য একই রঙ নিশ্চিত করা হচ্ছে।
            val colorRes = avatarColors[Math.abs(user.name.hashCode()) % avatarColors.size]
            binding.txtAvatarInitial.backgroundTintList = ContextCompat.getColorStateList(itemView.context, colorRes)

            // এডিট এবং ডিলিট বাটনের ক্লিক লিসেনার সেট করা হচ্ছে।
            binding.btnEdit.setOnClickListener { onEditClick(user) }
            binding.btnDelete.setOnClickListener { onDeleteClick(user) }
        }
    }
}