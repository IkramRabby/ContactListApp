package com.rabby.contactlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.rabby.contactlist.databinding.ItemContactBinding

class ContactAdapter(
    private val contacts : List<Contact>,
) :  RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(
        val binding: ItemContactBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ItemContactBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,false
        )
        return ContactViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactViewHolder,position: Int) {
        val contact = contacts[position]

        holder.binding.UserName.text = contact.name
        holder.binding.userNumber.text = contact.number

    }

    override fun getItemCount(): Int {return contacts.size}
}