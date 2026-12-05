package keuangan.Controller;

import keuangan.Model.User;

// Menyimpan user yang sedang login. Anggota lain bisa memakai
// Session.getUserAktif().getId() untuk mengisi kolom id_user pada transaksi.
public class Session {
    private static User userAktif;

    private Session() {
    }

    public static void login(User user) {
        userAktif = user;
    }

    public static void logout() {
        userAktif = null;
    }

    public static User getUserAktif() {
        return userAktif;
    }

    public static boolean sudahLogin() {
        return userAktif != null;
    }
}
