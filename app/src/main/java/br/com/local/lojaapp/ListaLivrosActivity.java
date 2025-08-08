package br.com.local.lojaapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ListaLivrosActivity extends AppCompatActivity {

    List<Livros> listaLivros;
    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.lista_livros_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.idRecyclerLivros);

        listaLivros = new ArrayList<>();

        listaLivros.add(new Livros("Nada mais será como antes", R.drawable.nada_mais));
        listaLivros.add(new Livros("Edgar Allan Poe", R.drawable.poe));
        listaLivros.add(new Livros("O caso dos exploradores de cavernas", R.drawable.exploradores));
        listaLivros.add(new Livros("Uma dobra no tempo", R.drawable.nada_mais));
        listaLivros.add(new Livros("A Biblioteca da Meia-Noite", R.drawable.biblioteca_meia_noite));
        listaLivros.add(new Livros("Transmissão", R.drawable.trasmissao));
        listaLivros.add(new Livros("Admirável mundo novo", R.drawable.admiravel));
        listaLivros.add(new Livros("A Sociedade de Preservação dos Kaiju", R.drawable.kaiju));

        AdapterLivros adapterLivros = new AdapterLivros(getApplicationContext(),listaLivros);

        recyclerView.setLayoutManager(new GridLayoutManager(getApplicationContext(),2));

        recyclerView.setHasFixedSize(true);

        recyclerView.setAdapter(adapterLivros);
    }
}