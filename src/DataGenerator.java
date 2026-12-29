import java.util.Random;
public class DataGenerator {
    public static int[] generateData() {
        int jumlahData = 10000;
        Random rand = new Random(42);
        int[] data = new int[jumlahData];
        String namaKasus = "";
        String atribut = "";
        int nilaiMinimum = 0;
        int nilaiMaksimum = 0;
        namaKasus = "Perpustakaan";
        atribut = "Tahun Terbit";
        nilaiMinimum = 1990;
        nilaiMaksimum = 2026;
        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum
                    + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }
        System.out.println("STUDI KASUS: " + namaKasus);
        System.out.println("Atribut: " + atribut);
        System.out.println("Jumlah data: " + jumlahData);
        System.out.println("\n20 data pertama:");
        for (int i = 0; i < 20; i++) {
            System.out.print(data[i] + " ");
        }
        int min = data[0];
        int max = data[0];
        for (int i = 1; i < jumlahData; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }
        System.out.println("\nNilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);

        return data;
    }
}