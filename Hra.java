import fri.shapesge.BlokTextu;
import fri.shapesge.Manazer;

public class Hra {
    private int body;
    private boolean koniec;
    private HraciePolicko hraciePolicko;
    private DangerZone dangerZone;
    private Had had;
    private Hrac hrac;
    private Manazer manazer;
    private BlokTextu text;

    public Hra() {
        this.body = 0;
        this.koniec = false;
        this.hraciePolicko = new HraciePolicko();
        this.dangerZone = new DangerZone(9, 3, 2);
        this.had = new Had();
        this.hrac = new Hrac(this.had);
        this.manazer = new Manazer();
        this.text = new BlokTextu("Body: 0", 5, 292);
        this.text.zobraz();
    }

    public void start() {
        this.manazer.spravujObjekt(this);
    }

    public void tik() {
        if (this.koniec) {
            return;
        }

        this.hrac.pohniHadom();
        int x = this.had.dajX();
        int y = this.had.dajY();

        if (this.had.kontrolaKolizie() || this.dangerZone.jeTu(x, y)) {
            this.koniecHry();
        } else if (this.hraciePolicko.jeJablkoNa(x, y)) {
            this.body = this.body + 1;
            this.text.zmenText("Body: " + this.body);
            this.had.zvacsi();
            this.hraciePolicko.premiestniJablko();
        }
    }

    public void posunHore() {
        this.hrac.inputHore();
    }

    public void posunDole() {
        this.hrac.inputDole();
    }

    public void posunVlavo() {
        this.hrac.inputVlavo();
    }

    public void posunVpravo() {
        this.hrac.inputVpravo();
    }

    public void koniecHry() {
        this.koniec = true;
        this.text.zmenText("KONIEC! Body: " + this.body);
    }
}
