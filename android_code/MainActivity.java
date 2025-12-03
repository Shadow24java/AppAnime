package com.joange.cineapp.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.joange.cineapp.R;
import com.joange.cineapp.adapter.AnimeAdapter;
import com.joange.cineapp.api.AnimeApiService;
import com.joange.cineapp.model.Anime;
import com.joange.cineapp.service.ApiClient;

public class MainActivity extends AppCompatActivity {
    
    private static final String TAG = "MainActivity";
    
    private RecyclerView recyclerView;
    private AnimeAdapter adapter;
    private List<Anime> peliculasList;
    private Button btnCargar;
    private Button btnProbarConexion;
    private TextView tvEstado;
    
    private AnimeApiService apiService;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        
        recyclerView = findViewById(R.id.recyclerView);
        btnCargar = findViewById(R.id.btnCargar);
        tvEstado = findViewById(R.id.tvEstado);
        
        
        peliculasList = new ArrayList<>();
        
       
        adapter = new AnimeAdapter(peliculasList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        
        
        apiService = ApiClient.getApiService();
        
       
        btnCargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cargarPeliculas();
            }
        });
        
    
        cargarPeliculas();
    }
    
    private void cargarPeliculas() {
        tvEstado.setText("Cargando...");
        btnCargar.setEnabled(false);
        
        Log.d(TAG, "Iniciando petición a: " + ApiClient.getRetrofit().baseUrl().toString());
        
        Call<List<Anime>> call = apiService.getAllAnimes();
        
        call.enqueue(new Callback<List<Anime>>() {
            @Override
            public void onResponse(Call<List<Anime>> call, Response<List<Anime>> response) {
                btnCargar.setEnabled(true);
                
                Log.d(TAG, "Respuesta recibida. Código: " + response.code());
                Log.d(TAG, "¿Es exitosa?: " + response.isSuccessful());
                
                if (response.isSuccessful() && response.body() != null) {
                    peliculasList.clear();
                    peliculasList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                    
                    tvEstado.setText("Películas cargadas: " + peliculasList.size());
                    Toast.makeText(MainActivity.this, 
                        "Se cargaron " + peliculasList.size() + " películas", 
                        Toast.LENGTH_SHORT).show();
                    
                    Log.d(TAG, "Películas cargadas: " + peliculasList.size());
                } else {
                    String errorBody = "";
                    try {
                        if (response.errorBody() != null) {
                            errorBody = response.errorBody().string();
                        }
                    } catch (IOException e) {
                        Log.e(TAG, "Error leyendo errorBody", e);
                    }
                    
                    tvEstado.setText("Error: " + response.code() + "\n" + errorBody);
                    Toast.makeText(MainActivity.this, 
                        "Error al cargar: " + response.code() + "\n" + errorBody, 
                        Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Error en respuesta: " + response.code());
                    Log.e(TAG, "Error body: " + errorBody);
                }
            }
            
            @Override
            public void onFailure(Call<List<Anime>> call, Throwable t) {
                btnCargar.setEnabled(true);
                
                String errorMessage = "Error de conexión";
                if (t != null) {
                    errorMessage = t.getMessage();
                    Log.e(TAG, "Error en petición", t);
                   
                    if (t instanceof java.net.UnknownHostException) {
                        errorMessage = "No se puede conectar al servidor. Verifica la IP.";
                    } else if (t instanceof java.net.ConnectException) {
                        errorMessage = "No se puede conectar. ¿Está el servidor corriendo?";
                    } else if (t instanceof java.net.SocketTimeoutException) {
                        errorMessage = "Timeout. El servidor no responde.";
                    } else if (t instanceof java.io.IOException) {
                        errorMessage = "Error de red: " + t.getMessage();
                    }
                }
                
                tvEstado.setText("Error: " + errorMessage);
                Toast.makeText(MainActivity.this, 
                    errorMessage, 
                    Toast.LENGTH_LONG).show();
            }
        });
    }
}
