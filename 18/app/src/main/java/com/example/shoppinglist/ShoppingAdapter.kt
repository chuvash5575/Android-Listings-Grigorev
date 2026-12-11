package com.example.shoppinglist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.shoppinglist.databinding.ItemShoppingBinding

class ShoppingAdapter(
    private val onToggle: (ShoppingItem) -> Unit,
    private val onDelete: (ShoppingItem) -> Unit
) : RecyclerView.Adapter<ShoppingAdapter.ItemViewHolder>() {

    private val items = mutableListOf<ShoppingItem>()

    class ItemViewHolder(
        val binding: ItemShoppingBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ItemViewHolder {
        val binding = ItemShoppingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ItemViewHolder,
        position: Int
    ) {
        val item = items[position]
        val binding = holder.binding

        binding.tvName.text = item.name
        binding.cbBought.setOnCheckedChangeListener(null)
        binding.cbBought.isChecked = item.bought
        binding.tvName.alpha = if (item.bought) 0.4f else 1f

        binding.cbBought.setOnCheckedChangeListener { _, _ ->
            onToggle(item)
        }

        binding.btnDelete.setOnClickListener {
            onDelete(item)
        }
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newItems: List<ShoppingItem>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}