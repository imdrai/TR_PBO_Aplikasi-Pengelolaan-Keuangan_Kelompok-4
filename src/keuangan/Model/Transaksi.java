package keuangan.Model;

import java.time.LocalDate;

// Abstraction: Transaksi tidak dibuat langsung, hanya lewat Pemasukan atau Pengeluaran.
public abstract class Transaksi {
    // Encapsulation: atribut private, diakses lewat getter dan setter.
    private int id;
    private LocalDate tanggal;
    private int idKategori;
    private double jumlah;
    private String keterangan;
    private int idUser;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    // Polymorphism: tiap subclass mengisi method ini dengan caranya sendiri.
    public abstract String getJenis();

    public abstract double hitungDampakSaldo();
}