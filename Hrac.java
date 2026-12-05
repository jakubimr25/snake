public class Hrac {
    private Had had;
    private int smerX;
    private int smerY;

    public Hrac(Had had) {
        this.had = had;
        this.smerX = 0;
        this.smerY = 0;
    }

    public void inputHore() {
        if (this.smerY != 1) {
            this.smerX = 0;
            this.smerY = -1;
        }
    }

    public void inputDole() {
        if (this.smerY != -1) {
            this.smerX = 0;
            this.smerY = 1;
        }
    }

    public void inputVlavo() {
        if (this.smerX != 1) {
            this.smerX = -1;
            this.smerY = 0;
        }
    }

    public void inputVpravo() {
        if (this.smerX != -1) {
            this.smerX = 1;
            this.smerY = 0;
        }
    }

    public void pohniHadom() {
        this.had.pohyb(this.smerX, this.smerY);
    }
}
