package com.ubl.studentlab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText txtFullname = findViewById(R.id.txt_fullname);
        EditText txtPassword = findViewById(R.id.txt_password);
        EditText txtEmail = findViewById(R.id.txt_email);
        EditText txtAddress = findViewById(R.id.txt_address);
        Spinner spJurusan = findViewById(R.id.sp_jurusan);
        RadioGroup rgSemester = findViewById(R.id.rg_semester);
        CheckBox cbAgree = findViewById(R.id.cb_agree);
        Button btnRegister = findViewById(R.id.btn_register);
        TextView tvResult = findViewById(R.id.tv_result);

        String[] listJurusan = {"-- Pilih Jurusan --", "Teknik Informatika", "Sistem Informasi", "Ilmu Komputer"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, listJurusan);
        spJurusan.setAdapter(adapter);

        btnRegister.setOnClickListener(v -> {
            String name = txtFullname.getText().toString().trim();
            String pass = txtPassword.getText().toString().trim();
            String mail = txtEmail.getText().toString().trim();
            String addr = txtAddress.getText().toString().trim();

            if (name.isEmpty() && pass.isEmpty() && mail.isEmpty() && addr.isEmpty()
                    && spJurusan.getSelectedItemPosition() == 0
                    && rgSemester.getCheckedRadioButtonId() == -1
                    && !cbAgree.isChecked()) {

                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
            }
            // B. VALIDASI SATU-PER-SATU (Jika hanya salah satu yang kosong)
            else if (name.isEmpty()) {
                Toast.makeText(this, "Fullname is required", Toast.LENGTH_SHORT).show();
            }
            else if (pass.isEmpty()) {
                Toast.makeText(this, "Password is required", Toast.LENGTH_SHORT).show();
            }
            else if (mail.isEmpty()) {
                Toast.makeText(this, "Email is required", Toast.LENGTH_SHORT).show();
            }
            else if (addr.isEmpty()) {
                Toast.makeText(this, "Address is required", Toast.LENGTH_SHORT).show();
            }
            else if (spJurusan.getSelectedItemPosition() == 0) {
                Toast.makeText(this, "Silahkan pilih jurusan", Toast.LENGTH_SHORT).show();
            }
            else if (rgSemester.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Silahkan pilih semester", Toast.LENGTH_SHORT).show();
            }
            else if (!cbAgree.isChecked()) {
                Toast.makeText(this, "Silahkan checklist persetujuan", Toast.LENGTH_SHORT).show();
            }
            else {
                int selectedId = rgSemester.getCheckedRadioButtonId();
                RadioButton rbSelected = findViewById(selectedId);

                String hasil = "Full Name: " + name +
                        "\nEmail: " + mail +
                        "\nAddress: " + addr +
                        "\nJurusan: " + spJurusan.getSelectedItem().toString() +
                        "\nSemester: " + rbSelected.getText().toString();

                tvResult.setText(hasil);
                Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}