package meu.projeto.minhacalculadora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var editCpf: EditText
    private lateinit var editSenha: EditText
    private lateinit var btnEntrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Componentes do XML
        editCpf = findViewById(R.id.editCpf)
        editSenha = findViewById(R.id.editSenha)
        btnEntrar = findViewById(R.id.btnEntrar)



        btnEntrar.setOnClickListener {

            val cpf = editCpf.text.toString().trim()
            val senha = editSenha.text.toString()

            if (cpf.isEmpty() || senha.isEmpty()) {
                mostrarErro("Preencha o CPF e a senha.")

            } else if (!validarCpf(cpf)) {
                mostrarErro("CPF inválido.")

            } else if (!validarSenha(senha)) {
                mostrarErro("A senha deve conter exatamente 8 caracteres.")

            } else {
                val intent = Intent(
                    this,
                    CalculadoraActivity::class.java
                )

                startActivity(intent)
                finish()
            }
        }

    }

    private fun mostrarErro(mensagem: String) {
        AlertDialog.Builder(this)
            .setTitle("Erro no login")
            .setMessage(mensagem)
            .setPositiveButton("OK", null)
            .show()
    }

    fun validarCpf(cpf: String): Boolean {

        val numeros = cpf.filter { it.isDigit() }

        if (numeros.length != 11) return false

        if (numeros.all { it == numeros[0] }) return false

        for (i in 9..10) {

            var soma = 0

            for (j in 0 until i) {
                soma += (numeros[j] - '0') * (i + 1 - j)
            }

            val resto = (soma * 10) % 11
            val digito = if (resto == 10) 0 else resto

            if (digito != numeros[i] - '0') {
                return false
            }
        }

        return true
    }

    private fun validarSenha(senha: String): Boolean {
        return senha.length >= 8
    }


}

