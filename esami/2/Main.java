// consumatore

import java.io.PipedOutputStream;
import java.io.PipedInputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        PipedOutputStream pos = new PipedOutputStream();

        try {
            PipedInputStream pis = new PipedInputStream(pos);
            // Incapsulamento per ottenere la pipe bufferizzata in lettura
            BufferedReader br = new BufferedReader(new InputStreamReader(pis));

            RilevatoreAria ra = new RilevatoreAria(pos);
            ra.start();

            long oldTime = 0;
            for (int i = 0; i < 8; i++) {
                int val = Integer.parseInt(br.readLine());
                long newTime = Long.parseLong(br.readLine());

                if (val < 20) {
                    System.out.println("Basso (" + val + ")");
                } else if (val <= 75) {
                    System.out.println("Medio (" + val + ")");
                } else {
                    System.out.println("Alto (" + val + ")");
                }

                // controllo ritardo
                long elapsedTime = newTime - oldTime;
                if (elapsedTime > 15 && oldTime != 0) {
                    System.out.println("Attenzione (" + elapsedTime + ")");
                }
                oldTime = newTime; // aggiorna il timestamp precedente

            }

            ra.fermaRilevatoreAria();
            try {
                ra.join();
                System.out.println("il thread rilevatore aria è terminato dopo aver prodotto 8 rilevazioni");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("il thread main ha completato la sua esecuzione");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
