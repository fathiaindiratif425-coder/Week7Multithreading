import java.util.Scanner;

// Class untuk thread penjumlahan
class SumTask extends Thread {
    private int start, end;
    private int partialSum;

    public SumTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public void run() {
        partialSum = 0;

        // Menjumlahkan dari start sampai end
        for (int i = start; i <= end; i++) {
            partialSum += i;
        }

        // Menampilkan tugas thread
        System.out.println(Thread.currentThread().getName() +
                " menjumlahkan " + start + " - " + end +
                " | Hasil parsial: " + partialSum);
    }

    public int getPartialSum() {
        return partialSum;
    }
}

public class ParallelSum {
    public static void main(String[] args) throws InterruptedException {

        Scanner input = new Scanner(System.in);

        // Input dari user
        System.out.print("Masukkan jumlah thread: ");
        int numThreads = input.nextInt();

        System.out.print("Masukkan angka akhir: ");
        int maxNumber = input.nextInt();

        // Array untuk menyimpan thread
        SumTask[] threads = new SumTask[numThreads];

        int range = maxNumber / numThreads; // ukuran tiap bagian
        int start = 1;

        // Membuat Thread
        for (int i = 0; i < numThreads; i++) {

            int end;

            if (i == numThreads - 1) {
                // Thread terakhir mengambil sisa
                end = maxNumber;
            } else {
                end = start + range - 1;
            }

            threads[i] = new SumTask(start, end);
            threads[i].setName("Thread-" + (i + 1));

            start = end + 1;
        }

        // Menjalankan Thread
        for (int i = 0; i < numThreads; i++) {
            threads[i].start();
        }

        // Menunggu Thread
        for (int i = 0; i < numThreads; i++) {
            threads[i].join();
        }

        // Menggabungkan Hasil
        int totalSum = 0;

        for (int i = 0; i < numThreads; i++) {
            totalSum += threads[i].getPartialSum();
        }

        // Output akhir
        System.out.println("\n=== HASIL AKHIR ===");
        System.out.println("Total penjumlahan: " + totalSum);
    }
}