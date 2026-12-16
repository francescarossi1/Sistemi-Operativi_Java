
public class Main {
    public static void main(String[] args) {
        Contenitore contenitore = new Contenitore();
        int livello = 0;

        while (true) {
            System.out.println("Inserire i chicci iniziali tra 0 e 100");
            try {
                livello = Integer.parseInt(System.console().readLine());

                if (livello >= 0 && livello <= 100) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Inserire un numero intero compreso tra 0 e 100");
            }
        }
        contenitore.setLivello(livello);

        SimulaContenitore simulaContenitore = new SimulaContenitore(contenitore);
        AnalizzaContenitore analizzaChicchi = new AnalizzaContenitore(contenitore);

        simulaContenitore.start();
        analizzaChicchi.start();

        try {
            Thread.sleep(15000);
            simulaContenitore.termina();
            analizzaChicchi.termina();

            simulaContenitore.join();
            analizzaChicchi.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
