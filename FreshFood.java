   import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FreshFood extends Product { 
    private LocalDate tanggalPanen;
    private LocalDate tanggalKedaluwarsa;
    private String asalProduk;

    // Konstruktor (memanggil superclass Product)
    public FreshFood(String namaProduk, double harga, int stok,
                     LocalDate tanggalPanen, LocalDate tanggalKedaluwarsa, String asalProduk) {
        super(namaProduk, harga, stok);  // ✅ Memanggil konstruktor superclass
        this.tanggalPanen = tanggalPanen;
        this.tanggalKedaluwarsa = tanggalKedaluwarsa;
        this.asalProduk = asalProduk;
    }

    // Method untuk mengecek kesegaran
    public void cekKesegaran() {
        LocalDate hariIni = LocalDate.now();
        long sisaHari = ChronoUnit.DAYS.between(hariIni, tanggalKedaluwarsa);

        if (sisaHari <= 0) {
            System.out.println("" + namaProduk + " sudah tidak segar (kedaluwarsa).");
        } else if (sisaHari <= 2) {
            System.out.println("" + namaProduk + " hampir tidak segar, segera jual!");
        } else {
            System.out.println("" + namaProduk + " masih segar (" + sisaHari + " hari sebelum kedaluwarsa).");
        }
    }

    // Override method tampilkanInfo dari superclass
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();  // ✅ Memanggil method dari superclass
        System.out.println("Tanggal Panen     : " + tanggalPanen);
        System.out.println("Tanggal Kedaluwarsa: " + tanggalKedaluwarsa);
        System.out.println("Asal Produk       : " + asalProduk);
        System.out.println("=============================");
    }
}

