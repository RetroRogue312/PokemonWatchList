package com.example.pokemonwatchlist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Random;

public class profileActivity extends AppCompatActivity {

    private TextView name;
    private TextView num;
    private TextView weight;
    private TextView height;
    private TextView xp;
    private TextView move;
    private TextView ability;
    private ImageView profile;
    private Button backButton;

    View.OnClickListener backListener = new View.OnClickListener() {
        @Override
        public void onClick(View view)
        {
            finish();
        }
    };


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
        String pokemon = getIntent().getStringExtra("pokemon");
        String pName = (pokemon.split(": "))[1];
        name = findViewById(R.id.name);
        num = findViewById(R.id.nationalNum);
        weight = findViewById(R.id.weight);
        height = findViewById(R.id.height);
        xp = findViewById(R.id.XP);
        move = findViewById(R.id.move);
        ability = findViewById(R.id.ability);
        profile = findViewById(R.id.portrait);
        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(backListener);



        ANRequest req = AndroidNetworking.get("https://pokeapi.co/api/v2/pokemon/" + pName + "/").setPriority(Priority.LOW).build();
        req.getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response)
            {
                try
                {
                    Random rand = new Random();
                    name.setText(response.getString("name"));
                    num.setText(String.valueOf(response.getInt("id")));
                    weight.setText(String.valueOf(response.getInt("weight")));
                    height.setText(String.valueOf(response.getInt("height")));
                    xp.setText(String.valueOf(response.getInt("base_experience")));
                    int moveIndex = rand.nextInt(response.getString("moves").length());
                    move.setText(response.getJSONArray("moves").getJSONObject(moveIndex).getJSONObject("move").getString("name"));
                    int abilityIndex = rand.nextInt(response.getString("abilities").length());
                    ability.setText(response.getJSONArray("abilities").getJSONObject(abilityIndex).getJSONObject("ability").getString("name"));

                    String profileUrl = "https://github.com/HybridShivam/Pokemon/tree/master/assets/images/" + response.getInt("id") + ".png";
                    Picasso.get().load(profileUrl).into(profile);



                } catch (JSONException e)
                {
                    throw new RuntimeException(e);
                }
            }
            @Override
            public void onError(ANError error)
            {
                Toast.makeText(profileActivity.this,pokemon + " could not be found", Toast.LENGTH_LONG).show();
            }
        });


    }
}