package es.etg.dam.pmdm.basededatosarg

import android.R
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import es.etg.dam.pmdm.basededatosarg.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        lateinit var database: ClienteDatabase
        const val DATABASE_NAME = "cliente-db"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = Room.databaseBuilder(
            this,
            ClienteDatabase::class.java,
            DATABASE_NAME
        ).build()
    }

    fun guardar(view: View) {
        val nombre = binding.etNombre.text.toString()
        val apellidos = binding.etApellidos.text.toString()

        val cliente = ClienteEntity(
            nombre = nombre,
            apellidos = apellidos
        )

        CoroutineScope(Dispatchers.IO).launch {
            database.clienteDao().insert(cliente)
        }
    }

    fun mostrar(view: View) {
        val adapter = ArrayAdapter<String>(
            this,
            R.layout.simple_list_item_1,
            ArrayList()
        )

        binding.lvListado.adapter = adapter

        CoroutineScope(Dispatchers.IO).launch {
            val clientes = database.clienteDao().getAll()
            val datos = clientes.map {
                "${it.nombre} ${it.apellidos}"
            }

            withContext(Dispatchers.Main) {
                adapter.clear()
                adapter.addAll(datos)
                adapter.notifyDataSetChanged()
            }
        }
    }
}
