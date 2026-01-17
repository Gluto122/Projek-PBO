public class Mandi extends GroomingService {

    public Mandi() {
        namaLayanan = "Mandi";
    }

    @Override
    public double hitungBiaya(Hewan hewan) {
        return 30000 + (hewan.getBerat() * 5000);
    }
}
