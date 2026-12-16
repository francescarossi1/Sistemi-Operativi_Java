import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main {
    public static void main(String[] args) {
        try {
            PipedOutputStream pos = new PipedOutputStream();
            PipedInputStream pis = new PipedInputStream(pos);

            BufferedReader br = new BufferedReader(new InputStreamReader(pis));

            RilevatoreAria ra = new RilevatoreAria(pos);
            ra.start();

            for (int i = 0; i < 8; i++) {
                String linea = br.readLine();
                if (linea != null) {
                    // Separazione dei due valori inviati
                    String[] parti = linea.split(" ");
                    int val = Integer.parseInt(parti[0]);
                    long timestampAttuale = Long.parseLong(parti[1]);

                    System.out.println(val+" "+timestampAttuale);
                    if (val < 20) {
                        System.out.println("basso");
                    } else if (val > 20 && val < 75) {
                        System.out.println("medio");
                    } else {
                        System.out.println("alto");
                    }
                }
            }


            ra.termina();
            ra.join();

            
            br.close();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
