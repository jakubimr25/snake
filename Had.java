import fri.shapesge.Stvorec;

public class Had {
    private int[][] pozicia;
    private Stvorec[] clanky;
    private int dlzka;

    public Had() {
        this.pozicia = new int[100][2];
        this.clanky = new Stvorec[100];
        this.dlzka = 1;

        this.pozicia[0][0] = 3;
        this.pozicia[0][1] = 7;
        this.clanky[0] = this.novyClanok();
        this.nakresli();
    }

    public void pohyb(int x, int y) {
        for (int i = this.dlzka - 1; i > 0; i--) {
            this.pozicia[i][0] = this.pozicia[i - 1][0];
            this.pozicia[i][1] = this.pozicia[i - 1][1];
        }

        this.pozicia[0][0] = this.pozicia[0][0] + x;
        this.pozicia[0][1] = this.pozicia[0][1] + y;

        this.nakresli();
    }

    public boolean kontrolaKolizie() {
        int x = this.pozicia[0][0];
        int y = this.pozicia[0][1];

        if (x < 0 || y < 0 || x >= 15 || y >= 15) {
            return true;
        }

        for (int i = 1; i < this.dlzka; i++) {
            if (this.pozicia[i][0] == x && this.pozicia[i][1] == y) {
                return true;
            }
        }
        return false;
    }

    public void zvacsi() {
        if (this.dlzka < 100) {
            this.pozicia[this.dlzka][0] = this.pozicia[this.dlzka - 1][0];
            this.pozicia[this.dlzka][1] = this.pozicia[this.dlzka - 1][1];
            this.clanky[this.dlzka] = this.novyClanok();
            this.dlzka = this.dlzka + 1;
            this.nakresli();
        }
    }

    public int dajX() {
        return this.pozicia[0][0];
    }

    public int dajY() {
        return this.pozicia[0][1];
    }

    private Stvorec novyClanok() {
        Stvorec clanok = new Stvorec();
        clanok.zmenStranu(18);
        clanok.zmenFarbu("green");
        clanok.zobraz();
        return clanok;
    }

    private void nakresli() {
        for (int i = 0; i < this.dlzka; i++) {
            this.clanky[i].zmenPolohu(this.pozicia[i][0] * 20 + 1, this.pozicia[i][1] * 20 + 1);
        }
    }
}
