import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        tampilkanHeader();

        Hewan hewan = inputDataHewan();

        tampilkanMenuLayanan();
        GroomingService layanan = pilihLayanan();

        Transaksi transaksi = new Transaksi(hewan, layanan);
        transaksi.tampilkanStruk();

        SimpanFile.simpanHewan(hewan);
        SimpanFile.simpanTransaksi(
                hewan,
                layanan,
                transaksi.getTotalBiaya()
        );


        System.out.println("Terima kasih telah menggunakan layanan kami 🐾");
    }

    // ================= MENU METHODS =================

    static void tampilkanHeader() {
        System.out.println("=====================================");
        System.out.println("   PET GROOMING CARE MANAGER SYSTEM   ");
        System.out.println("=====================================");
    }

    static Hewan inputDataHewan() {
        System.out.println("\n--- INPUT DATA HEWAN ---");
        System.out.print("Nama Hewan   : ");
        String nama = input.nextLine();

        System.out.print("Jenis Hewan  : ");
        String jenis = input.nextLine();

        System.out.print("Berat Hewan (kg): ");
        double berat = input.nextDouble();
        input.nextLine(); // clear buffer

        return new Hewan(nama, jenis, berat);
    }

    static void tampilkanMenuLayanan() {
        System.out.println("\n--- PILIH LAYANAN GROOMING ---");
        System.out.println("1. 🛁 Mandi");
        System.out.println("2. ✂ Potong Bulu");
        System.out.println("3. 🐶 Grooming Lengkap");
        System.out.println("-------------------------------------");
    }

    static GroomingService pilihLayanan() {
        int pilihan = 0;
        GroomingService layanan = null;

        do {
            System.out.print("Masukkan pilihan [1-3]: ");

            if (input.hasNextInt()) {
                pilihan = input.nextInt();

                switch (pilihan) {
                    case 1:
                        layanan = new Mandi();
                        break;
                    case 2:
                        layanan = new PotongBulu();
                        break;
                    case 3:
                        layanan = new GroomingLengkap();
                        break;
                    default:
                        System.out.println("❌ ERROR: Pilihan tidak tersedia!");
                }
            } else {
                System.out.println("❌ ERROR: Input harus berupa angka!");
                input.next();
            }

        } while (layanan == null);

        return layanan;
    }

}
