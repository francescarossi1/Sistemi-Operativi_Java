public class Contenitore {
    private int livello = 0;

    public synchronized int getLivello() {
        return livello;
    }

    public synchronized void setlivello(int livello) {
        this.livello = livello;
    }
}