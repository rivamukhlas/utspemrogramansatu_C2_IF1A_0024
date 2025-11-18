import java.util.Scanner;

public class SoalDua {
    public static void main(String[] args) {
        Scanner nScanner = new Scanner(System.in);

        System.out.println("Apakah Anda Seorang Freelance?");
        String confirm = nScanner.nextLine();
        String jawabUlang;
 {
    
}
        if (confirm.toLowerCase().equals("ya")) {
            System.out.println("Menu");
            System.out.println("1. Pendapatan Bersih per bulan");
            System.out.println("2. Pendapatan Bersih Per Tahun");
            System.out.println("3. Potongan Platform");
            System.out.println("4. Keluar");
            System.out.println("Masukkan Pilihan Anda");
            int pilihan = nScanner.nextInt();

            switch (pilihan) {
                case 1:
                System.out.println("Menghitung Pendapatan Bersih Per Bulan");
                double pendapatanKotor, pendapatanBersih, biayaPlatform, biayaOperasional, bonus, biayaInternet, biayaLangganan;
                System.out.println("Masukkan Pendapatan Kotor");
                pendapatanKotor = nScanner.nextDouble();
                System.out.println("Masukkan Biaya Platform");
                biayaPlatform = nScanner.nextDouble();
                System.out.println("Masukkan Biaya Operasional");
                biayaOperasional = nScanner.nextDouble();
                System.out.println("Masukkan Jumlah Bonus");
                bonus = nScanner.nextDouble();

                pendapatanBersih = pendapatanKotor - 12% - biayaOperasional + bonus;

                if (pendapatanBersih < 5.000000) {
                    System.out.println("Pendapatan Bersih=" + pendapatanBersih + "Kurang");
                } else {
                    System.out.println("Peringatan!! Pendapatan Anda Sangat Rendah");
                }
                     break;
                case 2:
                System.out.println("Menghitung pendapatan bersih per tahun");
                double pendapatan;
                System.out.println("Masukkan Pendapatan");
                pendapatan = nScanner.nextDouble();

                pendapatan = pendapatan * 12;

                if (pendapatan < 60.000000 ) {
                    System.out.println("Pendapatan=" + pendapatan + "Kurang");

                } else {
                    System.out.println("Peringatan!! Pendapatan Anda Sangat Rendah");
                }
                     break;
                case 3:
                System.out.println("Tampilkan Total Platform Setahun");
                double Platform;
                System.out.println("Masukkan potongan platform");
                Platform = nScanner.nextDouble();
                
                Platform = 5.000000 * 12;
                    break;
                case 4:
                   break; 
                default:
                System.out.println("Data Tidak Valid. Apakah Anda Ingin Mengulangi? (ya/tidak)");
                break; 

            while (jawabUlang.equalsIgnoreCase("ya"); {  
            }

                     System.out.println("Terima kasih, program selesai.");

                }
                


            }


            
        }
    }
    

