package com.example.aplikasisederhana

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val inputSetoran : EditText = findViewById(R.id.setoran)
        val inputBunga : EditText = findViewById(R.id.Bunga)
        val inputWaktu : EditText = findViewById(R.id.waktu)
        val potonganPajak : EditText = findViewById(R.id.pajak)
        val btnGenerate : Button = findViewById(R.id.button)
        val result : TextView = findViewById(R.id.textView)

        btnGenerate.setOnClickListener {
            val setoranStr  = inputSetoran.text.toString()
            val bungaStr  = inputBunga.text.toString()
            val waktuStr  = inputWaktu.text.toString()

            if (setoranStr.isEmpty()) {
                inputSetoran.error = "Masukan Setoran yang Valid"
                return@setOnClickListener
            }
            if (bungaStr.isEmpty()) {
                inputBunga.error = "Masukan Bunga yang Valid"
                return@setOnClickListener
            }
            if (waktuStr.isEmpty()){
                inputWaktu.error = "Masukan Waktu yang Valid"
                return@setOnClickListener
            }

            val setoran : Double = setoranStr.toDouble()
            val bunga : Double = bungaStr.toDouble() / 100.0
            val waktu : Double = waktuStr.toDouble()

            var bungaKotor = setoran * bunga * (waktu/12)
            val pajak = bungaKotor * 0.20
            val bungaBersih = bungaKotor - pajak
            val total = setoran + bungaBersih
            val bungaFormat = "%,.0f".format(bungaBersih).replace(",", ".")
            val pajakFormat = "%,.0f".format(pajak).replace(",", ".")
            val totalFormat = "%,.0f".format(total).replace(",", ".")
            result.text = "Total Bunga Bersih Deposito Anda adalah Rp $bungaFormat\nSaldo Anda: Rp $totalFormat"
            potonganPajak.setText(pajakFormat.toString())
        }
    }
}