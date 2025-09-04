package br.edu.fatecpg.lista_filmes

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FilmeAdapter
    private val moviesList = mutableListOf<Filme>()

    @SuppressLint("NotifyDataSetChanged")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Habilitando Edge-to-Edge para uma interface de tela cheia
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializando o RecyclerView com o novo ID
        recyclerView = findViewById(R.id.rv_exibir_filmes) // Atualizado o ID
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = FilmeAdapter(moviesList)
        recyclerView.adapter = adapter

        // Inicializando os componentes da interface
        val edtTituloFilme: EditText = findViewById(R.id.edt_titulo_filme)
        val cbComedia: CheckBox = findViewById(R.id.cb_comedia)
        val cbDrama: CheckBox = findViewById(R.id.cb_drama)
        val sbAvaliacao: SeekBar = findViewById(R.id.sb_avaliacao)
        val tvAvaliacao: TextView = findViewById(R.id.txt_exibir_avaliacao)
        val btnAddFilme: Button = findViewById(R.id.btn_adicionar_filme)

        // Atualizando a avaliação enquanto o SeekBar é movido
        sbAvaliacao.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            @SuppressLint("SetTextI18n")
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                tvAvaliacao.text = "Avaliação: $progress"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Ação do botão "Adicionar Filme"
        btnAddFilme.setOnClickListener {
            val titulo = edtTituloFilme.text.toString()
            val generos = mutableListOf<String>()

            // Verificando os gêneros selecionados
            if (cbComedia.isChecked) generos.add("Comédia")
            if (cbDrama.isChecked) generos.add("Drama")

            val avaliacao = sbAvaliacao.progress

            // Verifica se o título foi preenchido
            if (titulo.isNotEmpty() && generos.isNotEmpty()) {
                // Adicionando filme à lista
                val filme = Filme(titulo, generos, avaliacao)
                moviesList.add(filme)

                // Atualizando o RecyclerView
                adapter.notifyDataSetChanged()

                // Limpando os campos para adicionar outro filme
                edtTituloFilme.text.clear()
                cbComedia.isChecked = false
                cbDrama.isChecked = false
                sbAvaliacao.progress = 0
            } else {
                // Mostra um alerta caso o título ou gênero não tenha sido preenchido
                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
