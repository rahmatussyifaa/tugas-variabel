public class Kasirkopiasli {
public static void main(String[] args) {
        // Deklarasi variabel - pakai tipe data yang tepat
        String namaPelanggan = "Budi";
        int jumlahKopi = 4;
        int hargaKopi = 18500;
        int jumlahDonat = 2;
        int hargaDonat = 5000;
        int diskonTumbler = 2000;
        double persenPajak = 0.11;

        // Perhitungan
        int totalKopi = jumlahKopi * hargaKopi;
        int totalDonat = jumlahDonat * hargaDonat;
        int totalBelanja = totalKopi + totalDonat;
        double pajak = totalBelanja * persenPajak;
        double totalAkhir = totalBelanja + pajak - diskonTumbler;

        // Tampilkan hasil
        System.out.println("===== Struk Kedai Kopi Kampus =====");
        System.out.println("Pelanggan: " + namaPelanggan);
        System.out.println("Total Kopi: Rp " + totalKopi);
        System.out.println("Total Donat: Rp " + totalDonat);
        System.out.println("Total Belanja: Rp " + totalBelanja);
        System.out.println("Pajak PPN 11%: Rp " + pajak);
        System.out.println("Diskon Tumbler: Rp " + diskonTumbler);
        System.out.println("-----------------------------------");
        System.out.println("Total Akhir Bayar: Rp " + totalAkhir);
    }
}

