import fri.shapesge.Stvorec;
import java.util.Random;

public class Jablko {
    private int x;
    private int y;
    private Stvorec stvorec;

    public Jablko() {
        this.stvorec = new Stvorec();
        this.stvorec.zmenStranu(18);
        this.stvorec.zmenFarbu("red");
        this.stvorec.zobraz();
        this.premiestni();
    }

    public void premiestni() {
        Random nahoda = new Random();

        do {
            this.x = nahoda.nextInt(15);
            this.y = nahoda.nextInt(15);
        } while (this.x >= 9 && this.x <= 10 && this.y >= 3 && this.y <= 4);

        this.stvorec.zmenPolohu(this.x * 20 + 1, this.y * 20 + 1);
    }

    public int dajX() {
        return this.x;
    }

    public int dajY() {
        return this.y;
    }
}
