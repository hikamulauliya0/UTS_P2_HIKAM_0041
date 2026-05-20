public class mobil extends Produk {
    private String merk;
    private double harga;
    private int stok;
    private String namaMobil;
}

public mobil(String nama, double harga, int stok, String merk, String warna) {
    super(nama, harga, stok);
    this.merk = merk;
    this.harga = harga;
}

public int jenis() {
    return jenis;
}

public int nama() {
    return namaMobil;
}

public int stok() {
    return stokHarga;
}

public int namaPelanggan() {
    return namaPelanggan;
}
public int getStok(int jmlhBeli) {
    stok = stok - jmlhBeli;
    return stok;
}

public void tampilInfo() {
    super.tampilInfo();
    System.out.println("Merk: " + merk);
    System.out.println("Harga: " + harga);
    System.out.println("Nama Mobil: " + namaMobil);
    System.out.println("Nama Pelanggan: " + namaPelanggan);
    System.out.println("Stok: " + stok);
}

public void beliMobil(int jmlhBeli) {
    if (jmlhBeli <= getStok(jmlhBeli)) {
        setStok();
        double totalHarga = hitungHargaAkhir(jmlhBeli);
        System.out.println("Total Harga: " + totalHarga);
        System.out.println("Nama Pelanggan: " + namaPelanggan());

    } else {
        System.out.println("Stok tidak cukup untuk pembelian.");
    }
}

public double hitungHargaAkhir(int jmlhBeli) {
    double totalHarga = hitungTotalHarga(jmlhBeli);
    double diskon = 0.1; 
    return totalHarga - (totalHarga * diskon);
    int sisaUnit = (5);
}

