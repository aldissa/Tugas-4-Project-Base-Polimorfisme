package app;

import java.util.Scanner;
import model.Bank;
import model.BankBNI;
import model.BankBCA;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Bank bank = new Bank();
        BankBNI bni = new BankBNI();
        BankBCA bca = new BankBCA();

        System.out.println("=== SIMULASI BANK ===");

        System.out.print("Masukkan jumlah uang: ");
        int jumlah = input.nextInt();
        input.nextLine();

        System.out.print("Rekening tujuan: ");
        String rek = input.nextLine();

        System.out.print("Bank tujuan (BNI/BCA/Lain): ");
        String bankTujuan = input.nextLine();

        System.out.println("\n=== HASIL ===");

        // Overloading
        bank.transferUang(jumlah, rek);
        bank.transferUang(jumlah, rek, bankTujuan);
        bank.transferUang(jumlah, rek, bankTujuan, "Bayar hutang");

        // Overriding
        if (bankTujuan.equalsIgnoreCase("BNI")) {
            bni.transferUang(jumlah, rek, bankTujuan);
            bni.sukuBunga();
        } else if (bankTujuan.equalsIgnoreCase("BCA")) {
            bca.transferUang(jumlah, rek, bankTujuan);
            bca.sukuBunga();
        } else {
            bank.sukuBunga();
        }

        input.close();
    }
}