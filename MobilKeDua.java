public class MotorMatic extends Produk {

    private String merk;
    private double harga;
    private String namaMobil;
    
    public MotorMatic(String nama, double harga, int stok, String merk, String warna) {
        super(nama, harga, stok);
        this.merk = merk;
        this.harga = harga;
        this.namaMobil = namaMobil;
    }

    public int petugas() {
        return petugas;
    }

    public int pelanggan() {
        return pelanggan;
    }

    public int jenis() {
        return jenis;
    }

    public int nama() {
        return namaMobil;
    }

    public int stok() {
        return stok;
    }

    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Merk: " + merk);
        System.out.println("Warna: " + warna);
        System.out.println("Nama Motor: " + namaMobil);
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
            System.out.println("Stok masi ada.");

        }
    }

    public double hitungHargaAkhir(int jmlhBeli) {
        double totalHarga = hitungTotalHarga(jmlhBeli);
        double diskon = 0.10;
        return totalHarga - (totalHarga * diskon);
    }

}