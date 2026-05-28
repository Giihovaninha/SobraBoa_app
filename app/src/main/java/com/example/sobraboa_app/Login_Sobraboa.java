package com.example.sobraboa_app;

import android.content.Intent;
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

public class Login_Sobraboa extends AppCompatActivity {

    private EditText editCpf, editSenha;
    private Button btnEntrar;
    private TextView txtCadastro, txtEsqueci;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_sobraboa);

        db = new DBHelper(this);

        // Ajuste para Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar componentes
        editCpf = findViewById(R.id.editCpf);
        editSenha = findViewById(R.id.editSenha);
        btnEntrar = findViewById(R.id.btnEntrar);
        txtCadastro = findViewById(R.id.txtCadastro);
        txtEsqueci = findViewById(R.id.txtEsqueci);

        // Lógica do botão Entrar
        btnEntrar.setOnClickListener(v -> {
            String identifier = editCpf.getText().toString();
            String senha = editSenha.getText().toString();

            if (identifier.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            } else {
                // Lógica de autenticação com o banco de dados
                Boolean checkUserPass = db.checkLogin(identifier, senha);
                if (checkUserPass) {
                    Toast.makeText(this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Login_Sobraboa.this, PaginaInicial_Sobraboa.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(this, "CPF/CNPJ ou Senha incorretos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Ir para tela de Cadastro
        txtCadastro.setOnClickListener(v -> {
            Intent intent = new Intent(Login_Sobraboa.this, Cadastro_Sobraboa.class);
            startActivity(intent);
        });

        // Ir para tela de Esqueci Senha
        txtEsqueci.setOnClickListener(v -> {
            Intent intent = new Intent(Login_Sobraboa.this, RedefinirSenha_Sobraboa.class);
            startActivity(intent);
        });
    }
}
