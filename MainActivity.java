package com.example.pengingat_obat1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pengingat_obat1.AdapterObat;
import com.example.pengingat_obat1.Obat;
import com.example.pengingat_obat1.R;
import com.example.pengingat_obat1.TambahJadwal;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvObat;
    private Button btnTambah;
    private AdapterObat adapter;
    private ArrayList<Obat> listObat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Sesuaikan nama XML utama

        rvObat = findViewById(R.id.rvObat);
        btnTambah = findViewById(R.id.btnTambah);

        // Inisialisasi data contoh awal
        listObat = new ArrayList<>();
        listObat.add(new Obat("Fajar", "Paracetamol", "3 x 1", "Pagi"));

        // Setup RecyclerView
        rvObat.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AdapterObat(listObat);
        rvObat.setAdapter(adapter);

        // Navigasi ke Halaman Tambah
        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TambahJadwal.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    // Menerima data kiriman dari TambahObatActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            Obat obatBaru = (Obat) data.getSerializableExtra("OBAT_BARU");
            if (obatBaru != null) {
                listObat.add(obatBaru);
                adapter.notifyDataSetChanged(); // Refresh tampilan list
            }
        }
    }
}