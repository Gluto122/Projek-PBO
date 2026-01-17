public class PotongBulu extends GroomingService {

    public PotongBulu() {
        namaLayanan = "Potong Bulu";
    }

    @Override
    public double hitungBiaya(Hewan hewan) {
        return 40000 + (hewan.getBerat() * 7000);
    }
}
