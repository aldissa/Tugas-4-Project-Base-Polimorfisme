package model;

public class BankBNI extends Bank {

    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga BNI adalah 4%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        bankTujuan = "BNI";
        System.out.println("Transfer " + jumlah + " ke " + rekeningTujuan + " (Bank: " + bankTujuan + ")");
        System.out.println("Biaya Transfer: " + hitungBiaya(bankTujuan));
    }
}