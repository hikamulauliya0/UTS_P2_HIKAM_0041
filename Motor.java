public class motor extends Produk {
    private String merk;
    private String jenis;
}

public motor(String nama, double harga, int stok, String merk, String jenis) {
    super(nama, harga, stok);
    this.merk = merk;
    this.jenis = jenis;
}

public int jenis() {
    return jenis;
}

public int nama() {
    return namaMotor;
}
public int namaPelanggan() {
    return namaPelanggan;
}

public int getStok(int jmlhBeli) {
    stok = stok - jmlhBeli;
    return stok;
}


public int setStok() {
    return super.getStok();
}

public void tampilInfo() {
    super.tampilInfo();
    System.out.println("Merk: " + merk);
    System.out.println("jenis: " + jenis);
    System.out.println("Nama Motor: " + namaMotor);
    System.out.println("Nama Pelanggan: " + namaPelanggan);
}

public void beliMotor(int jmlhBeli) {
    if (jmlhBeli <= getStok(jmlhBeli)) {
        setStok();
        double totalHarga = hitungHargaAkhir(jmlhBeli);
        System.out.println("Total Harga: " + totalHarga);


    } else {
        System.out.println("Motor Berhasil Di Sewa");
}
}


public double hitungHargaAkhir(int jmlhBeli) {
    double totalHarga = hitungTotalHarga(jmlhBeli);
    double keterangan = (Motor Berhasil Disewa); 
    return totalHarga - (totalHarga * diskon);
    int sisaUnit = (4);
}




