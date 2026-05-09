package com.ubl.studentlab;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ActionFragment extends Fragment {

    public ActionFragment() { super(R.layout.fragment_action); }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // AMBIL DATA DARI SHAREDPREFERENCES - HARUS "USER_DATA"
        SharedPreferences prefs = getActivity()
                .getSharedPreferences("USER_DATA", Context.MODE_PRIVATE);

        String nama  = prefs.getString("nama",  "-");
        String email = prefs.getString("email", "-");
        String judul = prefs.getString("judul", "-");
        String genre = prefs.getString("genre", "-");
        String skor  = prefs.getString("skor",  "-");
        String kesan = prefs.getString("kesan", "-");

        // PESAN YANG AKAN DIBAGIKAN
        String pesan = "🎬 Movie Review\n"
                + "Film  : " + judul  + "\n"
                + "Nama  : " + nama   + "\n"
                + "Genre : " + genre  + "\n"
                + "Skor  : " + skor   + "/10\n"
                + "Kesan : " + kesan;

        // SHARE
        view.findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT, pesan);
            startActivity(Intent.createChooser(i, "Bagikan via"));
        });

        // EMAIL
        view.findViewById(R.id.btnEmail).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SENDTO);
            i.setData(Uri.parse("mailto:" + email));
            i.putExtra(Intent.EXTRA_SUBJECT, "Review Film: " + judul);
            i.putExtra(Intent.EXTRA_TEXT, pesan);
            startActivity(i);
        });

        // BROWSER
        view.findViewById(R.id.btnBrowser).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse("https://www.imdb.com/"));
            startActivity(i);
        });

        // CALL
        view.findViewById(R.id.btnCall).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_DIAL);
            i.setData(Uri.parse("tel:08123456789"));
            startActivity(i);
        });
    }
}