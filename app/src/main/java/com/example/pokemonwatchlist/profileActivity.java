package com.example.pokemonwatchlist;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.ParsedRequestListener;
import com.squareup.picasso.Picasso;

public class profileActivity extends AppCompatActivity {

    private TextView name;
    private TextView num;
    private TextView weight;
    private TextView height;
    private TextView xp;
    private TextView move;
    private TextView ability;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        AndroidNetworking.initialize(getApplicationContext());
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        name = findViewById(R.id.name);
        num = findViewById(R.id.nationalNum);
        weight = findViewById(R.id.weight);
        height = findViewById(R.id.height);
        xp = findViewById(R.id.XP);
        move = findViewById(R.id.move);
        ability = findViewById(R.id.ability);
        String pokemon;

    }
}