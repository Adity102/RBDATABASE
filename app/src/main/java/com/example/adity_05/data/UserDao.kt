package com.example.adity_05.data // এই ফাইলটি কোন ফোল্ডারে (প্যাকেজ) আছে তা নির্দেশ করছে।

import androidx.room.* // Room ডাটাবেসের সব ফাংশনালিটি (যেমন @Dao, @Insert) ইমপোর্ট করা হয়েছে।
import kotlinx.coroutines.flow.Flow // ডাটাবেসের ডেটা রিয়েল-টাইমে আপডেট পাওয়ার জন্য Flow ব্যবহার করা হয়েছে।

@Dao // রুমকে জানানো হচ্ছে যে এটি একটি Data Access Object (DAO) যা ডাটাবেস অপারেশনের নিয়ম ঠিক করে।
interface UserDao { // ডাটাবেসের কাজগুলো করার জন্য একটি ইন্টারফেস।

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    // নতুন ইউজার যোগ করার জন্য। যদি একই আইডি দিয়ে কেউ থাকে, তবে এটি রিপ্লেস করে দেবে।
    suspend fun insertUser(user: User)

    @Update // পুরনো কোনো ইউজারের তথ্য (যেমন ফোন বা ঠিকানা) পরিবর্তন করার জন্য।
    suspend fun updateUser(user: User)

    @Delete // ডাটাবেস থেকে কোনো নির্দিষ্ট ইউজারকে মুছে ফেলার জন্য।
    suspend fun deleteUser(user: User)

    @Query("select * from user_table order by id asc")
    // সব ইউজারকে আইডির ছোট থেকে বড় (ASC) ক্রমে খুঁজে বের করার জন্য।
    fun getAllUsers(): Flow<List<User>>

    @Query("""select * from user_table 
        where name like '%' || :search || '%'
        or email like '%' || :search || '%'
        or address like '%' || :search || '%'
        or phoneNumber like '%' || :search || '%'
        order by id desc
    """)
    // ইউজার যদি নাম, ইমেইল, ঠিকানা বা ফোন দিয়ে সার্চ করে, তবে এটি সেই তথ্যগুলো খুঁজে বের করবে।
    // '%' || :search || '%' মানে হলো প্রথম ৩ অক্ষর, শেষ ৩ অক্ষর বা মাঝখানের যেকোনো অংশ দিয়ে সার্চ কাজ করবে।
    fun searchUsers(search: String): Flow<List<User>>

    @Query("SELECT * FROM user_table ORDER BY name ASC")
    // সর্টিং রিকয়ারমেন্ট: ইউজারদের নাম অনুযায়ী A-Z ক্রমে সাজাবে।
    fun getUsersByNameAsc(): Flow<List<User>>

    @Query("SELECT * FROM user_table ORDER BY name DESC")
    // সর্টিং রিকয়ারমেন্ট: ইউজারদের নাম অনুযায়ী Z-A ক্রমে সাজাবে।
    fun getUsersByNameDesc(): Flow<List<User>>

    @Query("SELECT * FROM user_table ORDER BY id DESC")
    // সর্টিং রিকয়ারমেন্ট: সবচেয়ে নতুন (Latest) ইউজারকে আগে দেখাবে।
    fun getUsersByLatest(): Flow<List<User>>

    @Query("SELECT * FROM user_table ORDER BY id ASC")
    // সর্টিং রিকয়ারমেন্ট: সবচেয়ে পুরনো (Oldest) ইউজারকে আগে দেখাবে।
    fun getUsersByOldest(): Flow<List<User>>
}