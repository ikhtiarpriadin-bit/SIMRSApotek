package com.example.simrsapotek

data class Riwayat(
    val idLog: String,
    val idPendaftaran: String,
    val namaPasien: String,
    val unitPoli: String,
    val obatDiberikan: String,
    val jumlah: String,
    val waktuPenyerahan: String,
    var isExpanded: Boolean = false
)