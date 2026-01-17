public class Transaksi {
    private Hewan hewan;
    private GroomingService layanan;
    private double totalBiaya;

    public Transaksi(Hewan hewan, GroomingService layanan) {
        this.hewan = hewan;
        this.layanan = layanan;
        this.totalBiaya = layanan.hitungBiaya(hewan);
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void tampilkanStruk() {
        System.out.println("=== STRUK GROOMING ===");
        System.out.println("Nama Hewan   : " + hewan.getNama());
        System.out.println("Jenis Hewan  : " + hewan.getJenis());
        System.out.println("Layanan     : " + layanan.getNamaLayanan());
        System.out.println("Total Biaya : Rp " + totalBiaya);
        System.out.println("=====================");
    }
}
