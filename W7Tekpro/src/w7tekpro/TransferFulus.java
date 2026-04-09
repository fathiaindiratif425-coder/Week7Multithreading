class Account {
    int balance = 150; // Menyimpan saldo awal tiap akun
}

public class TransferFulus {
    public static void main(String[] args) throws InterruptedException {

        // Membuat dua objek akun yang akan digunakan bersama oleh thread
        Account acc1 = new Account();
        Account acc2 = new Account();

        // ===================== THREAD 1 =====================
        Thread t1 = new Thread(() -> {

            synchronized (acc1) { 
                // Mengunci objek acc1 agar tidak bisa diakses thread lain
                System.out.println("Thread 1: Mengunci acc1");

                try {
                    Thread.sleep(100); 
                    // Memberi jeda agar thread lain punya kesempatan berjalan
                    // Digunakan untuk simulasi proses dan memunculkan potensi konflik
                } catch (InterruptedException e) {
                    e.printStackTrace(); 
                    // Menangani error jika thread diinterupsi saat sleep
                }

                synchronized (acc2) { 
                    // Setelah acc1 dikunci, lanjut mengunci acc2
                    // Urutan: acc1 → acc2 (INI PENTING untuk menghindari deadlock)
                    System.out.println("Thread 1: Mengunci acc2 dan transfer uang");

                    acc2.balance += acc1.balance; 
                    // Proses transfer: saldo acc1 ditambahkan ke acc2
                    // Aman karena kedua akun sudah dikunci
                } 
                // Lock acc2 dilepas setelah keluar dari blok ini
            } 
            // Lock acc1 dilepas setelah keluar dari blok ini
        });

        // ===================== THREAD 2 =====================
        Thread t2 = new Thread(() -> {

            synchronized (acc1) { 
                // Mengunci acc1 terlebih dahulu (SAMA seperti thread 1)
                // Tujuannya agar tidak terjadi perbedaan urutan lock (mencegah deadlock)
                System.out.println("Thread 2: Mengunci acc1");

                try {
                    Thread.sleep(100); 
                    // Simulasi delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                synchronized (acc2) { 
                    // Mengunci acc2 setelah acc1
                    // Urutan tetap konsisten: acc1 → acc2
                    System.out.println("Thread 2: Mengunci acc2 dan transfer uang");

                    acc1.balance += acc2.balance; 
                    // Transfer: saldo acc2 ditambahkan ke acc1
                    // Aman karena kedua objek sudah dikunci
                } 
                // Lock acc2 dilepas
            } 
            // Lock acc1 dilepas
        });

        // Menjalankan kedua thread secara paralel
        t1.start();
        t2.start();

        // Menunggu kedua thread selesai sebelum lanjut ke bawah
        t1.join();
        t2.join();

        // Menampilkan hasil akhir setelah semua proses selesai
        System.out.println("--- HASIL AKHIR ---");
        System.out.println("Saldo Akhir acc1: " + acc1.balance);
        System.out.println("Saldo Akhir acc2: " + acc2.balance);
    }
}