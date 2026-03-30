package com.example.atividade_pratica1_116210;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    // 1. As variáveis dos campos de texto e resultado precisam ficar AQUI (no nível da classe)
    // para que tanto o onCreate quanto o calcular() consigam enxergá-las.
    private EditText valor1;
    private EditText valor2;
    private TextView textoResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        valor1 = findViewById(R.id.text_num1);
        valor2 = findViewById(R.id.text_num2);
        textoResultado = findViewById(R.id.text_result);

        Button op_soma = findViewById(R.id.but_soma);
        Button op_sub = findViewById(R.id.but_sub);
        Button op_mult = findViewById(R.id.but_mult);
        Button op_div = findViewById(R.id.but_div);

        op_soma.setOnClickListener(v -> calcular('+'));
        op_sub.setOnClickListener(v -> calcular('-'));
        op_mult.setOnClickListener(v -> calcular('*'));
        op_div.setOnClickListener(v -> calcular('/'));

    }

    private void calcular(char operacao) {
        String stringValor1 = valor1.getText().toString();
        String stringValor2 = valor2.getText().toString();

        if (stringValor1.isEmpty() || stringValor2.isEmpty()) {
            Toast.makeText(this, "Preencha os dois campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double numero1 = Double.parseDouble(stringValor1);
            double numero2 = Double.parseDouble(stringValor2);
            double resultado = 0;

            switch (operacao) {
                case '+':
                    resultado = numero1 + numero2;
                    break;
                case '-':
                    resultado = numero1 - numero2;
                    break;
                case '*':
                    resultado = numero1 * numero2;
                    break;
                case '/':
                    if (numero2 == 0) {
                        Toast.makeText(this, "Não é possível dividir por zero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    resultado = numero1 / numero2;
                    break;
            }
            DecimalFormat formatador = new DecimalFormat("#.######");

            String resultadoFormatado = formatador.format(resultado);

            textoResultado.setText("O resultado é: " + resultadoFormatado);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Insira apenas números válidos", Toast.LENGTH_SHORT).show();
        }
    }
}