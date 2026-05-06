package source_package.tugas;

import java.util.Scanner;

public class soal_1_InputNilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;
        do {
            System.out.print("Masukan nilai: ");
            String nilai = input.nextLine();

            System.out.println("Data : " + nilai);

            System.out.println("Ulangi? (y/n)");
            ulang = input.next().charAt(0);
            input.nextLine(); // biat tidak error

        } while (ulang == 'y' || ulang == 'Y');
    }
}