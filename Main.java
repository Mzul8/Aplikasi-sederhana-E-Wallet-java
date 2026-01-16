import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        User user = new User();
        Transaksi[] riwayat = new Transaksi[100];
        int index = 0;

        boolean ulangiMenu = true;

        while (ulangiMenu) {
//            Menu
            System.out.println("\n=== MENU E-WALLET ===");
            System.out.println("1. Lihat Saldo");
            System.out.println("2. Top Up Saldo");
            System.out.println("3. Bayar");
            System.out.println("4. Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            int pilihan = input.nextInt();

//            Pilihan
            switch (pilihan) {
                case 1:
                    System.out.println("Saldo saat ini: Rp " + user.getSaldo());
                    break;

                case 2:
                    System.out.print("Jumlah top up: ");
                    double topUp = input.nextDouble();
                    user.topUp(topUp);
                    riwayat[index++] = new Transaksi("TOP UP", topUp);
                    System.out.println("Top up berhasil");
                    break;

                case 3:
                    System.out.print("Jumlah bayar: ");
                    double bayar = input.nextDouble();
                    if (user.bayar(bayar)) {
                        riwayat[index++] = new Transaksi("BAYAR", bayar);
                        System.out.println("Pembayaran berhasil");
                    } else {
                        System.out.println("Saldo tidak cukup");
                    }
                    break;

                case 4:
                    System.out.println("=== RIWAYAT TRANSAKSI ===");
                    if (index == 0) {
                        System.out.println("Belum ada transaksi");
                    } else {
                        for (int i = 0; i < index; i++) {
                            riwayat[i].tampil();
                        }
                    }
                    break;

                case 5:
                    ulangiMenu = false;
                    System.out.println("Terima kasih");
                    break;

                default:
                    System.out.println("Menu Tidak tersedia");
            }

//            Lanjutkan transaksi
            System.out.print("Lanjutkan transaksi? (y/n): ");
            char konfirmasi = input.next().charAt(0);

            if (konfirmasi != 'y' && konfirmasi != 'Y') {
                System.out.println("Transaksi dibatalkan");
                ulangiMenu = false;
            }
        }
    }
}
