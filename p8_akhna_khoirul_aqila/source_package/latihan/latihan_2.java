package source_package.latihan;

import java.util.Scanner;

public class latihan_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;
        do {
            System.out.print("Nama: ");
            String nama = input.nextLine();

            System.out.print("NIM: ");
            String nim = input.nextLine();

            System.out.println("Data : " + nama + " - " + nim);

            System.out.println("Ulangi? (y/n)");
            ulang = input.next().charAt(0);
            input.nextLine(); // biat tidak error

        } while (ulang == 'y' || ulang == 'Y');
    }
}
