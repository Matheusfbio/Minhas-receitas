package com.br.myreceive.presentation.ui.recipe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.br.myreceive.databinding.ItemRecipeBinding
import com.br.myreceive.domain.model.RecipeDomain

class RecipeAdapter: ListAdapter<RecipeDomain, RecipeAdapter.ViewHolder>(DiffCallback()) {
    val click: (RecipeDomain) -> Unit = {}
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder = ViewHolder(
        ItemRecipeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
    )

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemRecipeBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: RecipeDomain) {
            binding.tvTitle.text = item.title
        }
    }
}
 
class DiffCallback : DiffUtil.ItemCallback<RecipeDomain>() {
    override fun areItemsTheSame(oldItem: RecipeDomain, newItem: RecipeDomain) = oldItem == newItem
    override fun areContentsTheSame(oldItem: RecipeDomain, newItem: RecipeDomain) = oldItem.id == newItem.id
}