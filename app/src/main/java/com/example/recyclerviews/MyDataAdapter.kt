package com.example.recyclerviews

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviews.model.Post

class MyDataAdapter(private val data:List<Post>): RecyclerView.Adapter<MyDataVH> {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyDataVH {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(holder: MyDataVH, position: Int) {
        TODO("Not yet implemented")
    }
}