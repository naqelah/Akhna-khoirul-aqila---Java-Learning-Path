package p2_akhna_khoirul_aqila.source_package.latihan;
import java.util.Scanner;

public class latihan_1 {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        String nama;

        System.out.print("Input nama: ");
        nama = input.nextLine();

        System.out.println("Nama: " + nama);

        input.close();
    }
}