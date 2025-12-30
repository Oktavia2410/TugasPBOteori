package oktavia;
public class MainPenumpang extends InputPenumpang {
    public static void main(String[] args) {

        MainPenumpang m = new MainPenumpang();

        System.out.print("Nama Penumpang : ");
        String nama = m.input.nextLine();

        System.out.print("No Tiket       : ");
        String noTiket = m.input.nextLine();

        System.out.print("Jenis (1=Reguler, 2=VIP): ");
        int jenis = m.input.nextInt();

        Penumpang p;

        if (jenis == 1) {
            p = new PenumpangReguler(nama, noTiket);
            p.tampilkanData("Reguler");
        } else {
            p = new PenumpangVIP(nama, noTiket);
            p.tampilkanData("VIP");
        }
    }
}
