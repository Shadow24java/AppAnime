package com.joange.cineapp.api;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import com.joange.cineapp.model.Anime;

public interface AnimeApiService {

    @GET("animes")
    Call<List<Anime>> getAllAnimes();

    @GET("animes/{id}")
    Call<Anime> getAnimeById(@Path("id") Long id);
}
