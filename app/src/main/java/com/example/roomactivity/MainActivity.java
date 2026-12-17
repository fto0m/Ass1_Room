package com.example.roomactivity;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private UserAdapter adapter;
    private AppDatabase db;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private static final String USERS_URL = "https://jsonplaceholder.typicode.com/users";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new UserAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        db = AppDatabase.getInstance(this);

        // First, load existing data from Room
        loadFromRoom();

        // Then, fetch fresh data from API
        fetchUsersFromApi();
    }

    private void fetchUsersFromApi() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, USERS_URL, null,
                response -> {
                    Gson gson = new Gson();
                    Type listType = new TypeToken<List<User>>() {}.getType();
                    List<User> users = gson.fromJson(response.toString(), listType);

                    if (users != null) {
                        saveUsersToRoom(users);
                    }
                },
                error -> Toast.makeText(MainActivity.this, "Error fetching data: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        queue.add(jsonArrayRequest);
    }

    private void saveUsersToRoom(List<User> users) {
        executorService.execute(() -> {
            db.userDao().insertAll(users);
            // After saving, reload to UI
            loadFromRoom();
        });
    }

    private void loadFromRoom() {
        executorService.execute(() -> {
            List<User> users = db.userDao().getAllUsers();
            runOnUiThread(() -> adapter.setUsers(users));
        });
    }
}
