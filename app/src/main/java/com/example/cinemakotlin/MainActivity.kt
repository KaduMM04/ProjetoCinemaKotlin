package com.example.cinemakotlin

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {


    private val movieList = mutableListOf<Movie>()
    private lateinit var movieAdapter: MovieAdapter
    private var nextId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. CONFIGURA A LISTA (RecyclerView)
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        movieAdapter = MovieAdapter(movieList,
            onEditClick = { movie -> showEditDialog(movie) },
            onDeleteClick = { movie -> deleteMovie(movie) }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = movieAdapter

        // 2. CONFIGURA O BOTÃO DE SALVAR FILME
        val edtTitle: TextInputEditText = findViewById(R.id.edtTitle)
        val edtGenre: TextInputEditText = findViewById(R.id.edtGenre)
        val btnAdd: MaterialButton = findViewById(R.id.btnAdd)

        btnAdd.setOnClickListener {
            val title = edtTitle.text.toString().trim()
            val genre = edtGenre.text.toString().trim()

            if (title.isNotEmpty() && genre.isNotEmpty()) {
                salvarFilme(title, genre)
                edtTitle.text?.clear()
                edtGenre.text?.clear()
                edtTitle.requestFocus()
            }
        }
    }

    private fun salvarFilme(title: String, genre: String) {
        val movie = Movie(id = nextId++, title = title, genre = genre)
        movieList.add(movie)
        movieAdapter.notifyItemInserted(movieList.size - 1)
    }
    private fun deleteMovie(movie: Movie) {
        val position = movieList.indexOf(movie)
        if (position != -1) {
            movieList.removeAt(position)
            movieAdapter.notifyItemRemoved(position)
        }
    }

    private fun showEditDialog(movie: Movie) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_edit_movie, null)
        val edtDialogTitle: TextInputEditText = dialogView.findViewById(R.id.edtDialogTitle)
        val edtDialogGenre: TextInputEditText = dialogView.findViewById(R.id.edtDialogGenre)

        edtDialogTitle.setText(movie.title)
        edtDialogGenre.setText(movie.genre)

        AlertDialog.Builder(this)
            .setTitle("Editar Filme")
            .setView(dialogView)
            .setPositiveButton("Salvar") { _, _ ->
                val newTitle =
                    edtDialogTitle.text.toString().trim()
                val newGenre = edtDialogGenre.text.toString().trim()
                if (newTitle.isNotEmpty() && newGenre.isNotEmpty()) {
                    atualizarFilme(movie, newTitle, newGenre)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun atualizarFilme(movie: Movie, newTitle: String, newGenre: String) {
        val position = movieList.indexOf(movie)
        if (position != -1) {
            movieList[position].title = newTitle
            movieList[position].genre = newGenre
            movieAdapter.notifyItemChanged(position)
        }
    }
}