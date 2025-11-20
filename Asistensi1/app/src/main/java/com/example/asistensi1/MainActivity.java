package com.example.asistensi1;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvNama, tvNim, tvNilaiAkhir, tvIndeksNilai;
    private ImageView imgFoto;
    private Button btnInputData, btnClearData;

    private static final int REQUEST_CODE_INPUT = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvNama = findViewById(R.id.tv_nama);
        tvNim = findViewById(R.id.tv_nim);
        tvNilaiAkhir = findViewById(R.id.tv_nilai_akhir);
        tvIndeksNilai = findViewById(R.id.tv_indeks_nilai);
        imgFoto = findViewById(R.id.img_foto);
        btnInputData = findViewById(R.id.btn_input_data);
        btnClearData = findViewById(R.id.btn_clear_data);

        btnInputData.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InputActivity.class);
            startActivityForResult(intent, REQUEST_CODE_INPUT);
        });
        btnClearData.setOnClickListener(v -> {
            clearAllData();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_INPUT) {

            if (resultCode == Activity.RESULT_OK && data != null) {
                String nama = data.getStringExtra("NAMA");
                String nim = data.getStringExtra("NIM");
                String nilaiAkhirString = data.getStringExtra("NILAI_AKHIR");
                //String indeksNilai = data.getStringExtra("INDEKS_NILAI");
                String fotoUriString = data.getStringExtra("FOTO_URI");

                String indeksNilaiHasil = "E";

                if (nilaiAkhirString != null && !nilaiAkhirString.isEmpty()) {
                    try {
                        double nilai = Double.parseDouble(nilaiAkhirString);
                        indeksNilaiHasil = hitungIndeksNilai(nilai);
                    } catch (NumberFormatException e) {
                        nilaiAkhirString = "Input tidak valid";
                        indeksNilaiHasil = "Error";
                        Toast.makeText(this, "Gagal menghitung nilai: Format angka tidak valid", Toast.LENGTH_SHORT).show();
                    }
                }

                tvNama.setText("Nama: " + nama);
                tvNim.setText("NIM: " + nim);
                tvNilaiAkhir.setText("Nilai Akhir: " + nilaiAkhirString);
                tvIndeksNilai.setText("Indeks Nilai: " + indeksNilaiHasil);

                if (fotoUriString != null) {
                    imgFoto.setImageURI(Uri.parse(fotoUriString));
                }
            }
        }
    }

    private String hitungIndeksNilai(double nilai) {
        if (nilai >= 85) {
            return "A";
        } else if (nilai >= 75) {
            return "B";
        } else if (nilai >= 65) {
            return "C";
        } else if (nilai >= 55) {
            return "D";
        } else {
            return "E";
        }
    }

    private void clearAllData() {
        tvNama.setText("Nama: -");
        tvNim.setText("NIM: -");
        tvNilaiAkhir.setText("Nilai Akhir: -");
        tvIndeksNilai.setText("Indeks Nilai: -");
        imgFoto.setImageResource(R.drawable.ic_launcher_foreground);
    }
}
