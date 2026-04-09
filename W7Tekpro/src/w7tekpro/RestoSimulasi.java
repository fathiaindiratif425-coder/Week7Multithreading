class Resto {
    private int chickenStock = 100; // Stok awal ayam

    public synchronized void serveCustomer(String cashierName) {
        // synchronized → hanya 1 thread bisa masuk method ini dalam satu waktu
        // Mencegah race condition pada variabel chickenStock

        if (chickenStock > 0) {
            // Mengecek apakah stok masih tersedia

            try {
                Thread.sleep(10);
                // Simulasi delay
                // Tidak akan menyebabkan race condition karena sudah synchronized
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            chickenStock--; 
            // Mengurangi stok dengan aman (tidak bisa diakses thread lain saat ini)

            System.out.println(cashierName + 
                " berhasil menjual 1 ayam. Sisa stok: " + chickenStock);

        } else {
            // Jika stok habis
            System.out.println(cashierName + " gagal: Stok Habis!");
        }
    }

    public int getRemainingStock() {
        return chickenStock; 
        // Mengembalikan sisa stok
    }
}

public class RestoSimulasi {
    public static void main(String[] args) throws InterruptedException {

        Resto ayamJuicyLuicyGallagher = new Resto();
        // Shared object (dipakai semua thread)

        Runnable task = () -> {
            for (int i = 0; i < 40; i++) {
                // Setiap kasir melayani 40 pelanggan

                ayamJuicyLuicyGallagher.serveCustomer(
                    Thread.currentThread().getName()
                );
            }
        };

        Thread kasir1 = new Thread(task, "Kasir-A");
        Thread kasir2 = new Thread(task, "Kasir-B");
        Thread kasir3 = new Thread(task, "Kasir-C");

        // Menjalankan thread secara paralel
        kasir1.start();
        kasir2.start();
        kasir3.start();

        // Menunggu semua thread selesai
        kasir1.join();
        kasir2.join();
        kasir3.join();

        // Menampilkan hasil akhir stok
        System.out.println("--- HASIL AKHIR STOK: " + 
            ayamJuicyLuicyGallagher.getRemainingStock() + " ---");
    }
}