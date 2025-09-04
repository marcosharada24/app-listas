package br.edu.fatecpg.lista_filmes

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FilmeAdapter(private val filmes: List<Filme>) : RecyclerView.Adapter<FilmeAdapter.FilmeViewHolder>() {

    // ViewHolder para armazenar as views do item
    class FilmeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.edt_titulo_filme)  // ID para o título do filme
        val generoComedia: TextView = itemView.findViewById(R.id.cb_comedia)  // ID para o gênero de comédia
        val generoDrama: TextView = itemView.findViewById(R.id.cb_drama)      // ID para o gênero de drama
        val avaliacao: TextView = itemView.findViewById(R.id.sb_avaliacao)    // ID para a avaliação
    }

    // Criação da ViewHolder quando a célula é criada
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmeViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_main, parent, false)  // Layout do item da lista
        return FilmeViewHolder(itemView)
    }

    // Vinculação dos dados do filme ao item da lista
    override fun onBindViewHolder(holder: FilmeViewHolder, position: Int) {
        val filme = filmes[position]  // Acessando o filme na posição correta
        holder.titulo.text = filme.titulo  // Atribuindo o título do filme
        holder.generoComedia.text = if (filme.genero.contains("Comédia")) "Comédia" else ""
        holder.generoDrama.text = if (filme.genero.contains("Drama")) "Drama" else ""
        holder.avaliacao.text = "Avaliação: ${filme.avaliacao}/10"  // Exibindo a avaliação
    }

    // Retorna o número total de itens na lista
    override fun getItemCount(): Int {
        return filmes.size
    }
}
