<?php
include 'koneksi.php';

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $nama_pasien = $_POST['nama_pasien'];
    $nama_obat   = $_POST['nama_obat'];
    $dosis       = $_POST['dosis'];
    $waktu       = $_POST['waktu'];

    $query = "INSERT INTO tb_obat (nama_pasien, nama_obat, dosis, waktu) VALUES ('$nama_pasien', '$nama_obat', '$dosis', '$waktu')";
    
    if (mysqli_query($koneksi, $query)) {
        echo json_encode(array("status" => "success", "message" => "Data berhasil disimpan"));
    } else {
        echo json_encode(array("status" => "failed", "message" => "Gagal menyimpan data"));
    }
}
?>