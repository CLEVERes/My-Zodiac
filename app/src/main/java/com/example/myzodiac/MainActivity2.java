package com.example.myzodiac;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity2 extends AppCompatActivity {

    MaterialToolbar mToolbar;
    TextView txtvEdad, txtvZodiac,  txtvCartaAstral;
    ImageView imgvZodiac;

    int[] imagenesSignos = {
            R.drawable.aries,
            R.drawable.tauro,
            R.drawable.geminis,
            R.drawable.cancer,
            R.drawable.leo,
            R.drawable.virgo,
            R.drawable.libra,
            R.drawable.escorpio,
            R.drawable.sagitario,
            R.drawable.capricornio,
            R.drawable.acuario,
            R.drawable.piscis
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mToolbar = findViewById(R.id.mtbar);
        setSupportActionBar(mToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        mToolbar.setNavigationOnClickListener(v -> onBackPressed());

        txtvEdad = findViewById(R.id.txtvEdad);
        txtvZodiac = findViewById(R.id.txtvZodiac);
        txtvCartaAstral = findViewById(R.id.txtvCartaAstral);
        imgvZodiac = findViewById(R.id.imgvZodiac);


        Intent intent = getIntent();
        int edad = intent.getIntExtra("edad", 0);
        String signo = intent.getStringExtra("signo");
        txtvEdad.setText(getString(R.string.txtvEdad, edad));

        String[] signos = {
                getString(R.string.aries),
                getString(R.string.tauro),
                getString(R.string.geminis),
                getString(R.string.cancer),
                getString(R.string.leo),
                getString(R.string.virgo),
                getString(R.string.libra),
                getString(R.string.escorpio),
                getString(R.string.sagitario),
                getString(R.string.capricornio),
                getString(R.string.acuario),
                getString(R.string.piscis)
        };

        String[] cartasAstrales = {
                getString(R.string.cartaAries),
                getString(R.string.cartaTauro),
                getString(R.string.cartaGeminis),
                getString(R.string.cartaCancer),
                getString(R.string.cartaLeo),
                getString(R.string.cartaVirgo),
                getString(R.string.cartaLibra),
                getString(R.string.cartaEscorpio),
                getString(R.string.cartaSagitario),
                getString(R.string.cartaCapricornio),
                getString(R.string.cartaAcuario),
                getString(R.string.cartaPiscis)
        };

        for (int i = 0; i < signos.length; i++) {
            if (signos[i].equals(signo)) {
                txtvZodiac.setText(getString(R.string.txtvZodiac) + " " + signos[i] + ".");
                imgvZodiac.setImageResource(imagenesSignos[i]);
                txtvCartaAstral.setText(cartasAstrales[i]);
            }
        }
    }
}