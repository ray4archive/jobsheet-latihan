import java.util.Scanner;

public class NilaiMhs28 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double nilaiTugas){
        return (kuis * 0.35) +  (uts * 0.15) + (uas * 0.30) + (nilaiTugas * 0.20);
    }

    public static String tentukanStatus(double na){
        if (na > 50){
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilaiValid(String label){
        Scanner sc = new Scanner(System.in);
        double nilai;

        do {
            System.out.println("Masukkan nilai " + label + " (0-100): ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100){
                System.out.println("Nilai tidak valid, ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        do {
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid("Kuis");
            double uts = inputNilaiValid("UTS");
            double uas = inputNilaiValid("UAS");
            
            double totalTugas = 0;
            for (int i = 1; i <= 5; i++){
                totalTugas += inputNilaiValid("Tugas" + i);
            }
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, uas);
            String status = tentukanStatus(na);

            System.out.printf("Mahasiswa: %s | Nilai Akhir: %.2f | Status: %s\n", nama, na, status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")){
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            sc.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("Rekap Akhir Kelas");
        System.out.println("Jumlah Mahasiswa    : " + jumlahMahasiswa);
        System.out.println("Jumlah Lulus        : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus  : " + jumlahTidakLulus);
    }
}
