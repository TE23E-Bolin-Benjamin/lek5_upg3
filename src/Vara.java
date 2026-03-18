public class Vara {
    private String namn;
    private double pris;
    private int antal;

    public Vara(String namn, double pris, int antal) {
        this.namn = namn;
        this.pris = pris;
        this.antal = antal;
    }

    public String getNamn() { return namn; }
    public double getPris() { return pris; }
    public int getAntal() { return antal; }

    // Säljer en vara och minskar antal med 1. Returnerar false om slut [cite: 181, 188]
    public boolean sälj() {
        if (antal > 0) {
            antal--;
            return true;
        }
        return false;
    }

    // Köper in nytt antal till lagret [cite: 181, 190]
    public void köp_in(int antal) {
        this.antal += antal;
    }

    @Override
    public String toString() {
        return namn + " - Pris: " + pris + " kr (Lager: " + antal + " st)";
    }
}