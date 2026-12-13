import java.io.*;

public class Main {
    public static void main(String[] args) {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = null;

        try {
            pos = new PipedOutputStream(pis);
        } catch (IOException e) {
            e.printStackTrace();
        }

        InputUtente iu = new InputUtente(pos);
        Thread t1 = new Thread(iu);
        t1.start();

        VerificaInput verificaInput = new VerificaInput();

        ScansionaInput si = new ScansionaInput(pis);
        Thread t2 = new Thread(si);
        t2.start();

        while (true) {

            try {
                Thread.sleep(200);

                if (verificaInput.getStringheSospette() > 3) {
                    System.out.println("rilevate più di 3 stringhe sospette");
                    iu.termin();
                    si.termina();
                    t1.join();
                    t2.join();

                    break;
                }

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }
}
