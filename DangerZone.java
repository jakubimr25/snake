import fri.shapesge.Stvorec;

public class DangerZone {
    private int x;
    private int y;
    private int velkost;
    private Stvorec stvorec;

    public DangerZone(int x, int y, int velkost) {
        this.x = x;
        this.y = y;
        this.velkost = velkost;

        this.stvorec = new Stvorec();
        this.stvorec.zmenStranu(velkost * 20);
        this.stvorec.zmenFarbu("black");
        this.stvorec.zmenPolohu(x * 20, y * 20);
        this.stvorec.zobraz();
    }

    public boolean jeTu(int x, int y) {
        return x >= this.x && x < this.x + this.velkost
            && y >= this.y && y < this.y + this.velkost;
    }
}
