package com.ubl.studentlab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_profile, new ProfileFragment())
                .commit();

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_summary, new ReviewSummaryFragment())
                .commit();

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_action, new ActionFragment())
                .commit();

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
    }
}