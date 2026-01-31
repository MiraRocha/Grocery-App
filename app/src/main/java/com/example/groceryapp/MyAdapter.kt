package com.example.groceryapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

//Adapter em RyclerView é uma classe que atua como uma ponte de dados entre o RecyclerView e o seu utilizador.

class MyAdapter(val itemsList: ArrayList<ItemModel>) : RecyclerView.Adapter<MyAdapter.MyViewHolder>(){

    // A palavra-chave inner é usada para indicar que essa classe é uma classe interna
    // o que significa que ela está aninhada em outra classe e essa outra classe é o MyAdapter.


    //ViewHolder: holding references to the views for a single
    //item in the 'RecyclerView'
    //itemView: represents the view for a single item in RV
    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        var itemImg: ImageView
        var itemTitle: TextView
        var itemDesc: TextView

        init {
            itemImg = itemView.findViewById(R.id.imageView)
            itemTitle = itemView.findViewById(R.id.title_txt)
            itemDesc = itemView.findViewById(R.id.description_text)

            itemView.setOnClickListener {
                Toast.makeText(itemView.context, "You choose: ${itemsList[adapterPosition].name}",
                    Toast.LENGTH_SHORT).show()
            }

        }

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        // chamado quando o RV precisa de uma nova instância de ViewHolder
        // inflar o layout para um único item e devolver um novo VH
        // viewGroup: é a view pai à qual a nova view será associada
        //            depois de ser ligada aos seus dados
        // viewType: em muitos casos podes ter apenas um tipo de view
        //           usado para distingir entre diferentes tipos de view

        // Este código é um padrão comum para inflar o layout para exibir os meio de inflar o layout para um único item
        // no RecyclerView dentro do suporte de exibição Oncreate
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_layout, parent, false)
        return MyViewHolder(v)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        // associa os dados a um ViewHolder numa posição específica
        holder.itemTitle.setText(itemsList[position].name)
        holder.itemDesc.setText(itemsList[position].desc)
        holder.itemImg.setImageResource(itemsList[position].img)

    }

    override fun getItemCount(): Int {
        // devolve o número total de itens existentes no conjunto de dados
        return itemsList.size
    }

}