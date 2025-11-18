import java.util.Scanner;

public class SoalSatu {

}
public static void main(String[] args) {
   Scanner myObj = new Scanner(System.in);
   double jumlahProyek;
   double tarif;
   double bonus;
   double biayaLangganan;
   double biayaInternet;
   double pendapatanKotor;
   double pendapatanBersih;
   double biayaOperasional;
   double biayaPlatform;


   System.out.println("Masukkan Jumlah Proyek Yang Telah Diselesaikan");
   jumlahProyek = myObj.nextDouble();

   System.out.println("Masukkan Tarif Per Project");
   tarif = myObj.nextDouble();

   System.out.println("Masukkan bonus revisi");
   bonus = myObj.nextDouble();

   System.out.println("Masukkan Biaya Langganan Aplikasi Desain");
   biayaLangganan = myObj.nextDouble();

   System.out.println("Masukkan Biaya Internet");
   biayaInternet = myObj.nextDouble();

   pendapatanBersih = pendapatanKotor - 12% - biayaOperasional + bonus;
   System.out.println("Pendapatan Bersih= " + pendapatanBersih);

  
}