package com.ubl.studentlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNama, etEmail, etJudul, etSkor;
    Spinner spinnerGenre;
    RadioGroup rgRating;

    CheckBox cbCerita, cbVisual, cbAnak, cbRekomen,
            cbAktingBagus, cbSoundtrack, cbPlotTwist,
            cbBikinNangis, cbBikinTakut, cbNonton2x;

    Button btnKirim;

    String[] genres = {"Action", "Comedy", "Drama", "Horror",
            "Romance", "Science Fiction", "Thriller", "Animation"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama       = findViewById(R.id.etNama);
        etEmail      = findViewById(R.id.etEmail);
        etJudul      = findViewById(R.id.etJudul);
        etSkor       = findViewById(R.id.etSkor);
        spinnerGenre = findViewById(R.id.spinnerGenre);
        rgRating     = findViewById(R.id.rgRating);
        btnKirim     = findViewById(R.id.btnKirim);

        cbCerita      = findViewById(R.id.cbCerita);
        cbVisual      = findViewById(R.id.cbVisual);
        cbAnak        = findViewById(R.id.cbAnak);
        cbRekomen     = findViewById(R.id.cbRekomen);
        cbAktingBagus = findViewById(R.id.cbAktingBagus);
        cbSoundtrack  = findViewById(R.id.cbSoundtrack);
        cbPlotTwist   = findViewById(R.id.cbPlotTwist);
        cbBikinNangis = findViewById(R.id.cbBikinNangis);
        cbBikinTakut  = findViewById(R.id.cbBikinTakut);
        cbNonton2x    = findViewById(R.id.cbNonton2x);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, genres);
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        spinnerGenre.setAdapter(adapter);

        btnKirim.setOnClickListener(v -> handleSubmit());
    }

    private void handleSubmit() {
        String nama  = etNama.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String judul = etJudul.getText().toString().trim();
        String skor  = etSkor.getText().toString().trim();

        // VALIDASI
        if (TextUtils.isEmpty(nama)) {
            etNama.setError("Nama tidak boleh kosong");
            return;
        }
        if (TextUtils.isEmpty(email) || !email.contains("@")) {
            etEmail.setError("Email tidak valid, harus ada @");
            return;
        }
        if (TextUtils.isEmpty(judul)) {
            etJudul.setError("Judul tidak boleh kosong");
            return;
        }
        if (TextUtils.isEmpty(skor)) {
            etSkor.setError("Skor tidak boleh kosong");
            return;
        }
        int skorInt;
        try {
            skorInt = Integer.parseInt(skor);
        } catch (NumberFormatException e) {
            etSkor.setError("Skor harus berupa angka");
            return;
        }
        if (skorInt < 1 || skorInt > 10) {
            etSkor.setError("Skor harus antara 1 sampai 10");
            return;
        }
        if (rgRating.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Pilih kategori rating dulu!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String genre    = spinnerGenre.getSelectedItem().toString();
        RadioButton rb  = findViewById(rgRating.getCheckedRadioButtonId());
        String kategori = rb.getText().toString();

        StringBuilder kesan = new StringBuilder();
        if (cbCerita.isChecked())      kesan.append("Cerita Menarik, ");
        if (cbVisual.isChecked())      kesan.append("Visual Memukau, ");
        if (cbAnak.isChecked())        kesan.append("Cocok untuk Anak, ");
        if (cbRekomen.isChecked())     kesan.append("Rekomen ke Teman, ");
        if (cbAktingBagus.isChecked()) kesan.append("Akting Bagus, ");
        if (cbSoundtrack.isChecked())  kesan.append("Soundtrack Keren, ");
        if (cbPlotTwist.isChecked())   kesan.append("Plot Twist Seru, ");
        if (cbBikinNangis.isChecked()) kesan.append("Bikin Baper, ");
        if (cbBikinTakut.isChecked())  kesan.append("Bikin Tegang, ");
        if (cbNonton2x.isChecked())    kesan.append("Layak Ditonton 2x, ");
        String kesanStr = kesan.length() > 0
                ? kesan.toString().replaceAll(", $", "") : "-";

        // SIMPAN KE SHAREDPREFERENCES - KEY "USER_DATA"
        SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
        int jumlah    = prefs.getInt("jumlah_ulasan", 0);
        int totalSkor = prefs.getInt("total_skor", 0);

        prefs.edit()
                .putString("nama",     nama)
                .putString("email",    email)
                .putString("judul",    judul)
                .putString("genre",    genre)
                .putString("skor",     skor)
                .putString("kategori", kategori)
                .putString("kesan",    kesanStr)
                .putInt("jumlah_ulasan", jumlah + 1)
                .putInt("total_skor",    totalSkor + skorInt)
                .apply();

        // EXPLICIT INTENT KE RESULT ACTIVITY
        Intent intent = new Intent(this, ResultActivity.class);
        startActivity(intent);
    }
}