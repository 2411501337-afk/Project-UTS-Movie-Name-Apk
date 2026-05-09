package com.ubl.studentlab;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ReviewSummaryFragment extends Fragment {

    public ReviewSummaryFragment() { super(R.layout.fragment_review_summary); }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("MOVIE_DATA", Context.MODE_PRIVATE);

        int jumlah    = prefs.getInt("jumlah_ulasan", 0);
        int totalSkor = prefs.getInt("total_skor", 0);
        float rataRata = jumlah > 0 ? (float) totalSkor / jumlah : 0f;

        int bintang = Math.round(rataRata / 2f); // skala 1-10 → 1-5
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < 5; i++)
            stars.append(i < bintang ? "★" : "☆");

        ((TextView) view.findViewById(R.id.tvRataRata))
                .setText(String.format("Skor rata-rata kamu: %.1f", rataRata));
        ((TextView) view.findViewById(R.id.tvBintang))
                .setText(stars.toString());
        ((TextView) view.findViewById(R.id.tvJumlahUlasan))
                .setText("Dari " + jumlah + " ulasan tersimpan");
    }
}
