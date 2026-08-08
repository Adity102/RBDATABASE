package com.example.adity_05.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// @Database অ্যানোটেশন দিয়ে ডাটাবেসের কনফিগারেশন করা হয়েছে।
// entities = [User::class] মানে এই ডাটাবেসে User টেবিলটি থাকবে।
// version = 1 হলো ডাটাবেসের বর্তমান সংস্করণ।
@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class UserDatabase : RoomDatabase() { // এটি RoomDatabase ক্লাসকে এক্সটেন্ড করে।

    // DAO ইন্টারফেসকে ডাটাবেসের সাথে কানেক্ট করার জন্য এই ফাংশন।
    abstract fun userDao(): UserDao

    companion object { // এটি একটি Singleton প্যাটার্ন যাতে পুরো অ্যাপে ডাটাবেসের একটিই অবজেক্ট থাকে।
        @Volatile
        private var INSTANCE: UserDatabase? = null

        // ডাটাবেস অবজেক্ট তৈরি বা রিটার্ন করার মেইন ফাংশন।
        fun getDatabase(context: Context): UserDatabase {
            // যদি আগে থেকে অবজেক্ট তৈরি থাকে তবে সেটিই দেবে, না থাকলে নতুন তৈরি করবে।
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    UserDatabase::class.java,
                    "user_database" // এটিই হলো আপনার ডাটাবেস ফাইলের নাম।
                )
                    .fallbackToDestructiveMigration() // ভার্সন পরিবর্তনের সময় পুরনো ডাটা মুছে নতুন স্কিমা তৈরি করবে।
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}