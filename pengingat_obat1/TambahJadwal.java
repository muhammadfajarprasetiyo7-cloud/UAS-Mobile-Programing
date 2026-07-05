package com.example.pengingat_obat1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import java.util.HashMap;
import java.util.Map;

    public class TambahJadwal extends AppCompatActivity {

        private EditText etNamaPasien, etNamaObat, etDosis, etWaktu;
        private Button btnSimpan;

        // URL backend untuk proses insert data
        private final String URL_CREATE = "http://192.168.100.9/pengingat1/tambah_obat.php";

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.tambah_jadwal);

            // Inisialisasi komponen view dari XML
            etNamaPasien = findViewById(R.id.etNamaPasien);
            etNamaObat = findViewById(R.id.etNamaObat);
            etDosis = findViewById(R.id.etDosis);
            etWaktu = findViewById(R.id.etWaktu);
            btnSimpan = findViewById(R.id.btnSimpan);

            btnSimpan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String pasien = etNamaPasien.getText().toString().trim();
                    String obat = etNamaObat.getText().toString().trim();
                    String dosis = etDosis.getText().toString().trim();
                    String waktu = etWaktu.getText().toString().trim();

                    if (pasien.isEmpty() || obat.isEmpty() || dosis.isEmpty() || waktu.isEmpty()) {
                        Toast.makeText(TambahJadwal.this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show();
                    } else {
                        // 1. Buat objek data obat baru
                        Obat obatBaru = new Obat(pasien, obat, dosis, waktu);

                        // 2. Bungkus data ke dalam Intent
                        Intent intentResult = new Intent();
                        intentResult.putExtra("OBAT_BARU", obatBaru);// "OBAT_BARU" adalah kunci (key)

                        Toast.makeText(TambahJadwal.this, "Tombol Simpan Berhasil Diklik!", Toast.LENGTH_SHORT).show(); simpanDataKeMySQL();

                        // 3. Set hasil sukses dan tutup halaman ini
                        setResult(RESULT_OK, intentResult);
                        finish();
                    }
                }
            });
        }

        private void simpanDataKeMySQL() {
            final String namaPasien = etNamaPasien.getText().toString().trim();
            final String namaObat = etNamaObat.getText().toString().trim();
            final String dosis = etDosis.getText().toString().trim();
            final String waktu = etWaktu.getText().toString().trim();

            // Validasi agar inputan tidak boleh kosong
            if (TextUtils.isEmpty(namaPasien) || TextUtils.isEmpty(namaObat) ||
                    TextUtils.isEmpty(dosis) || TextUtils.isEmpty(waktu)) {
                Toast.makeText(this, "Gagal: Semua kolom wajib diisi!", Toast.LENGTH_LONG).show();
                return;
            }

            // Jika lolos validasi, tampilkan pesan proses dimulai
            Toast.makeText(this, "Sedang mengirim data ke server...", Toast.LENGTH_SHORT).show();

            // MenggunakangetApplicationContext() agar RequestQueue Volley lebih stabil
            RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

            StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_CREATE,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            // Memunculkan respon asli dari file PHP
                            Toast.makeText(TambahJadwal.this, "Respon Server: " + response, Toast.LENGTH_LONG).show();
                            finish(); // Tutup halaman form
                        }
                    }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    // Menampilkan error secara mendetail jika terjadi kendala jaringan/server
                    Log.e("VOLLEY_ERROR", error.toString());
                    Toast.makeText(TambahJadwal.this, "Koneksi Gagal: " + error.toString(), Toast.LENGTH_LONG).show();
                }
            }) {
                @Override
                protected Map<String, String> getParams() {
                    // Mengirimkan parameter data sesuai dengan kolom database
                    Map<String, String> params = new HashMap<>();
                    params.put("nama_pasien", namaPasien);
                    params.put("nama_obat", namaObat);
                    params.put("dosis", dosis);
                    params.put("waktu", waktu);
                    return params;
                }
            };

            queue.add(stringRequest);
        }
    }

