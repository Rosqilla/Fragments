package com.example.fragments;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Obtener referencias a los botones
        Button btnA = findViewById(R.id.btn_fragment_a);
        Button btnB = findViewById(R.id.btn_fragment_b);

        FragmentManager fm = getSupportFragmentManager();

        // Cargar FragmentA la primera vez
        if (savedInstanceState == null) {
            fm.beginTransaction()
                    .replace(R.id.fragment_container, new FragmentA())
                    .commit();
        }

        // Botón para mostrar FragmentA
        btnA.setOnClickListener(v -> {
            FragmentTransaction ft = fm.beginTransaction();
            ft.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out);
            ft.replace(R.id.fragment_container, new FragmentA());
            ft.commit();
        });

        // Botón para mostrar FragmentB (contiene la frase)
        btnB.setOnClickListener(v -> {
            FragmentTransaction ft = fm.beginTransaction();
            ft.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out);
            ft.replace(R.id.fragment_container, new FragmentB());
            ft.commit();
        });
    }
}