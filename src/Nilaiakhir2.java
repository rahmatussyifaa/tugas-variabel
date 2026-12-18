public class Nilaiakhir2 {
    public static void main (String[]args) {
        String nama = "siti";
        String nim ="2024001";
        int nilaiTugas = 85;
        int nilaiUTS = 78;
        int nilaiUAS = 90;
        double bobotTugas = 0.30;
        double bobotUTS = 0.30;
        double bobotUAS = 0.40;
        double nilaiAkhir = (nilaiTugas*bobotTugas)+(nilaiUTS*bobotUTS)+(nilaiUAS*bobotUAS);

        System.out.println("Nilai Akhir Mata Kuliah");
        System.out.println("Nama:"+nama);
        System.out.println("NIM:"+nim);
        System.out.println("Nilai Akhir:"+nilaiAkhir);




    }
}