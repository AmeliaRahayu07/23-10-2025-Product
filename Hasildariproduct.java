import java.time.LocalDate;
import java.util.Scanner;
public class Hasildariproduct {

    public static void main(String[] args) {
        // Membuat beberapa produk makanan
        FoodProduct produk1 = new FoodProduct("Susu Ultra", 18000, 30,
                LocalDate.of(2025, 12, 20), "Minuman");
        FoodProduct produk2 = new FoodProduct("Cheese Cake", 15000, 15,
                LocalDate.of(2025, 10, 25), "Makanan Ringan");
        FoodProduct produk3 = new FoodProduct("Beras Ramos 5kg", 65000, 10,
                LocalDate.of(2026, 1, 10), "Bahan Pokok");

        // Menampilkan semua produk
        produk1.tampilkanInfo();
        produk2.tampilkanInfo();
        produk3.tampilkanInfo();

        // Mengecek tanggal kedaluwarsa
        produk1.cekKedaluwarsa();
        produk2.cekKedaluwarsa();
        produk3.cekKedaluwarsa();

        // Simulasi pembelian
        Scanner input = new Scanner(System.in);
        System.out.print("\nMasukkan jumlah pembelian untuk Chesee Cake: ");
        int jumlah = input.nextInt();

        if (jumlah <= produk2.getStok()) {
            double total = produk2.getHarga() * jumlah;
            produk2.kurangiStok(jumlah);
            System.out.println("\n=== STRUK PEMBELIAN ===");
            System.out.println("Produk      : " + produk2.getNamaProduk());
            System.out.println("Jumlah Beli : " + jumlah);
            System.out.println("Total Bayar : Rp " + total);
            System.out.println("=========================");
        } else {
            System.out.println("Stok tidak cukup!");
        }

        input.close();
    }
}
