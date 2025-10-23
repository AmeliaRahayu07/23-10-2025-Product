 public class NonFoodProduct extends Product {
    private String kategori;   // Contoh: "Kebersihan", "Perawatan Tubuh"
    private String bahanUtama; // Contoh: "Cairan Pembersih", "Plastik", "Sabun"

    public NonFoodProduct(String namaProduk, double harga, int stok, String kategori, String bahanUtama) {
        super(namaProduk, harga, stok);
        this.kategori = kategori;
        this.bahanUtama = bahanUtama;
    }

    public void cekKategori() {
        System.out.println("Produk ini termasuk kategori: " + kategori);
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kategori    : " + kategori);
        System.out.println("Bahan Utama : " + bahanUtama);
        System.out.println("=========================");
    }
}

