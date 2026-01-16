public class Transaksi {
    String tipe;
    double jumlah;

    public Transaksi(String tipe, double jumlah) {
        this.tipe = tipe;
        this.jumlah = jumlah;
    }

    public void tampil() {
        System.out.println(tipe + " : Rp " + jumlah);
    }
}
