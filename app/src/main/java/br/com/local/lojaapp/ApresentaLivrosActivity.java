package br.com.local.lojaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ApresentaLivrosActivity extends AppCompatActivity {
    TextView txtNomeApresenta;
    ImageView imgApresentaImagem;
    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.apresenta_livros_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNomeApresenta = findViewById(R.id.txtNomeApresenta);
        imgApresentaImagem = findViewById(R.id.imgApresentaImagem);
        btnVoltar = findViewById(R.id.btnVoltar);

        Intent intent = getIntent();

        String titulo;
        int imagem;

        titulo = intent.getExtras().getString("titulo");
        imagem = intent.getExtras().getInt("imagem");

        txtNomeApresenta.setText(titulo);
        imgApresentaImagem.setImageResource(imagem);

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), ListaLivrosActivity.class));
            }
        });
    }
}