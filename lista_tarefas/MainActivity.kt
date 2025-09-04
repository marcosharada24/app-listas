package br.edu.fatecpg.lista_tarefas

import TarefaAdapter
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tarefaAdapter: TarefaAdapter
    private val tarefasList = mutableListOf<Tarefa>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configurar RecyclerView
        recyclerView = findViewById(R.id.rv_tarefas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Inicializando o Adapter
        tarefaAdapter = TarefaAdapter(tarefasList) { tarefa ->
            // Quando o botão "Concluir" é clicado, alteramos o status da tarefa
            tarefa.status = "Concluída"
            tarefaAdapter.notifyDataSetChanged() // Atualiza o RecyclerView
        }
        recyclerView.adapter = tarefaAdapter

        // Encontrando os componentes de UI
        val edtNomeTarefa: EditText = findViewById(R.id.edt_nome_tarefa)
        val edtDescricaoTarefa: EditText = findViewById(R.id.edt_descricao_tarefa)
        val btnAdicionarTarefa: Button = findViewById(R.id.btn_adicionar_tarefa)

        // Lógica para adicionar tarefa
        btnAdicionarTarefa.setOnClickListener {
            val nome = edtNomeTarefa.text.toString()
            val descricao = edtDescricaoTarefa.text.toString()

            // Verificar se o nome e a descrição foram preenchidos
            if (nome.isNotEmpty() && descricao.isNotEmpty()) {
                val novaTarefa = Tarefa(nome, descricao, "Pendente")
                tarefasList.add(novaTarefa) // Adiciona tarefa à lista
                tarefaAdapter.notifyItemInserted(tarefasList.size - 1) // Notifica o RecyclerView para atualizar

                // Limpar os campos após adicionar
                edtNomeTarefa.text.clear()
                edtDescricaoTarefa.text.clear()
            } else {
                // Alerta caso algum campo esteja vazio
                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
