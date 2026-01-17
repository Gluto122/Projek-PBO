public class Hewan  {
    private String nama;
    private String jenis;
    private double berat;

    public Hewan(String nama, String jenis, double berat) {
        this.nama = nama;
        this.jenis = jenis;
        this.berat = berat;
    }

    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }

    public double getBerat() {
        return berat;
    }
}
