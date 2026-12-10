public class Main {
    public static void main(String[] args) {
        Consumi consumo = new Consumi(0);
        SimulaConsumi simula = new SimulaConsumi(consumo);
        Thread t1 = new Thread(simula);
        t1.start();

        float valore_ricevuto = 0, valore_attuale = 0, valore_aumentato;
        int c = 0;
        boolean flag = false;
        try {
            while (true) {
                valore_ricevuto = consumo.getConsumo();
                valore_aumentato = valore_attuale + (valore_attuale / 100) * 30;
                if (valore_ricevuto > valore_aumentato && flag) {
                    System.out.println("warning. > 30% del precedente");
                } else {
                    flag = true;
                }

                if (valore_ricevuto > 20) {
                    c++;
                } else {
                    c = 0;
                }
                if (c >= 3) {
                    break;
                }
                valore_attuale = valore_ricevuto;
                Thread.sleep(900);
            }
        } catch (Exception e) {
            System.out.println("errore " + e);
        }

        System.out.println("ricevuti 3 valori > 20 e termina");
        simula.termina();
        try {
            t1.join();
        } catch (Exception e) {
            System.out.println("errore " + e);
        }

    }
}
