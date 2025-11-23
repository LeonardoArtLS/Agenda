package com.example.agenda;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.agenda.controller.ContatoController;

public class AdicionarContatoActivity extends AppCompatActivity {

    private EditText editNome, editEmail, editTelefone;
    private Button btnSalvar;
    private ImageView imageViewFoto;

    private ContatoController contatoController;

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adicionar_contato);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sharedPreferences = getSharedPreferences("contatos_prefs", MODE_PRIVATE);
        editor = sharedPreferences.edit();

        contatoController = new ContatoController(this);

        inicializarViews();
    }

    private void inicializarViews() {
        editNome = findViewById(R.id.editTextNome);
        editEmail = findViewById(R.id.editTextEmail);
        editTelefone = findViewById(R.id.editTextTelefone);
        btnSalvar = findViewById(R.id.btnSalvar);
        imageViewFoto = findViewById(R.id.imageView);

        editNome.setText(sharedPreferences.getString("ultimo_nome", ""));
        editEmail.setText(sharedPreferences.getString("ultimo_email", ""));
        editTelefone.setText(sharedPreferences.getString("ultimo_telefone", ""));

        btnSalvar.setOnClickListener(v -> salvarContato());
    }

    private void salvarContato() {
        String nome = editNome.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String telefone = editTelefone.getText().toString().trim();

        // Validação
        if (nome.isEmpty() || telefone.isEmpty()) {
            Toast.makeText(this, "Nome e telefone são obrigatórios", Toast.LENGTH_SHORT).show();
            return;
        }

        contatoController.adicionarContato(nome, email, telefone, "");

        editor.putString("ultimo_nome", nome);
        editor.putString("ultimo_email", email);
        editor.putString("ultimo_telefone", telefone);
        editor.apply();

        Toast.makeText(this, "Contato adicionado com sucesso", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        contatoController.close();
    }
}
