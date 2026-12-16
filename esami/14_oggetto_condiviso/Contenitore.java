public class Contenitore {
    int livello;

    public synchronized void setLivello(int livello) {
        this.livello = livello;
    }

    public synchronized int getLivello() {
        return livello;
    }
}