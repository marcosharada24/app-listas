package br.edu.fatecpg.lista_filmes

data class Filme(
    val titulo: String,
    val genero: List<String>,
    val avaliacao: Int
)
