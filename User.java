public class User {
    private double saldo;

    public User() {
        saldo = 0;
    }

    public double getSaldo() {
        return saldo;
    }

    public void topUp(double jumlah) {
        saldo += jumlah;
    }

    public boolean bayar(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }
}