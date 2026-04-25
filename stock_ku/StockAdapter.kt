package com.ilham.stock_ku

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class StockAdapter(
    private val context: Context,
    private val stockList: ArrayList<Barang>
) : BaseAdapter() {

    private val inflater = LayoutInflater.from(context)

    override fun getCount(): Int = stockList.size

    override fun getItem(position: Int): Any = stockList[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val holder: ViewHolder
        val view: View

        if (convertView == null) {
            view = inflater.inflate(R.layout.list_item_stock, parent, false)
            holder = ViewHolder()
            holder.tvKodeBarang = view.findViewById(R.id.tvKodeBarang)
            holder.tvNamaBarang = view.findViewById(R.id.tvNamaBarang)
            holder.tvQty = view.findViewById(R.id.tvQty)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val item = stockList[position]
        holder.tvKodeBarang.text = "Kode: ${item.kode}"
        holder.tvNamaBarang.text = item.nama
        holder.tvQty.text = item.qty

        return view
    }

    private class ViewHolder {
        lateinit var tvKodeBarang: TextView
        lateinit var tvNamaBarang: TextView
        lateinit var tvQty: TextView
    }
}