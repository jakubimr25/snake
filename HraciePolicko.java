import fri.shapesge.Obdlznik;

public class HraciePolicko {
    private int velkost;
    private Jablko jablko;

    public HraciePolicko() {
        this.velkost = 15;

        for (int i = 0; i <= this.velkost; i++) {
            Obdlznik zvislaCiara = new Obdlznik(i * 20, 0);
            zvislaCiara.zmenStrany(1, this.velkost * 20);
            zvislaCiara.zmenFarbu("#DDDDDD");
            zvislaCiara.zobraz();

            Obdlznik vodorovnaCiara = new Obdlznik(0, i * 20);
            vodorovnaCiara.zmenStrany(this.velkost * 20, 1);
            vodorovnaCiara.zmenFarbu("#DDDDDD");
            vodorovnaCiara.zobraz();
        }

        this.jablko = new Jablko();
    }

    public boolean jeJablkoNa(int x, int y) {
        return this.jablko.dajX() == x && this.jablko.dajY() == y;
    }

    public void premiestniJablko() {
        this.jablko.premiestni();
    }
}
