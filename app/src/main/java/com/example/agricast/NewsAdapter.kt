package com.example.agricast

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class NewsAdapter(private val context: NewsActivity, private val list: ArrayList<NewsItem>) : BaseAdapter() {
    override fun getCount(): Int = list.size
    override fun getItem(position: Int): Any = list[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.news_item, parent, false)

        val title = view.findViewById<TextView>(R.id.newsTitle)
        val desc = view.findViewById<TextView>(R.id.newsDesc)

        val item = list[position]
        title.text = item.title
        desc.text = item.desc

        return view
    }
}
