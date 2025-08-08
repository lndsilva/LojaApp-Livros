package br.com.local.lojaapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterLivros extends RecyclerView.Adapter<AdapterLivros.ViewHolder> {

    private Context context;
    private List<Livros> listaLivros;

    public AdapterLivros(Context context, List<Livros> listaLivros) {
        this.context = context;
        this.listaLivros = listaLivros;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.modelo_livros, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.txt_modelo_livros.setText(listaLivros.get(position).getTitulo());
        holder.img_modelo_livros.setImageResource(listaLivros.get(position).getImagLivro());

        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(context, ApresentaLivrosActivity.class);
                intent.putExtra("titulo", listaLivros.get(position).getTitulo());
                intent.putExtra("imagem", listaLivros.get(position).getImagLivro());

                context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
            }
        });


    }

    @Override
    public int getItemCount() {
        return listaLivros.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txt_modelo_livros;
        ImageView img_modelo_livros;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txt_modelo_livros = itemView.findViewById(R.id.txt_modelo_livros);
            img_modelo_livros = itemView.findViewById(R.id.img_modelo_livros);
            cardView = itemView.findViewById(R.id.cardLivros);
        }
    }
}
