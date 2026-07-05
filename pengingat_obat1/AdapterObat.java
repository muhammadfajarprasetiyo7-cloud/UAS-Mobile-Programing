package com.example.pengingat_obat1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class AdapterObat extends RecyclerView.Adapter<AdapterObat.ObatViewHolder> {

    private ArrayList<Obat> listObat;

    public AdapterObat(ArrayList<Obat> listObat) {
        this.listObat = listObat;
    }

    @NonNull
    @Override
    public ObatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Ganti 'item_obat' sesuai nama file XML CardView kamu
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_obat, parent, false);
        return new ObatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ObatViewHolder holder, int position) {
        Obat obat = listObat.get(position);
        holder.itemNamaObat.setText(obat.getNamaObat());
        holder.itemNamaPasien.setText("Pasien: " + obat.getNamaPasien());
        holder.itemDosis.setText("Dosis: " + obat.getDosis());
        holder.itemWaktu.setText("Waktu: " + obat.getWaktu());
    }

    @Override
    public int getItemCount() {
        return listObat.size();
    }

    public static class ObatViewHolder extends RecyclerView.ViewHolder {
        TextView itemNamaObat, itemNamaPasien, itemDosis, itemWaktu;

        public ObatViewHolder(@NonNull View itemView) {
            super(itemView);
            itemNamaObat = itemView.findViewById(R.id.itemNamaObat);
            itemNamaPasien = itemView.findViewById(R.id.itemNamaPasien);
            itemDosis = itemView.findViewById(R.id.itemDosis);
            itemWaktu = itemView.findViewById(R.id.itemWaktu);
        }
    }
}
