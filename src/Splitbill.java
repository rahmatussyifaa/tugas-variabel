public class Splitbill {
    public static void main(String[] args) {
        int jumlahorang =5;
        double totalpesanan =345000.0;
        double persentaseservice =0.05;
        double uangtip =20000.0;

        double nominalservice = totalpesanan*persentaseservice;
        double totaltagihan = totalpesanan+nominalservice+uangtip;
        double bayarperorang = totaltagihan/jumlahorang;

        System.out.println("Biaya Layanan:Rp"+nominalservice);
        System.out.println("Total Tagihan:Rp"+totaltagihan);
        System.out.println("Bayar Perorang:"+bayarperorang);
        
    }
}
