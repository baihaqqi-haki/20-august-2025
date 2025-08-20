import java.util.Scanner;

public class perhitungandiskon {
    public static void main(String[] args) {
        double totalbeli,diskon,hargaakhir,bayar,kembalian;

        Scanner input = new Scanner (System.in);
        System.out.println("masukan total pembelian");
        totalbeli = input.nextDouble();

        if(totalbeli > 500000){
            System.out.println("mendapat diskon 20%");
            diskon = (0.2)*totalbeli;
        }else if(totalbeli > 300000){
            System.out.println("mendapatkan diskon 15%");
            diskon = (0.15)*totalbeli;
        }else if (totalbeli > 100000){
            System.out.println("mendapatkan diskon 10%");
            diskon = (0.1)*totalbeli;
        }else{
            System.out.println("tidak ada diskon");
            diskon=0;
        }

        hargaakhir = totalbeli - diskon;
        System.out.println("harga akhir "+hargaakhir);
        System.out.println("masukan pembayaran ");
        bayar = input.nextDouble();
        kembalian = bayar-hargaakhir;
        System.out.println("kembalian anda "+kembalian);

        
        
    }
}

