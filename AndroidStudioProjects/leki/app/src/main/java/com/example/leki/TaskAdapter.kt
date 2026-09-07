package com.example.leki

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView


class TaskAdapter(private val Tasklist: ArrayList<Tasks>) : BaseAdapter() {

    override fun getCount(): Int {
        return Tasklist.size;
    }

    override fun getItem(p0: Int): Any? {
        return Tasklist[p0]
    }

    override fun getItemId(p0: Int): Long {
        return p0.toLong()
    }

    override fun getView(p0: Int, p1: View?, p2: ViewGroup?): View? {
        val view = LayoutInflater.from(p2?.context).inflate(R.layout.item_zadanie,p2,false)

        val textNazwa = view.findViewById<TextView>(R.id.textNazwa)
        val textData = view.findViewById<TextView>(R.id.textData)

        val task = Tasklist[p0]

        textNazwa.text = task.nazwa
        textData.text = task.data

        return view
    }

}