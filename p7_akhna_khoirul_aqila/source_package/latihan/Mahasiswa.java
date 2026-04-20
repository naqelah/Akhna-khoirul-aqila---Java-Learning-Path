package p7_akhna_khoirul_aqila.source_package.latihan;
import java.util.Scanner;

public class Mahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama_anda = "";
        String jurusan = "";
        String kelas = "";

        System.out.println("=== MENU ===");
        System.out.println("1. Masukan nama");
        System.out.println("2. Masukan Jurusan");
        System.out.println("3. Pilih kelas Reguler");
        System.out.println("4. Tampilkan Data");
        System.out.print("Masukkan pilihan: ");
        int pilihan = input.nextInt();
        input.nextLine();

        switch (pilihan) {
            case 1:
                System.out.print("Masukkan nama: ");
                nama_anda = input.nextLine();

            case 2:
                System.out.print("Masukkan jurusan: ");
                jurusan = input.nextLine();

            case 3:
                System.out.print("Masukkan kelas reguler (Reg A/Reg B/Reg C): ");
                kelas = input.nextLine();

            case 4:
                System.out.println("\n=== DATA MAHASISWA ===");
                System.out.println("Nama: " + nama_anda);
                System.out.println("Jurusan: " + jurusan);
                
                switch (kelas.toUpperCase()) {
                    case "REG A":
                        System.out.println("Kelas: Reguler A");
                        break;
                    case "REG B":
                        System.out.println("Kelas: Reguler B");
                        break;
                    case "REG C":
                        System.out.println("Kelas: Reguler C");
                        break;
                    default:
                        System.out.println("Kelas tidak ada");
                }
                break;

            default:
                System.out.println("Pilihan tidak ada");
        }
    }
}