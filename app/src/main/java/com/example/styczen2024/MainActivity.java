package com.example.styczen2024;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import java.io.IOException;
import java.io.InputStream;

public class MainActivity extends AppCompatActivity {

    EditText etNumer, etImie, etNazwisko;
    RadioGroup rgKolorOczu;
    ImageView ivZdjecie, ivOdcisk;
    Button btnOk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumer = findViewById(R.id.etNumer);
        etImie = findViewById(R.id.etImie);
        etNazwisko = findViewById(R.id.etNazwisko);
        rgKolorOczu = findViewById(R.id.rgKolorOczu);
        ivZdjecie = findViewById(R.id.ivZdjecie);
        ivOdcisk = findViewById(R.id.ivOdcisk);
        btnOk = findViewById(R.id.btnOk);

// Po opuszczeniu pola Numer
        etNumer.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String numer = etNumer.getText().toString().trim();
                pokazObrazy(numer);
            }
        });

// Przycisk OK
        btnOk.setOnClickListener(v -> {
            String imie = etImie.getText().toString().trim();
            String nazwisko = etNazwisko.getText().toString().trim();

            if (imie.isEmpty() || nazwisko.isEmpty()) {
                pokazKomunikat("Wprowadź dane");
                return;
            }

            int id = rgKolorOczu.getCheckedRadioButtonId();
            RadioButton rb = findViewById(id);
            String kolor = rb.getText().toString();

            String msg = imie + " " + nazwisko + " kolor oczu: " + kolor;
            pokazKomunikat(msg);
        });
    }

    void pokazKomunikat(String tekst) {
        new AlertDialog.Builder(this)
                .setMessage(tekst)
                .setPositiveButton("OK", null)
                .show();
    }

    void pokazObrazy(String numer) {
        if (numer.isEmpty()) {
            ivZdjecie.setImageResource(android.R.color.transparent);
            ivOdcisk.setImageResource(android.R.color.transparent);
            return;
        }

        String zdjecie = "images/" + numer + "-zdjecie.jpg";
        String odcisk = "images/" + numer + "-odcisk.jpg";

        ivZdjecie.setImageBitmap(wczytajZAssets(zdjecie));
        ivOdcisk.setImageBitmap(wczytajZAssets(odcisk));
    }

    Bitmap wczytajZAssets(String sciezka) {
        try (InputStream is = getAssets().open(sciezka)) {
            return BitmapFactory.decodeStream(is);
        } catch (IOException e) {
            return null; // brak pliku
        }
    }
}