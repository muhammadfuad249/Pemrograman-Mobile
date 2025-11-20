package com.example.asistensi1;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;

public class InputActivity extends AppCompatActivity {

    private EditText etNama, etNim, etNilaiAkhir;
    private ImageView imgPreview;
    private Button btnUpload, btnKamera, btnSimpan, btnClearInput, btnBatal;

    private Uri currentImageUri;

    private static final int REQUEST_CODE_GALLERY = 101;
    private static final int REQUEST_CODE_CAMERA = 102;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        etNama = findViewById(R.id.et_nama);
        etNim = findViewById(R.id.et_nim);
        etNilaiAkhir = findViewById(R.id.et_nilai_akhir);
        imgPreview = findViewById(R.id.img_preview);
        btnUpload = findViewById(R.id.btn_upload);
        btnKamera = findViewById(R.id.btn_kamera);
        btnSimpan = findViewById(R.id.btn_simpan);
        btnClearInput = findViewById(R.id.btn_clear_input);
        btnBatal = findViewById(R.id.btn_batal);

        btnUpload.setOnClickListener(v -> {
            Intent galleryIntent = new Intent(Intent.ACTION_GET_CONTENT);
            galleryIntent.setType("image/*");
            startActivityForResult(galleryIntent, REQUEST_CODE_GALLERY);
        });

        btnKamera.setOnClickListener(v -> {
            currentImageUri = createImageUri();
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, currentImageUri);
            startActivityForResult(cameraIntent, REQUEST_CODE_CAMERA);
        });

        btnSimpan.setOnClickListener(v -> {
            simpanData();
        });

        btnClearInput.setOnClickListener(v -> {
            clearInputFields();
        });

        btnBatal.setOnClickListener(v -> {
            setResult(Activity.RESULT_CANCELED);
            finish();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK) {

            if (requestCode == REQUEST_CODE_GALLERY && data != null) {
                currentImageUri = data.getData();
                imgPreview.setImageURI(currentImageUri);
            }
            else if (requestCode == REQUEST_CODE_CAMERA) {
                imgPreview.setImageURI(currentImageUri);
            }
        }
    }

    private Uri createImageUri() {
        File imageFile = new File(getCacheDir(), "images/" + System.currentTimeMillis() + ".jpg");
        if (!imageFile.getParentFile().exists()) {
            imageFile.getParentFile().mkdirs();
        }
        String authority = getPackageName() + ".fileprovider";
        return FileProvider.getUriForFile(this, authority, imageFile);
    }

    private void simpanData() {
        String nama = etNama.getText().toString().trim();
        String nim = etNim.getText().toString().trim();
        String nilaiAkhir = etNilaiAkhir.getText().toString().trim();

        if (nama.isEmpty() || nim.isEmpty() || nilaiAkhir.isEmpty() || currentImageUri == null) {
            Toast.makeText(this, "Semua data dan foto wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent resultIntent = new Intent();
        resultIntent.putExtra("NAMA", nama);
        resultIntent.putExtra("NIM", nim);
        resultIntent.putExtra("NILAI_AKHIR", nilaiAkhir);
        resultIntent.putExtra("FOTO_URI", currentImageUri.toString());

        setResult(Activity.RESULT_OK, resultIntent);
        finish();
    }

    private void clearInputFields() {
        etNama.setText("");
        etNim.setText("");
        etNilaiAkhir.setText("");
        imgPreview.setImageResource(R.drawable.ic_launcher_foreground);
        currentImageUri = null;
    }
}
