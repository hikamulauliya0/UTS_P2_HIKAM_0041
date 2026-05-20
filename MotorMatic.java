public class MotorMatic extends Produk {


    private String merk;
    private double harga;


public MotorMatic(String nama, double harga, int stok, String merk, String warna) {
    super(nama, harga, stok);
    this.merk = merk;
    this.harga = harga;
}
public int petugas() {
    return petugas;

public int pelanggan() {
    return pelanggan;
}

public int jenis() {
    return jenis;
}

public int nama() {
    return namaMotor;
}

public int stok() {
    return stokHarga;
}

public void tampilInfo() {
    super.tampilInfo();
    System.out.println("Merk: " + merk);
    System.out.println("Warna: " + warna);
    System.out.println("Nama Motor: " + namaMotor);
    System.out.println("Nama Pelanggan: " + namaPelanggan);
    System.out.println("Stok: " + stok);
}
public void beliMotor(int jmlhBeli) {
    if (jmlhBeli <= getStok(jmlhBeli)) {
        setStok();
        double totalHarga = hitungHargaAkhir(jmlhBeli);
        System.out.println("Total Harga: " + totalHarga);
        System.out.println("Nama Pelanggan: " + namaPelanggan());

    } else {
        System.out.println("Stok tidak cukup untuk pembelian.");
    }


public double hitungHargaAkhir(int jmlhBeli) {
    double totalHarga = hitungTotalHarga(jmlhBeli);
    double diskon = 0.05;
    return totalHarga - (totalHarga * diskon);
    int sisaUnit = (4);

}

         }
     }
}   

// 