package com.example.sobraboa_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Cadastro_Sobraboa extends AppCompatActivity {

    private Button btnPessoaFisica, btnEmpresa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_sobraboa);

        // Ajuste para Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnPessoaFisica = findViewById(R.id.btnPessoaFisica);
        btnEmpresa = findViewById(R.id.btnEmpresa);

        // Ir para o formulário de Pessoa Física (CPF)
        btnPessoaFisica.setOnClickListener(v -> {
            Intent intent = new Intent(Cadastro_Sobraboa.this, CadastroCpf_Sobraboa.class);
            startActivity(intent);
        });

        // Ir para o formulário de Empresa (CNPJ)
        btnEmpresa.setOnClickListener(v -> {
            Intent intent = new Intent(Cadastro_Sobraboa.this, CadastroCnpj_Sobraboa.class);
            startActivity(intent);
        });
    }
}
