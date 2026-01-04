package ma.enset.tp14

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ma.enset.tp14.adapter.CompteAdapter

class MainActivity : AppCompatActivity() {
    
    private lateinit var adapter: CompteAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var btnRefresh: Button
    private lateinit var btnAdd: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        btnRefresh = findViewById(R.id.buttonRefresh)
        btnAdd = findViewById(R.id.buttonAdd)

        adapter = CompteAdapter(listOf()) { id ->
            deleteCompte(id)
        }
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnRefresh.setOnClickListener { loadComptes() }
        
        btnAdd.setOnClickListener { 
            createCompte(Math.random() * 10000, "EPARGNE") 
        }

        loadComptes()
    }

    private fun loadComptes() {
        CoroutineScope(Dispatchers.IO).launch {
            val comptes = SoapClient.getComptes()
            withContext(Dispatchers.Main) {
                adapter.updateList(comptes)
                Toast.makeText(this@MainActivity, "Comptes chargés : ${comptes.size}", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun createCompte(solde: Double, type: String) {
        CoroutineScope(Dispatchers.IO).launch {
            SoapClient.saveCompte(solde, type)
            withContext(Dispatchers.Main) {
                Toast.makeText(this@MainActivity, "Compte créé", Toast.LENGTH_SHORT).show()
                loadComptes() 
            }
        }
    }
    
    private fun deleteCompte(id: Long) {
        CoroutineScope(Dispatchers.IO).launch {
            SoapClient.deleteCompte(id)
            withContext(Dispatchers.Main) {
                Toast.makeText(this@MainActivity, "Compte supprimé", Toast.LENGTH_SHORT).show()
                loadComptes()
            }
        }
    }
}
