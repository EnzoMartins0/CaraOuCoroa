package com.example.caraoucoroa

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random


class MainActivity : AppCompatActivity() {

    private lateinit var imageViewMoeda: ImageView
    private lateinit var textResultado: TextView
    private lateinit var textPlacar: TextView
    private lateinit var btnCara: Button
    private lateinit var btnCoroa: Button
    private lateinit var btnReset: Button

    private var caraCount = 0
    private var coroaCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageViewMoeda = findViewById(R.id.imageViewMoeda)
        textResultado  = findViewById(R.id.textResultado)
        textPlacar     = findViewById(R.id.textPlacar)
        btnCara        = findViewById(R.id.btnCara)
        btnCoroa       = findViewById(R.id.btnCoroa)
        btnReset       = findViewById(R.id.btnReset)

        atualizarPlacar()

        btnCara.setOnClickListener  { jogar("Cara")  }
        btnCoroa.setOnClickListener { jogar("Coroa") }

        btnReset.setOnClickListener {
            caraCount  = 0
            coroaCount = 0
            atualizarPlacar()
            textResultado.text = "Escolha Cara ou Coroa!"
            imageViewMoeda.setImageResource(R.drawable.logo)
        }
    }

    private fun jogar(escolha: String) {
        // Lança a moeda
        val resultado = if (Random.nextBoolean()) "Cara" else "Coroa"

        // Atualiza a imagem
        if (resultado == "Cara") {
            imageViewMoeda.setImageResource(R.drawable.moeda_cara)
            caraCount++
        } else {
            imageViewMoeda.setImageResource(R.drawable.moeda_coroa)
            coroaCount++
        }

        // Mensagem de resultado
        if (escolha == resultado) {
            textResultado.text = "🎉 $resultado! Você acertou!"
        } else {
            textResultado.text = "😬 $resultado! Você errou!"
        }

        atualizarPlacar()
    }

    private fun atualizarPlacar() {
        textPlacar.text = "Cara: $caraCount  |  Coroa: $coroaCount"
    }
}