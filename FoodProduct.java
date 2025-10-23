import java.time.LocalDate;

public class FoodProduct extends Product {
    private LocalDate tanggalKedaluwarsa;
    private String kategori; // contoh: minuman, makanan ringan, bahan pokok

    public FoodProduct(String namaProduk, double harga, int stok,
                       LocalDate tanggalKedaluwarsa, String kategori) {
        super(namaProduk, harga, stok);
        this.tanggalKedaluwarsa = tanggalKedaluwarsa;
        this.kategori = kategori;
    }

    public void cekKedaluwarsa() {
        LocalDate hariIni = LocalDate.now();
        if (tanggalKedaluwarsa.isBefore(hariIni)) {
            System.out.println(namaProduk + " sudah kedaluwarsa!");
        } else {
            System.out.println(namaProduk + " masih aman dikonsumsi.");
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kategori    : " + kategori);
        System.out.println("Kedaluwarsa : " + tanggalKedaluwarsa);
        System.out.println("=========================");
    }
}
