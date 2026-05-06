package source_package.tugas;

import java.util.Scanner;

public class soal_2_menghitungjumlahnilai {
    
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;
        do {
            System.out.print("Masukan nilai pertama: ");
            String nilai_1 = input.nextLine();

            System.out.print("Maukan nilai kedua: ");
            String nilai_2 = input.nextLine();

            System.out.print("Masukan nilai ketiga: ");
            String nilai_3 = input.nextLine(); 

            int jumlah =Integer.parseInt(nilai_1) + Integer.parseInt(nilai_2) + Integer.parseInt(nilai_3);    

            System.out.println("Jumlah nilai: " + jumlah);

            System.out.println("Ulangi? (y/n)");
            ulang = input.next().charAt(0);
            input.nextLine(); // biat tidak error

        } while (ulang == 'y' || ulang == 'Y');
    }
}