package com.example.meuapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvMensagem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnMostrar = findViewById(R.id.btnmostrar);
        Button btnOcultar = findViewById(R.id.btnocultar);
        tvMensagem = findViewById(R.id.textView2);

        btnOcultar.setOnClickListener(v -> tvMensagem.setVisibility(View.INVISIBLE));

        btnMostrar.setOnClickListener(v -> tvMensagem.setVisibility(View.VISIBLE));
    }
}