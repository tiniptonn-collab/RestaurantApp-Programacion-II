package com.example.restaurantapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurantapp.model.Mesa
import com.example.restaurantapp.model.Plato
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Modelos
    private lateinit var pastelChoclo: Plato
    private lateinit var cazuela: Plato
    private lateinit var mesa: Mesa

    // Formato CLP
    private val formatoCLP: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ===== MODELOS =====
        pastelChoclo = Plato("Pastel de Choclo", 12000)
        cazuela = Plato("Cazuela", 10000)
        mesa = Mesa(listOf(pastelChoclo, cazuela))

        // ===== VIEWS =====
        val edtChoclo = findViewById<EditText>(R.id.edtChoclo)
        val edtCazuela = findViewById<EditText>(R.id.edtCazuela)

        val txtSubtotalChoclo = findViewById<TextView>(R.id.txtSubtotalChoclo)
        val txtSubtotalCazuela = findViewById<TextView>(R.id.txtSubtotalCazuela)

        val txtTotalSin = findViewById<TextView>(R.id.txtTotalSin)
        val txtPropina = findViewById<TextView>(R.id.txtPropina)
        val txtTotalFinal = findViewById<TextView>(R.id.txtTotalFinal)

        val switchPropina = findViewById<Switch>(R.id.switchPropina)

        // ===== LISTENERS =====
        edtChoclo.addTextChangedListener(simpleTextWatcher { texto ->
            pastelChoclo.cantidad = texto.toIntOrNull() ?: 0
            actualizarPantalla(
                txtSubtotalChoclo,
                txtSubtotalCazuela,
                txtTotalSin,
                txtPropina,
                txtTotalFinal,
                switchPropina.isChecked
            )
        })

        edtCazuela.addTextChangedListener(simpleTextWatcher { texto ->
            cazuela.cantidad = texto.toIntOrNull() ?: 0
            actualizarPantalla(
                txtSubtotalChoclo,
                txtSubtotalCazuela,
                txtTotalSin,
                txtPropina,
                txtTotalFinal,
                switchPropina.isChecked
            )
        })

        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            actualizarPantalla(
                txtSubtotalChoclo,
                txtSubtotalCazuela,
                txtTotalSin,
                txtPropina,
                txtTotalFinal,
                isChecked
            )
        }

        // Inicial
        actualizarPantalla(
            txtSubtotalChoclo,
            txtSubtotalCazuela,
            txtTotalSin,
            txtPropina,
            txtTotalFinal,
            switchPropina.isChecked
        )
    }

    private fun actualizarPantalla(
        txtSubtotalChoclo: TextView,
        txtSubtotalCazuela: TextView,
        txtTotalSin: TextView,
        txtPropina: TextView,
        txtTotalFinal: TextView,
        incluirPropina: Boolean
    ) {
        // Subtotales
        txtSubtotalChoclo.text = formatoCLP.format(pastelChoclo.subtotal())
        txtSubtotalCazuela.text = formatoCLP.format(cazuela.subtotal())

        // Totales
        val totalSin = mesa.totalSinPropina()
        val propina = if (incluirPropina) mesa.propina10() else 0
        val totalFinal = totalSin + propina

        txtTotalSin.text = "Total sin propina: ${formatoCLP.format(totalSin)}"
        txtPropina.text = "Propina: ${formatoCLP.format(propina)}"
        txtTotalFinal.text = "Total final: ${formatoCLP.format(totalFinal)}"
    }

    private fun simpleTextWatcher(onChange: (String) -> Unit): TextWatcher {
        return object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                onChange(s?.toString()?.trim() ?: "")
            }
        }
    }
}