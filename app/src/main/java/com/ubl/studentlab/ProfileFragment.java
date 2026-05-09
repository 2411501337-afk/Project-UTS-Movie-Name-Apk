package com.ubl.studentlab;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    public ProfileFragment() { super(R.layout.fragment_profile); }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // AMBIL DATA DARI SHAREDPREFERENCES
        SharedPreferences prefs = getActivity()
                .getSharedPreferences("USER_DATA", Context.MODE_PRIVATE);

        String nama     = prefs.getString("nama",     "-");
        String email    = prefs.getString("email",    "-");
        String judul    = prefs.getString("judul",    "-");
        String genre    = prefs.getString("genre",    "-");
        String skor     = prefs.getString("skor",     "-");
        String kategori = prefs.getString("kategori", "-");
        String kesan    = prefs.getString("kesan",    "-");

        // SET KE TEXTVIEW
        ((TextView) view.findViewById(R.id.tvJudul))
                .setText(judul);
        ((TextView) view.findViewById(R.id.tvOleh))
                .setText("oleh " + nama);
        ((TextView) view.findViewById(R.id.tvGenre))
                .setText(genre);
        ((TextView) view.findViewById(R.id.tvRating))
                .setText("⭐ " + skor + "/10");
        ((TextView) view.findViewById(R.id.tvKategori))
                .setText(kategori);
        ((TextView) view.findViewById(R.id.tvEmail))
                .setText(email);
        ((TextView) view.findViewById(R.id.tvKesan))
                .setText(kesan);
    }
} 