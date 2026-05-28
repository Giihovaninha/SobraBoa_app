package com.example.sobraboa_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CadastroCnpj_Sobraboa extends AppCompatActivity {

    private EditText editNomeEmpresa, editEmailEmpresa, editCnpj, editSenhaEmpresa;
    private Button btnCadastrarEmpresa;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_cnpj);

        db = new DBHelper(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editNomeEmpresa = findViewById(R.id.editNomeEmpresa);
        editEmailEmpresa = findViewById(R.id.editEmailEmpresa);
        editCnpj = findViewById(R.id.editCnpj);
        editSenhaEmpresa = findViewById(R.id.editSenhaEmpresa);
        btnCadastrarEmpresa = findViewById(R.id.btnCadastrarEmpresa);

        btnCadastrarEmpresa.setOnClickListener(v -> {
            String nome = editNomeEmpresa.getText().toString();
            String email = editEmailEmpresa.getText().toString();
            String cnpj = editCnpj.getText().toString();
            String senha = editSenhaEmpresa.getText().toString();

            if (nome.isEmpty() || email.isEmpty() || cnpj.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            } else {
                Boolean checkUser = db.checkIdentifier(cnpj);
                if (!checkUser) {
                    Boolean insert = db.insertData(cnpj, senha, nome, email, null, "CNPJ");
                    if (insert) {
                        Toast.makeText(this, "Cadastro de Empresa realizado!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Erro ao cadastrar", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Este CNPJ já está cadastrado", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
