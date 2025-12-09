package com.example.pokemonwatchlist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.ANRequest;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;



import org.json.JSONException;
import org.json.JSONObject;


import java.lang.reflect.Array;
import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    private ListView watchlist;
    private EditText enterSearch;
    private Button searchButton;

    private ArrayList<String> WL;

    View.OnClickListener searchListener = new View.OnClickListener() {
        @Override
        public void onClick(View v)
        {


            String input = enterSearch.getText().toString().trim();

            try {
                int num = Integer.parseInt(input);
                if (num < 1 || num > 1010)
                {
                    Toast.makeText(MainActivity.this, "Enter a number from 1 to 1010", Toast.LENGTH_SHORT).show();
                    return;
                }
            }catch (NumberFormatException e)
            {
                Toast.makeText(MainActivity.this, "Invalid entry", Toast.LENGTH_SHORT).show();
                return;
            }

            char[] invalidChars = {'%','&','*','(',')','@','!',';',':','<','>'};
            for (char c : invalidChars)
            {
                if (input.contains(String.valueOf(c)))
                {
                    Toast.makeText(MainActivity.this, "Invalid entry", Toast.LENGTH_SHORT).show();
                    enterSearch.setText("");
                    return;
                }
            }
            makeRequest(input);
            enterSearch.setText("");
        }
    };
    AdapterView.OnItemClickListener watchListListener = new AdapterView.OnItemClickListener() {
        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            String pokemon = WL.get(position);
            Intent intent = new Intent(MainActivity.this, profileActivity.class);
            intent.putExtra("pokemon", pokemon);
            startActivity(intent);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        AndroidNetworking.initialize(getApplicationContext());
        setContentView(R.layout.activity_main);

        searchButton = findViewById(R.id.search);
        enterSearch = findViewById(R.id.enterPokemon);
        watchlist = findViewById(R.id.Entries);
        WL = new ArrayList<>();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        searchButton.setOnClickListener(searchListener);
        watchlist.setOnItemClickListener(watchListListener);
    }


    public void makeRequest(String pokemon)
    {
        ANRequest req = AndroidNetworking.get("https://pokeapi.co/api/v2/pokemon/" + pokemon + "/").setPriority(Priority.LOW).build();
        req.getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response)
            {
                try
                {
                    int id = response.getInt("id");
                    String name = response.getString("name");
                    String entry = id + ": " + name;

                    if(!WL.contains(entry))
                    {
                        WL.add(entry);
                        ArrayAdapter adapter = new ArrayAdapter(MainActivity.this, android.R.layout.simple_list_item_1, WL);
                        watchlist.setAdapter(adapter);
                    }
                } catch (JSONException e)
                {
                    throw new RuntimeException(e);
                }
            }
            @Override
            public void onError(ANError error)
            {
                Toast.makeText(MainActivity.this,pokemon + " could not be found", Toast.LENGTH_LONG).show();
            }
        });
    }
}