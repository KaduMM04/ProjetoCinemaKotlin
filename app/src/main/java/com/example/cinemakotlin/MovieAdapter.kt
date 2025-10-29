package com.example.cinemakotlin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class MovieAdapter(
    private val movies: List<Movie>,
    private val onEditClick: (Movie) -> Unit,
    private val onDeleteClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    // Contém as referências para as Views de cada item da lista (o card de filme).
    class MovieViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titleTextView: TextView = view.findViewById(R.id.textTitle)
        val genreTextView: TextView = view.findViewById(R.id.textGenre)
        val editButton: MaterialButton = view.findViewById(R.id.btnEdit)
        val deleteButton: MaterialButton = view.findViewById(R.id.btnDelete)
    }

    // Cria uma nova View para um item da lista (infla o XML do item).
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    // Conecta os dados de um filme específico à View.
    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]
        holder.titleTextView.text = movie.title
        holder.genreTextView.text = movie.genre
        holder.editButton.setOnClickListener { onEditClick(movie) }
        holder.deleteButton.setOnClickListener { onDeleteClick(movie) }
    }

    // Retorna a quantidade total de itens na lista.
    override fun getItemCount() = movies.size
}