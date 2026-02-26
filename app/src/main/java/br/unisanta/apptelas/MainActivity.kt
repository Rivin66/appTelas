package br.unisanta.apptelas


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val rootView = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val editTitulo = findViewById<EditText>(R.id.edt_nome)
        val editAutor = findViewById<EditText>(R.id.edt_autor)
        val editAno = findViewById<EditText>(R.id.edt_ano)
        val btnCadastrar = findViewById<Button>(R.id.button)
        val setaAvancar = findViewById<ImageView>(R.id.fab_avanca) // Sua seta de avançar


        fun irParaSegundaTela() {
            val intent = Intent(this, SegundaActivity::class.java)
            intent.putExtra("TITULO", editTitulo.text.toString())
            intent.putExtra("AUTOR", editAutor.text.toString())
            intent.putExtra("ANO", editAno.text.toString())
            startActivity(intent)
        }


        btnCadastrar.setOnClickListener { irParaSegundaTela() }


        setaAvancar.setOnClickListener { irParaSegundaTela() }
    }
}