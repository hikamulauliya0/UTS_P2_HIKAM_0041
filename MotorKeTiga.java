public Claas MotorKetiga extends Produk {
    private String merk;
    private double harga;
    private String namaMotor;
    
    public MotorKetiga(String nama, double harga, int stok, String merk, String jenis) {
        super(nama, harga, stok);
        this.merk = merk;
        this.harga = harga;
        this.namaMotor = namaMotor;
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
        return namaMotor;
    }

    public int stok() {
        return stok;
    }

    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Merk: " + merk);
        System.out.println("Jenis: " + jenis);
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
    }

    public double hitungHargaAkhir(int jmlhBeli) {
        double totalHarga = hitungTotalHarga(jmlhBeli);
        double diskon = 0.10;
        return totalHarga - (totalHarga * diskon);
        int alasan 
    }

