import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main {
    public static void main(String[] args) {
        int soglia = 0;
        int ricevuti = 0;
        int consecutiviSopraSoglia = 0;

        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = null;
        try {
            pos = new PipedOutputStream(pis);
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-1);
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.println("Inserire valore di soglia critica tra 100 e 200:");
            try {
                soglia = Integer.parseInt(reader.readLine());
                if (soglia >= 100 && soglia <= 200) {
                    break;
                } else {
                    System.out.println("Valore inserito non valido");
                }
            } catch (NumberFormatException | IOException e) {
                System.out.println("Inserire un numero intero valido");
            }
        }

        GeneraRilevazioni gr = new GeneraRilevazioni(pos);
        gr.start();

        try (ObjectInputStream ois = new ObjectInputStream(pis)) {
            while (ricevuti < 10) {
                Rilevazione ril = (Rilevazione) ois.readObject();
                ricevuti++;
                int val = ril.getValore();

                if (val <= 50) {
                    System.out.println("basso");
                } else if (val < 100) {
                    System.out.println("moderato");
                } else {
                    System.out.println("alto");
                }

                if (val > soglia) {
                    consecutiviSopraSoglia++;
                    if (consecutiviSopraSoglia >= 3) {
                        System.out.println("warning > 3 ");
                    }
                } else {
                    consecutiviSopraSoglia = 0;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        gr.termina();
        try {
            gr.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}