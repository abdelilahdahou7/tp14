package ma.enset.tp14.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ma.enset.tp14.R
import ma.enset.tp14.model.Compte

class CompteAdapter(
    private var comptes: List<Compte>,
    private val onDeleteClick: (Long) -> Unit
) : RecyclerView.Adapter<CompteAdapter.CompteViewHolder>() {

    class CompteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textId: TextView = itemView.findViewById(R.id.textId)
        val textSolde: TextView = itemView.findViewById(R.id.textSolde)
        val textType: TextView = itemView.findViewById(R.id.textType)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_compte, parent, false)
        return CompteViewHolder(view)
    }

    override fun onBindViewHolder(holder: CompteViewHolder, position: Int) {
        val compte = comptes[position]
        holder.textId.text = "ID: ${compte.id}"
        holder.textSolde.text = "${compte.solde} DH"
        holder.textType.text = "Type: ${compte.type}"

        holder.btnDelete.setOnClickListener {
            compte.id?.let { id -> onDeleteClick(id) }
        }
    }

    override fun getItemCount() = comptes.size
    
    fun updateList(newList: List<Compte>) {
        comptes = newList
        notifyDataSetChanged()
    }
}
