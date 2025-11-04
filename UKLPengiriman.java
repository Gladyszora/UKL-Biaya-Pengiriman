import java.util.Scanner;

public class UKLPengiriman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Input data paket 
        System.out.println("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.println("Masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.println("Masukkan panjang paket (cm ): ");
        double panjang = input.nextDouble();

        System.out.println("Masukkan lebar paket (cm): ");
        double lebar = input.nextDouble();

        System.out.println("Masukkan tinggi paket (cm) ;" );
        double tinggi = input.nextDouble();

        // Hitung volume 
        Double volume = panjang * lebar * tinggi;

        // Tentukan tarif dasar per kg 
        double tarifPerKg;
        if (jarak <= 10 ) {
            tarifPerKg = 4250;
        } else {
            tarifPerKg= 6000;
        }

        // Hitung Biaya utama 
        double Biaya = berat * tarifPerKg;

        // Cek Biaya tambahan volume 
        if (volume > 100 ) {
            Biaya += 50000;
        }

        //Tamoilkan hasil
        System.out.println("\n=== Rincian Biaya Pengiriman ===");
        System.out.println("Volume paket : " + volume + "cm3" );
        System.out.println("Trif per kg : Rp " + tarifPerKg);
        System.out.println("Biaya utama :Rp" + (berat * tarifPerKg));
        if (volume > 100){
            System.out.println("Biaya tambahan volume Rp 50000");
        }
        System.out.println(">> Total Biaya pengiriman : Rp " +Biaya );
        }


    }
    

