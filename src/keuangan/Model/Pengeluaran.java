package keuangan.Model;

public class Pengeluaran extends Transaksi {

    @Override
    public String getJenis() {
        return "PENGELUARAN";
    }

    @Override
    public double hitungDampakSaldo() {
        return -getJumlah();
    }
}