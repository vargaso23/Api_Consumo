package com.tania.api_consumo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class MainDelete extends AppCompatActivity {
    private EditText editTextPostId;
    private Button buttonDelete;
    private TextView textViewApiResult;

    private RequestQueue requestQueue;

    private static final String BASE_API_URL = "https://jsonplaceholder.typicode.com/posts/";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_delete);

        editTextPostId = findViewById(R.id.editTextPostId);
        buttonDelete = findViewById(R.id.buttonDelete);
        textViewApiResult = findViewById(R.id.textViewApiResult);

        requestQueue = Volley.newRequestQueue(this);

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String postId = editTextPostId.getText().toString().trim();

                if (postId.isEmpty()) {
                    Toast.makeText(MainDelete.this, "Por favor, ingrese el ID del post", Toast.LENGTH_SHORT).show();
                } else {
                    deletePost(postId);
                }
            }
        });
    }

    private void deletePost(String postId) {
        // Construir la URL completa para el post específico
        String apiUrl = BASE_API_URL + postId;

        // La solicitud DELETE no necesita un cuerpo, por lo que usamos StringRequest
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, // Método DELETE
                apiUrl,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // La API de JSONPlaceholder devuelve un objeto JSON vacío para DELETE
                        // La respuesta exitosa generalmente es un código 200 OK o 204 No Content
                        String result = "Post con ID " + postId + " eliminado exitosamente.\n" +
                                "Respuesta de la API: " + (response.isEmpty() ? "Objeto vacío" : response);
                        textViewApiResult.setText(result);
                        Toast.makeText(MainDelete.this, "Post " + postId + " eliminado", Toast.LENGTH_LONG).show();
                        editTextPostId.setText(""); // Limpiar el campo
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MainDelete.this, "Error al eliminar post: " + error.getMessage(), Toast.LENGTH_LONG).show();
                        textViewApiResult.setText("Error al conectar con la API: " + error.getMessage());
                        error.printStackTrace();
                    }
                }
        );

        // Añadir la solicitud a la cola de Volley
        requestQueue.add(stringRequest);

    }
}