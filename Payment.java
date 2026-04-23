public class Payment {
    // Method umum untuk proses pembayaran
    public void process(int amount) {
        System.out.println("Memproses pembayaran umum: Rp " + amount);
    }

    // Overloading: proses dengan promoCode
    public void process(int amount, String promoCode) {
        System.out.println("Memproses pembayaran: Rp " + amount + " dengan diskon kode " + promoCode);
    }
}