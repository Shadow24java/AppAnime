package com.joange.cineapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import com.joange.cineapp.R;
import com.joange.cineapp.model.Anime;

public class AnimeAdapter extends RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder> {

    private List<Anime> animes;

    public AnimeAdapter(List<Anime> animes) {
        this.animes = animes;
    }

    @NonNull
    @Override
    public AnimeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_anime, parent, false);
        return new AnimeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimeViewHolder holder, int position) {
        Anime anime = animes.get(position);
        holder.bind(anime);
    }

    @Override
    public int getItemCount() {
        return animes != null ? animes.size() : 0;
    }

    static class AnimeViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTitulo;
        private TextView tvGenero;
        private TextView tvValoracion;
        private TextView tvAutor;
        private CardView cardView;

        public AnimeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvGenero = itemView.findViewById(R.id.tvGenero);
            tvValoracion = itemView.findViewById(R.id.tvValoracion);
            tvAutor = itemView.findViewById(R.id.tvAutor);
            cardView = itemView.findViewById(R.id.cardView);
        }

        public void bind(Anime anime) {
            tvTitulo.setText(anime.getNombre());
            tvGenero.setText("Categoría: " + (anime.getCategoria() != null ? anime.getCategoria() : "-"));
            tvValoracion.setText("Valoración: " + (anime.getValoracion() != null ? anime.getValoracion() : "-"));
            tvAutor.setText("Autor: " + (anime.getAutor() != null ? anime.getAutor() : "-"));
        }
    }
}
