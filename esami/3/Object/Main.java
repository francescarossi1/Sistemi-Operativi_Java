// produttore 
import java.io.*; 

public class Main{
    public static void main(String [] args)
    {
        PipedInputStream pis=new PipedInputStream(); 
        PipedOutputStream pos=null;

        try{
            // tutto ciò che viene scritto su pos potrà essere letto da pis
            pos=new PipedOutputStream(pis);
            
        }catch(Exception e )
        {
            e.printStackTrace();
        }

        SimulaBattito simulaBattito=new SimulaBattito(pos); 
        Thread t1=new Thread(simulaBattito);
        t1.start();

        MonitoraPaziente monitoraPaziente=new MonitoraPaziente(pis); 
        Thread t2=new Thread(monitoraPaziente);
        t2.start();

        try{
            Thread.sleep(10000); // 10 secondi

        }catch(Exception e )
        {
            e.printStackTrace();
        }

        try{
            t1.join(); 
            t2.join();
        }catch(Exception e )
        {
            e.printStackTrace();
        }

        System.out.println("Fine");
    }
}