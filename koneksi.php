<?php
$host = "localhost";
$user = "root";
$pass = "";
$db   = "pengingat_obat"; // Ubah sesuai nama database di phpMyAdmin

$koneksi = mysqli_connect($host, $user, $pass, $db);

if (!$koneksi) {
    die("Koneksi gagal: " . mysqli_connect_error());
}
echo "Koneksi database berhasil!";
?>