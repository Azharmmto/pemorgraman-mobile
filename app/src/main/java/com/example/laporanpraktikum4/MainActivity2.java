package com.example.laporanpraktikum4;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {

    // Deklarasi variabel
    TextView tvStambuk, tvNama, tvAngkatan, tvProgramStudi, tvMinat;
    Button btnTutup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Inisialisasi komponen UI
        tvStambuk = findViewById(R.id.tvStambuk);
        tvNama = findViewById(R.id.tvNama);
        tvAngkatan = findViewById(R.id.tvAngkatan);
        tvProgramStudi = findViewById(R.id.tvProgramStudi);
        tvMinat = findViewById(R.id.tvMinat);
        btnTutup = findViewById(R.id.btnTutup);

        // 1. Mendapatkan Intent yang memulai activity ini
        Intent intent = getIntent();

        // 2. Mengambil data dari extras Intent
        String stambuk = intent.getStringExtra("STAMBUK");
        String nama = intent.getStringExtra("NAMA");
        String angkatan = intent.getStringExtra("ANGKATAN");
        String programStudi = intent.getStringExtra("PROGRAM_STUDI");
        ArrayList<String> minatList = intent.getStringArrayListExtra("MINAT_LIST");

        // 3. Menampilkan data ke TextView
        tvStambuk.setText(stambuk);
        tvNama.setText(nama);
        tvAngkatan.setText(angkatan);
        tvProgramStudi.setText(programStudi);

        // 4. Memformat dan menampilkan data Minat
        if (minatList != null && !minatList.isEmpty()) {
            StringBuilder minatBuilder = new StringBuilder();
            for (String minat : minatList) {
                minatBuilder.append("- ").append(minat).append("\n");
            }
            // Menghapus newline terakhir
            tvMinat.setText(minatBuilder.substring(0, minatBuilder.length() - 1));
        } else {
            tvMinat.setText("- (Tidak ada minat dipilih)");
        }

        // 5. Memberi fungsi pada tombol Tutup
        btnTutup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Menutup activity ini dan kembali ke activity sebelumnya
                finish();
            }
        });
    }
}