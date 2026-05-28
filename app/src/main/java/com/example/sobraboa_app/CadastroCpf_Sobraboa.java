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

public class CadastroCpf_Sobraboa extends AppCompatActivity {

    private EditText editNome, editEmail, editContato, editCpf, editSenha;
    private Button btnCadastrar;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_cpf);

        db = new DBHelper(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editNome = findViewById(R.id.editNome);
        editEmail = findViewById(R.id.editEmail);
        editContato = findViewById(R.id.editContato);
        editCpf = findViewById(R.id.editCpf);
        editSenha = findViewById(R.id.editSenha);
        btnCadastrar = findViewById(R.id.btnCadastrar);

        btnCadastrar.setOnClickListener(v -> {
            String nome = editNome.getText().toString();
            String email = editEmail.getText().toString();
            String contato = editContato.getText().toString();
            String cpf = editCpf.getText().toString();
            String senha = editSenha.getText().toString();

            if (nome.isEmpty() || email.isEmpty() || contato.isEmpty() || cpf.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            } else {
                Boolean checkUser = db.checkIdentifier(cpf);
                if (!checkUser) {
                    Boolean insert = db.insertData(cpf, senha, nome, email, contato, "CPF");
                    if (insert) {
                        Toast.makeText(this, "Cadastro de Pessoa Física realizado!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Erro ao cadastrar", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Este CPF já está cadastrado", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
