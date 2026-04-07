package p4_akhna_khoirul_aqila.source_package.latihan;
import java.util.Scanner;

public class latihan{
    public static void main(String[] args) {
        float nilai_kehadiran, nilai_tugas, nilai_UTS, nilai_UAS, total;
        int realisasi;
        try (Scanner input = new Scanner(System.in)) {

        //S1: Input data
        System.out.print("masukan kehadiran: ");
        nilai_kehadiran = input.nextFloat();
        System.out.print("masukan nilai tugas: ");
        nilai_tugas = input.nextFloat();
        System.out.print("masukan nilai UTS: ");
        nilai_UTS = input.nextFloat();
        System.out.print("masukan nilai UAS: ");
        nilai_UAS = input.nextFloat();
        System.out.print("masukan realisasi: ");
        realisasi = input.nextInt();

        if(realisasi == 0) {
            System.out.println("Error : realisasi tidak boleh 0!");
            return;
        }

        //P1: bobot
        float kehadiran = (float) (nilai_kehadiran/realisasi * 100 * 0.10);
        float tugas = (float) (nilai_tugas * 0.20);
        float UTS = (float) (nilai_UTS * 0.30);
        float UAS = (float) (nilai_UAS * 0.40);

        total = kehadiran + tugas + UTS + UAS;
        
        
        //output
        System.out.println("kehadiran: " + kehadiran);
        System.out.println("tugas: " + tugas);
        System.out.println("UTS: " + UTS);
        System.out.println("UAS: " + UAS);
        System.out.println("total: " + total);
        
        }
    }
}