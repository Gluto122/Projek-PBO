import java.io.FileWriter;
import java.io.IOException;

public class SimpanFile {

    public static void simpanHewan(Hewan hewan) {
        try (FileWriter writer = new FileWriter("data_hewan.txt", true)) {
            writer.write(
                    hewan.getNama() + "," +
                            hewan.getJenis() + "," +
                            hewan.getBerat() + "\n"
            );
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data hewan!");
        }
    }

    public static void simpanTransaksi(Hewan hewan, GroomingService layanan, double total) {
        try (FileWriter writer = new FileWriter("histori_transaksi.txt", true)) {
            writer.write(
                    "Hewan: " + hewan.getNama() +
                            " | Jenis: " + hewan.getJenis() +
                            " | Layanan: " + layanan.getNamaLayanan() +
                            " | Total: Rp " + total + "\n"
            );
        } catch (IOException e) {
            System.out.println("Gagal menyimpan histori transaksi!");
        }
    }
}
