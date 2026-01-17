public class GroomingLengkap extends GroomingService {

    public GroomingLengkap() {
        namaLayanan = "Grooming Lengkap";
    }

    @Override
    public double hitungBiaya(Hewan hewan) {
        return 70000 + (hewan.getBerat() * 10000);
    }
}
