import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int[] fullData = DataGenerator.generateData();
        Scanner scanner = new Scanner(System.in);

        System.out.println("TUGAS BESAR: SORTING & SEARCHING PERPUSTAKAAN");
        System.out.println("1. Demo");
        System.out.println("2. Tabel Rata - Rata");
        System.out.print("Pilih mode: ");

        int choice = 2;
        if (scanner.hasNextInt()) {
            choice = scanner.nextInt();
        }
        System.out.println();

        if (choice == 1) {
            RunMode.runDemo(fullData, scanner);
        }
        if (choice == 2) {
            RunMode.runInstantCalc(fullData);
        }

        scanner.close();
    }

    
}