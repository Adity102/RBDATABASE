package com.example.adity_05.data

import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) { // এটি কনস্ট্রাক্টরে UserDao গ্রহণ করে।

    // সব ইউজারকে খুঁজে বের করার প্রপার্টি।
    val allUsers : Flow<List<User>> = userDao.getAllUsers()

    // নতুন ইউজার সেভ করার জন্য DAO-এর insertUser কল করে।
    suspend fun insert(user: User){
        userDao.insertUser(user)
    }

    // ইউজারের তথ্য আপডেট করার জন্য।
    suspend fun update(user: User){
        userDao.updateUser(user)
    }

    // ইউজার ডিলিট করার জন্য।
    suspend fun delete(user: User){
        userDao.deleteUser(user)
    }

    // সার্চ ফাংশনালিটি হ্যান্ডেল করার জন্য।
    fun searchUsers(search: String): Flow<List<User>> {
        return userDao.searchUsers(search)
    }

    // সর্টিং মেথডগুলো সরাসরি DAO থেকে রিপোজিটরিতে নিয়ে আসা হয়েছে।
    fun getUsersByNameAsc() = userDao.getUsersByNameAsc()
    fun getUsersByNameDesc() = userDao.getUsersByNameDesc()
    fun getUsersByLatest() = userDao.getUsersByLatest()
    fun getUsersByOldest() = userDao.getUsersByOldest()
}