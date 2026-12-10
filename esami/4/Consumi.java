public class Consumi {
    private float consumo;

    public Consumi(float consumo) {
        this.consumo = consumo;
    }

    public synchronized float getConsumo() {
        return consumo;
    }

    public synchronized void setConsumo(float consumo) {
        this.consumo = consumo;
    }
}
