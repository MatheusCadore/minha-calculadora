package meu.projeto.minhacalculadora

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity

class CalculadoraActivity : AppCompatActivity() {

    private lateinit var editOperandoA: EditText
    private lateinit var editOperandoB: EditText

    private lateinit var btnSomar: Button
    private lateinit var btnSubtrair: Button
    private lateinit var btnMultiplicar: Button
    private lateinit var btnDividir: Button
    private lateinit var btnCompartilhar: Button

    private lateinit var textResultado: TextView

    private var mensagemCompartilhar = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculadora)

        // Componentes do XML
        editOperandoA = findViewById(R.id.editOperandoA)
        editOperandoB = findViewById(R.id.editOperandoB)

        btnSomar = findViewById(R.id.btnSomar)
        btnSubtrair = findViewById(R.id.btnSubtrair)
        btnMultiplicar = findViewById(R.id.btnMultiplicar)
        btnDividir = findViewById(R.id.btnDividir)
        btnCompartilhar = findViewById(R.id.btnCompartilhar)

        textResultado = findViewById(R.id.textResultado)

        // Estado inicial
        atualizarBotoes()
        btnCompartilhar.visibility = View.GONE

        // Detecta alterações
        val textWatcher = object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                atualizarBotoes()

                // Oculta resultado anterior
                textResultado.text = "-"
                btnCompartilhar.visibility = View.GONE
                mensagemCompartilhar = ""
            }

            override fun afterTextChanged(s: Editable?) {}
        }

        editOperandoA.addTextChangedListener(textWatcher)
        editOperandoB.addTextChangedListener(textWatcher)

        btnSomar.setOnClickListener {
            calcular("+")
        }

        btnSubtrair.setOnClickListener {
            calcular("-")
        }

        btnMultiplicar.setOnClickListener {
            calcular("*")
        }

        btnDividir.setOnClickListener {
            calcular("/")
        }

        // Compartilhamentar Resultado
        btnCompartilhar.setOnClickListener {
            compartilharResultado()
        }
    }

    // Habilita ou desabilita os botões
    private fun atualizarBotoes() {

        val a = editOperandoA.text.toString()
        val b = editOperandoB.text.toString()

        val habilitar = a.isNotBlank() && b.isNotBlank()

        btnSomar.isEnabled = habilitar
        btnSubtrair.isEnabled = habilitar
        btnMultiplicar.isEnabled = habilitar
        btnDividir.isEnabled = habilitar
    }


    private fun calcular(operacao: String) {

        val a = editOperandoA.text.toString().toDoubleOrNull()
        val b = editOperandoB.text.toString().toDoubleOrNull()

        if (a == null || b == null) {
            textResultado.text = "Valores inválidos"
            btnCompartilhar.visibility = View.GONE
            mensagemCompartilhar = ""
            return
        }

        if (operacao == "/" && b == 0.0) {
            textResultado.text = "Não é possível dividir por zero"
            btnCompartilhar.visibility = View.GONE
            mensagemCompartilhar = ""
            return
        }

        val resultado = when (operacao) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> a / b
            else -> return
        }

        val operadorTexto = when (operacao) {
            "+" -> "mais"
            "-" -> "menos"
            "*" -> "vezes"
            "/" -> "dividido por"
            else -> ""
        }

        // Formata números
        fun formatar(numero: Double): String {
            return numero.toBigDecimal()
                .stripTrailingZeros()
                .toPlainString()
        }

        val valorA = formatar(a)
        val valorB = formatar(b)
        val valorResultado = formatar(resultado)

        textResultado.text = valorResultado

        mensagemCompartilhar =
            "Oi! Você sabia que $valorA $operadorTexto " +
                    "$valorB é igual a $valorResultado?"

        btnCompartilhar.visibility = View.VISIBLE
    }

    private fun compartilharResultado() {

        if (mensagemCompartilhar.isEmpty()) return

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                mensagemCompartilhar
            )
        }

        val chooser = Intent.createChooser(
            intent,
            "Compartilhar resultado"
        )

        startActivity(chooser)
    }
}
