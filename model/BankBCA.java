package model;

public class BankBCA extends Bank {

    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga BCA adalah 4.5%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        bankTujuan = "BCA";
        System.out.println("Transfer " + jumlah + " ke " + rekeningTujuan + " (Bank: " + bankTujuan + ")");
        System.out.println("Biaya Transfer: " + hitungBiaya(bankTujuan));
    }
}