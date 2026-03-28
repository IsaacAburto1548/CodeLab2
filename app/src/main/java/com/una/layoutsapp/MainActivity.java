package com.una.layoutsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_register);
        Button btn = findViewById(R.id.btnLogin);
        btn.setOnClickListener(view -> {
            //Navegar a Dashboard
            Intent intent = new Intent(this, DashboardActivity.class);
            startActivity(intent);
            //Vincula el diseño XML con el código Java
        });
    }
}
