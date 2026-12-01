package UTS;
import java.util.Scanner;

public class atmUISI {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int pin = 1234;
        int sisa_coba = 3;
        int saldo = 1500000;
        int jumlah_transaksi = 0;
        int total_admin = 0;

        System.out.println("===============================");
        System.out.println("        BANK UISI - ATM");
        System.out.println("===============================");


        while (sisa_coba > 0) {
            System.out.print("PIN : ");
            int input = in.nextInt();

            if (input == pin) {
                System.out.println("PIN benar. Selamat datang!");
                System.out.println("");
                System.out.println("Saldo awal : Rp" + saldo);
                break;
            } else {
                sisa_coba--;

                if (sisa_coba > 0) {
                    System.out.println("PIN salah. Sisa percobaan: " + sisa_coba);
                } else {
                    System.out.println("Silahkan coba lagi nanti.");
                    in.close();
                    return;
                }
            }
        }

        for (int jalan = 1; jalan == 1;) {
            System.out.println("1. Cek Saldo  2. Setor  3. Tarik  0. Keluar");
            System.out.print("Pilih menu : ");
            int menu = in.nextInt();
            if (menu == 1) {
                jumlah_transaksi++;
                System.out.println("Saldo Anda : Rp" + saldo);
            } 
            else if (menu == 2) {
                System.out.print("Jumlah setor : ");
                int setor = in.nextInt();
                if (setor > 0) {
                    saldo += setor;
                    jumlah_transaksi++;
                    System.out.println("Saldo sekarang : Rp" + saldo);
                } else {
                    System.out.println("Masukkan jumlah setor yang valid");
                }
            } 
            else if (menu == 3) {
                System.out.print("Jumlah tarik : ");
                int tarik = in.nextInt();
                if (tarik > 0) {
                    int admin = 0;
                    if (tarik > 100000) {
                        admin = 2500;
                    }

                    if (tarik + admin <= saldo) {
                        saldo -= (tarik + admin);
                        total_admin += admin;
                        jumlah_transaksi++;
                        System.out.println("Jumlah nominal : Rp" + tarik);
                        System.out.println("Biaya admin : Rp" + admin);
                        System.out.println("Saldo sekarang : Rp" + saldo);
                    } else {
                        System.out.println("Saldo tidak mencukupi.");
                    } 
                } else {
                    System.out.println("Jumlah tarik harus lebih dari 0.");
                }
            } else if(menu == 0) {
                System.out.println("-----------------------------------");
                System.out.println("          RINGKASAN SESI");
                System.out.println("-----------------------------------");
                System.out.println("Jumlah transaksi  : Rp" + jumlah_transaksi);
                System.out.println("Total biaya admin : Rp" + total_admin);
                System.out.println("Saldo akhir       : Rp" + saldo);
                System.out.println("-----------------------------------");
                System.out.println("Terima kasih telah menggunakan ATM UISI!");
                    jalan = 0;  
            } else {
                System.out.println("Pilihan tidak dikenal.");
            }
        }
        in.close();
    }
}
