import java.io.Serializable;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;
    private float num;
    private int numeroProdotti;

    public Message(float num, int numeroProdotti) {
        this.num = num;
        this.numeroProdotti = numeroProdotti;
    }

    public float getNum() {
        return num;
    }

    public int getNumeroProdotti() {
        return numeroProdotti;
    }
}