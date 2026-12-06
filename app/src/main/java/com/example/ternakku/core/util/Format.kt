package com.example.ternakku.core.util

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.Period
import java.util.Date
import java.util.Locale

fun formatRupiah(value: Number): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    return formatter.format(value).replace(",00", "")
}

fun formatTanggal(value: String): String {
    return runCatching {
        val source = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val target = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
        target.format(source.parse(value) ?: return value)
    }.getOrDefault(value)
}

fun formatUmurTernak(tanggalLahir: String, hariIni: LocalDate = LocalDate.now()): String {
    return runCatching {
        val lahir = LocalDate.parse(tanggalLahir)
        val umur = Period.between(lahir, hariIni)
        when {
            umur.years > 0 -> "${umur.years} tahun ${umur.months} bulan"
            umur.months > 0 -> "${umur.months} bulan"
            else -> "${umur.days} hari"
        }
    }.getOrDefault("-")
}
