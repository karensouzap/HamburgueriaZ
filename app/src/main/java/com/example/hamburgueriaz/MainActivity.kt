package com.example.hamburgueriaz

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var quantidade = 1
    private val precoBase = 20

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nomeEditText = findViewById<EditText>(R.id.nomeEditText)
        val baconCheckBox = findViewById<CheckBox>(R.id.baconCheckBox)
        val queijoCheckBox = findViewById<CheckBox>(R.id.queijoCheckBox)
        val onionCheckBox = findViewById<CheckBox>(R.id.onionCheckBox)
        val subtrairButton = findViewById<Button>(R.id.subtrairButton)
        val somarButton = findViewById<Button>(R.id.somarButton)
        val quantidadeTextView = findViewById<TextView>(R.id.quantidadeTextView)
        val valorTextView = findViewById<TextView>(R.id.valorTextView)
        val resumoTextView = findViewById<TextView>(R.id.resumoTextView)
        val enviarButton = findViewById<Button>(R.id.enviarButton)

        fun atualizarPreco() {
            var precoTotal = precoBase
            if (baconCheckBox.isChecked) precoTotal += 2
            if (queijoCheckBox.isChecked) precoTotal += 2
            if (onionCheckBox.isChecked) precoTotal += 3
            precoTotal *= quantidade
            valorTextView.text = "Preço total: R$${precoTotal}"
        }

        fun atualizarResumo() {
            val nome = nomeEditText.text.toString()
            val adicionais = mutableListOf<String>()
            if (baconCheckBox.isChecked) adicionais.add("Bacon")
            if (queijoCheckBox.isChecked) adicionais.add("Queijo")
            if (onionCheckBox.isChecked) adicionais.add("Onion Rings")
            val resumo = "Nome: $nome\nQuantidade: $quantidade\nAdicionais: ${if (adicionais.isEmpty()) "Nenhum" else adicionais.joinToString(", ")}"
            resumoTextView.text = resumo
        }

        somarButton.setOnClickListener {
            quantidade++
            quantidadeTextView.text = quantidade.toString()
            atualizarPreco()
            atualizarResumo()
        }

        subtrairButton.setOnClickListener {
            if (quantidade > 1) {
                quantidade--
                quantidadeTextView.text = quantidade.toString()
                atualizarPreco()
                atualizarResumo()
            }
        }

        baconCheckBox.setOnCheckedChangeListener { _, _ -> atualizarPreco(); atualizarResumo() }
        queijoCheckBox.setOnCheckedChangeListener { _, _ -> atualizarPreco(); atualizarResumo() }
        onionCheckBox.setOnCheckedChangeListener { _, _ -> atualizarPreco(); atualizarResumo() }

        enviarButton.setOnClickListener {
            val assunto = "Pedido HamburgueriaZ"
            val corpo = resumoTextView.text.toString()
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_SUBJECT, assunto)
                putExtra(Intent.EXTRA_TEXT, corpo)
            }
            startActivity(emailIntent)
        }

        atualizarPreco()
        atualizarResumo()
    }
}
