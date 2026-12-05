import java.io.*;

public class Main {
    public static void main(String[] args) {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos;

        try {
            pos = new PipedOutputStream(pis); // collegamento della pipe
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        SimulaLogin simulaLogin = new SimulaLogin(pos);
        MonitoraLogin monitoraLogin = new MonitoraLogin(pis);

        simulaLogin.start();
        monitoraLogin.start();

        try {
            Thread.sleep(2 * 60 * 1000); // attesa di 2 minuti
        } catch (Exception e) {
            e.printStackTrace();
        }

        simulaLogin.termina();
        try {
            simulaLogin.join();
            monitoraLogin.join();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Monitoraggio login terminato");
    }
}
