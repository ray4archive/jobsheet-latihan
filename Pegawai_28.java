import java.util.Scanner;

public class Pegawai_28 {
    public static int cariJamTerbanyak(int[] jamKerja){
        int max = jamKerja[0];
        for (int jam : jamKerja){
            if (jam > max){
                max = jam;
            }
        }
        return max;
    }

    public static String temukanStatusLembur(int totalJam){
        if (totalJam > 40){
            return "LEMBUR";
        } else {
            return "TIDAK LEBUR";
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++){
            System.out.print("Nama Pegawai ke-" + (i+1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++){
                int jam;
                do {
                    System.out.print("Jam kerja hari " + (j+1) + " (0-12): ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12){
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
            }
            sc.nextLine();
        }

        System.out.println("Total jam kerja per hari.");
        int maxHariTotal = -1;
        int hariTertinggi = 0;

        for (int j = 0; j < 5; j++){
            int totalPerHari = 0;
            for (int i = 0; i < jumlahPegawai; i++){
                totalPerHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari + " jam");

            if (totalPerHari > maxHariTotal){
                maxHariTotal = totalPerHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + hariTertinggi + " (" + maxHariTotal + " jam)");
    }
}
