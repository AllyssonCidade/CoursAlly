package com.example.coursally.repository

import com.example.coursally.model.Items
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import okhttp3.Callback

class Repository {
    private val database = FirebaseDatabase.getInstance().reference

    fun getPopularCourses(callback: (List<Items>) -> Unit) {
        database.child("Items").addListenerForSingleValueEvent(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {
                val itemsList = mutableListOf<Items>()

                for (itemSnapshot in snapshot.children) {
                    val item = itemSnapshot.getValue(Items::class.java)
                    item?.let { itemsList.add(it) }
                }
                callback(itemsList)
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }
}