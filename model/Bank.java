package model;

public class Bank {

    // 1. Transfer biasa
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer " + jumlah + " ke " + rekeningTujuan);
    }

    // 2. Transfer beda bank
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer " + jumlah + " ke " + rekeningTujuan + " (Bank: " + bankTujuan + ")");
    }

    // 3. Transfer + berita
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer " + jumlah + " ke " + rekeningTujuan +
                " (Bank: " + bankTujuan + ")");
        System.out.println("Berita: " + berita);
    }

    // Suku bunga default
    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    // BONUS: biaya transfer
    public int hitungBiaya(String bankTujuan) {
        if (bankTujuan.equalsIgnoreCase("BCA") || bankTujuan.equalsIgnoreCase("BNI")) {
            return 6500;
        }
        return 0;
    }
}