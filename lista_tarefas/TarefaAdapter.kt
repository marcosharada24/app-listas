import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.lista_tarefas.R
import br.edu.fatecpg.lista_tarefas.Tarefa

class TarefaAdapter(
    private val tarefas: MutableList<Tarefa>, // Usar MutableList para permitir alterações
    private val onConcluirClick: (Tarefa) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.TarefaViewHolder>() {

    inner class TarefaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNomeTarefa: TextView = itemView.findViewById(R.id.edt_nome_tarefa)
        val tvDescricaoTarefa: TextView = itemView.findViewById(R.id.edt_descricao_tarefa)
        val tvStatusTarefa: TextView = itemView.findViewById(R.id.edt_status_tarefa)
        val btnConcluirTarefa: Button = itemView.findViewById(R.id.btn_adicionar_tarefa)

        init {
            // Ao clicar no botão, mudamos o status da tarefa
            btnConcluirTarefa.setOnClickListener {
                val tarefa = tarefas[adapterPosition]
                onConcluirClick(tarefa) // Função chamada para mudar o status
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarefaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.activity_main, parent, false)
        return TarefaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TarefaViewHolder, position: Int) {
        val tarefa = tarefas[position]
        holder.tvNomeTarefa.text = tarefa.nome
        holder.tvDescricaoTarefa.text = tarefa.descricao
        holder.tvStatusTarefa.text = "Status: ${tarefa.status}"

        // Alterar cor de status com base na tarefa estar concluída ou não
        if (tarefa.status == "Concluída") {
            holder.tvStatusTarefa.setTextColor(holder.itemView.context.getColor(android.R.color.holo_green_dark))
        } else {
            holder.tvStatusTarefa.setTextColor(holder.itemView.context.getColor(android.R.color.holo_red_dark))
        }
    }

    override fun getItemCount(): Int = tarefas.size
}
