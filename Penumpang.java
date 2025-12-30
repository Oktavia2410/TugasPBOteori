package oktavia;
import java.util.Scanner;

// ================= ABSTRACT CLASS =================
abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    public abstract double hitungHargaTiket();

    //Overloading
    public void tampilkanData() {
        System.out.println("\nNama       : " + nama);
        System.out.println("No Tiket   : " + noTiket);
        System.out.println("Harga Tiket: Rp " + hitungHargaTiket());
    }

    public void tampilkanData(String jenis) {
        tampilkanData();
        System.out.println("Jenis      : " + jenis);
    }
}

// ================= REGULER =================
class PenumpangReguler extends Penumpang {

    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket);
    }

    @Override
    public double hitungHargaTiket() {
        return 50000;
    }
}

// ================= VIP =================
class PenumpangVIP extends Penumpang {

    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }

    @Override
    public double hitungHargaTiket() {
        return 100000;
    }
}

// ================= INPUT =================
class InputPenumpang {
    protected Scanner input = new Scanner(System.in);
}
