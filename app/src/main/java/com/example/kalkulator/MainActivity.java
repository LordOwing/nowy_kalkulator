package com.example.kalkulator;



import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnBmi, btnCurrency;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnBmi = findViewById(R.id.btnBmi);
        btnCurrency = findViewById(R.id.btnCurrency);

        btnBmi.setOnClickListener(v -> loadFragment(new BmiFragment()));

        btnCurrency.setOnClickListener(v -> loadFragment(new CurrencyFragment()));


        loadFragment(new BmiFragment());
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}