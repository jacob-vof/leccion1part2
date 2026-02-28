package com.example.leccion1part2

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.leccion1part2.databinding.WordItemListBinding

class WordAdapter

    (private val mwordList: MutableList<String?>): RecyclerView.Adapter<WordAdapter.WordViewHolder>()
{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {
        val mBinding = WordItemListBinding.inflate(LayoutInflater.from(parent.getContext()),parent,false)
        return WordViewHolder(mBinding)

    }

    override fun onBindViewHolder(holder: WordViewHolder, position: Int
    ) {

        val elemento = mwordList.get(position)
        holder.textView.setText(elemento)

    }

    override fun getItemCount(): Int {

        return mwordList.size
    }


    inner class WordViewHolder(mBinding: WordItemListBinding) :
        RecyclerView.ViewHolder(mBinding.getRoot()) {

        val textView: TextView

        init {

            textView = mBinding.textView

        }

    }
}