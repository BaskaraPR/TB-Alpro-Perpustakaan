import java.util.Arrays;
import java.util.Scanner;

public class RunMode {
    public static void runDemo(int[] fullData, Scanner scanner) {
        System.out.println("DEMO: BEFORE & AFTER SORTING (20 dari 100 data)");

        int[] sampleBefore = Arrays.copyOf(fullData, 100);
        int[] sampleSelection = Arrays.copyOf(sampleBefore, sampleBefore.length);
        int[] sampleQuick = Arrays.copyOf(sampleBefore, sampleBefore.length);

        System.out.print("Sebelum Sorting : ");
        Helpers.printPreview(sampleBefore, 20);

        long selComp = SelectionSort.sort(sampleSelection);
        System.out.print("Selection Sort  : ");
        Helpers.printPreview(sampleSelection, 20);
        System.out.println("  -> Perbandingan Selection Sort: " + selComp);

        long quickComp = QuickSort.sort(sampleQuick);
        System.out.print("Quick Sort      : ");
        Helpers.printPreview(sampleQuick, 20);
        System.out.println("  -> Perbandingan Quick Sort    : " + quickComp);

        System.out.println("\n--- Demo Pencarian (pada 100 data terurut ascending) ---");
        System.out.print("Masukkan tahun terbit yang dicari (1990-2026): ");
        int target = scanner.hasNextInt() ? scanner.nextInt() : sampleQuick[50];

        LinearSearch.Result linRes = LinearSearch.search(sampleQuick, target);
        System.out.println("Linear Search    -> " + Helpers.formatSearchResult(linRes.index, linRes.comparisons));

        FibonacciSearch.Result fibRes = FibonacciSearch.search(sampleQuick, target);
        System.out.println("Fibonacci Search -> " + Helpers.formatSearchResult(fibRes.index, fibRes.comparisons));
        System.out.println();
    }

    public static void runInstantCalc(int[] fullData) {
        int[] sizes = {100, 1000, 5000, 10000};

        System.out.println("========================================================");
        System.out.println("HASIL EKSPERIMEN SORTING (Rata-rata 5 percobaan)");
        System.out.println("========================================================");
        System.out.printf("%-15s | %-7s | %-11s | %-15s | %-12s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata Waktu (ns)", "Perbandingan");
        System.out.println("---------------------------------------------------------------------");

        for (int size : sizes) {
            int[] randomArr = Arrays.copyOf(fullData, size);
            int[] ascArr = Arrays.copyOf(randomArr, size);
            Arrays.sort(ascArr);
            int[] descArr = Helpers.reverseArray(ascArr);

            Helpers.runSortTest("Quick Sort", size, "Random", randomArr, false);
            Helpers.runSortTest("Quick Sort", size, "Ascending", ascArr, false);
            Helpers.runSortTest("Quick Sort", size, "Descending", descArr, false);

            Helpers.runSortTest("Selection Sort", size, "Random", randomArr, true);
            Helpers.runSortTest("Selection Sort", size, "Ascending", ascArr, true);
            Helpers.runSortTest("Selection Sort", size, "Descending", descArr, true);
        }

        System.out.println("\n========================================================");
        System.out.println("HASIL EKSPERIMEN SEARCHING (Rata-rata 5 percobaan)");
        System.out.println("========================================================");
        System.out.printf("%-18s | %-7s | %-15s | %-15s | %-12s%n",
                "Algoritma", "Ukuran", "Posisi Target", "Rata Waktu (ns)", "Perbandingan");
        System.out.println("------------------------------------------------------------------------");

        for (int size : sizes) {
            int[] sortedArr = Arrays.copyOf(fullData, size);
            Arrays.sort(sortedArr);

            int targetAwal = sortedArr[0];
            int targetTengah = sortedArr[size / 2];
            int targetAkhir = sortedArr[size - 1];
            int targetNotFound = 9999;

            Helpers.runSearchTest("Linear Search", size, "Awal", sortedArr, targetAwal, true);
            Helpers.runSearchTest("Linear Search", size, "Tengah", sortedArr, targetTengah, true);
            Helpers.runSearchTest("Linear Search", size, "Akhir", sortedArr, targetAkhir, true);
            Helpers.runSearchTest("Linear Search", size, "Tidak Ditemukan", sortedArr, targetNotFound, true);

            Helpers.runSearchTest("Fibonacci Search", size, "Awal", sortedArr, targetAwal, false);
            Helpers.runSearchTest("Fibonacci Search", size, "Tengah", sortedArr, targetTengah, false);
            Helpers.runSearchTest("Fibonacci Search", size, "Akhir", sortedArr, targetAkhir, false);
            Helpers.runSearchTest("Fibonacci Search", size, "Tidak Ditemukan", sortedArr, targetNotFound, false);
        }
    }
}
