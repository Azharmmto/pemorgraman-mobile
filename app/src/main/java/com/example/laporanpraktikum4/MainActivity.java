package com.example.laporanpraktikum4; // Sesuaikan dengan nama package Anda

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Deklarasi variabel untuk komponen UI
    EditText editStambuk, editNama;
    Spinner spinnerAngkatan;
    RadioGroup rgProgramStudi;
    RadioButton rbTeknikInformatika, rbSistemInformasi;
    CheckBox cbBEM, cbPKI, cbKewirausahaan, cbKesenian, cbJurnalistik, cbOlahraga;
    Button btnTampilkanRingkasan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi komponen UI
        editStambuk = findViewById(R.id.editStambuk);
        editNama = findViewById(R.id.editNama);
        spinnerAngkatan = findViewById(R.id.spinnerAngkatan);
        rgProgramStudi = findViewById(R.id.rgProgramStudi);
        rbTeknikInformatika = findViewById(R.id.rbTeknikInformatika);
        rbSistemInformasi = findViewById(R.id.rbSistemInformasi);
        cbBEM = findViewById(R.id.cbBEM);
        cbPKI = findViewById(R.id.cbPKI);
        cbKewirausahaan = findViewById(R.id.cbKewirausahaan);
        cbKesenian = findViewById(R.id.cbKesenian);
        cbJurnalistik = findViewById(R.id.cbJurnalistik);
        cbOlahraga = findViewById(R.id.cbOlahraga);
        btnTampilkanRingkasan = findViewById(R.id.btnTampilkanRingkasan);

        // Setup Spinner
        // Membuat Adapter untuk Spinner dari array di strings.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.tahun_angkatan, android.R.layout.simple_spinner_item);
        // Menentukan layout dropdown
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Menerapkan adapter ke spinner
        spinnerAngkatan.setAdapter(adapter);

        // Set OnClickListener untuk Button
        btnTampilkanRingkasan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Panggil method untuk memproses data
                tampilkanRingkasan();
            }
        });
    }

    private void tampilkanRingkasan() {
        // 1. Mengambil data dari komponen UI
        String stambuk = editStambuk.getText().toString();
        String nama = editNama.getText().toString();
        String angkatan = spinnerAngkatan.getSelectedItem().toString();

        // Mengambil data dari RadioGroup
        String programStudi = "";
        int selectedRadioId = rgProgramStudi.getCheckedRadioButtonId();

        if (selectedRadioId == R.id.rbTeknikInformatika) {
            programStudi = rbTeknikInformatika.getText().toString();
        } else if (selectedRadioId == R.id.rbSistemInformasi) {
            programStudi = rbSistemInformasi.getText().toString();
        }

        // Mengambil data dari CheckBox
        ArrayList<String> minatList = new ArrayList<>();
        if (cbBEM.isChecked()) {
            minatList.add(cbBEM.getText().toString());
        }
        if (cbPKI.isChecked()) {
            minatList.add(cbPKI.getText().toString());
        }
        if (cbKewirausahaan.isChecked()) {
            minatList.add(cbKewirausahaan.getText().toString());
        }
        if (cbKesenian.isChecked()) {
            minatList.add(cbKesenian.getText().toString());
        }
        if (cbJurnalistik.isChecked()) {
            minatList.add(cbJurnalistik.getText().toString());
        }
        if (cbOlahraga.isChecked()) {
            minatList.add(cbOlahraga.getText().toString());
        }

        // Validasi input sederhana
        if (stambuk.isEmpty() || nama.isEmpty() || programStudi.isEmpty()) {
            Toast.makeText(this, "Harap lengkapi Stambuk, Nama, dan Program Studi", Toast.LENGTH_SHORT).show();
            return; // Hentikan proses jika data wajib kosong
        }

        // 2. Membuat Intent untuk pindah ke SummaryActivity
        Intent intent = new Intent(MainActivity.this, MainActivity2.class);

        // 3. Menambahkan data ke Intent sebagai "extras"
        intent.putExtra("STAMBUK", stambuk);
        intent.putExtra("NAMA", nama);
        intent.putExtra("ANGKATAN", angkatan);
        intent.putExtra("PROGRAM_STUDI", programStudi);
        intent.putStringArrayListExtra("MINAT_LIST", minatList); // Mengirim ArrayList

        // 4. Memulai SummaryActivity
        startActivity(intent);
    }
}