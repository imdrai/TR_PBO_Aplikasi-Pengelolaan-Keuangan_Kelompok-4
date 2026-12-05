package keuangan.Model;

// Inheritance: mewarisi semua atribut dan method Transaksi.
public class Pemasukan extends Transaksi {

    @Override
    public String getJenis() {
        return "PEMASUKAN";
    }

    @Override
    public double hitungDampakSaldo() {
        return getJumlah();
    }
}