package br.edu.fatecpg.lista_tarefas

data class Tarefa(
    val nome: String,
    val descricao: String,  // Corrigi o erro de digitação de "decricao" para "descricao"
    var status: String
)
