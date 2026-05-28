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

public class CadastroForm_Sobraboa extends AppCompatActivity {

    private EditText editNovoCpf, editNovaSenha, editConfirmaSenha;
    private Button btnCadastrarFinal;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_form);

        db = new DBHelper(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editNovoCpf = findViewById(R.id.editNovoCpf);
        editNovaSenha = findViewById(R.id.editNovaSenha);
        editConfirmaSenha = findViewById(R.id.editConfirmaSenha);
        btnCadastrarFinal = findViewById(R.id.btnCadastrarFinal);

        btnCadastrarFinal.setOnClickListener(v -> {
            String cpf = editNovoCpf.getText().toString();
            String senha = editNovaSenha.getText().toString();
            String confirma = editConfirmaSenha.getText().toString();

            if (cpf.isEmpty() || senha.isEmpty() || confirma.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            } else {
                if (senha.equals(confirma)) {
                    Boolean checkUser = db.checkUsername(cpf);
                    if (!checkUser) {
                        Boolean insert = db.insertData(cpf, senha);
                        if (insert) {
                            Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(CadastroForm_Sobraboa.this, Login_Sobraboa.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(this, "Erro ao cadastrar no banco de dados", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(this, "Este CPF/CNPJ já está cadastrado", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "As senhas não coincidem", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
