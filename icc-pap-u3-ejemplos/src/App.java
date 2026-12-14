import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;

public class App {
    static int contador;
    public static void main(String[] args) throws Exception {
        //System.out.println("Inicio: "+ Thread.currentThread().getName());
        //runEjemplo1();
        //runEjemplo2();
        /**
         * Crea dos hilos que modifiquen un recurso compartido
         * El recurso se crea en el main hilo principal
         * 
         */
        //runEjemplo3();
        runEjemplo4();
        /* 
        CyclicBarrier barrera= new CyclicBarrier(2);
        AtomicInteger seguro= new AtomicInteger();
        Runnable tarea= ()->{
            int anterior = contador;
            try {
                barrera.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return ;
            }catch(BrokenBarrierException e){
                throw new IllegalStateException(e);

            }
            contador= anterior +1;
            seguro.incrementAndGet();
        };
        Thread a = new Thread(tarea);
        Thread b= new Thread(tarea);
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Sin operacion atomica: "+ contador);
        System.out.println("Con AtomicInteger: "+ seguro.get());
        */
        
        
    
        


    }

    private static void runEjemplo4() throws InterruptedException{
        System.out.println("Ejemplo 4");
        Thread hilo= new HiloEstados("Hilo ejemplo");
        System.out.println("Estado: "+ hilo.getState());
        hilo.start();
        System.out.println(hilo.getState());
        Thread.sleep(500);
        System.out.println(hilo.getState());
        hilo.join();
         System.out.println(hilo.getState());
        
    }

    private static void runEjemplo3() {

        System.out.println("Ejemplo 3");
        int cantidad=0;
        ContadorCompartido c= new ContadorCompartido(cantidad);
        Thread hiloA = new HiloIncrementador("Incrementador A", c);
        HiloIncrementador hiloB = new HiloIncrementador("Incrementador B", c);

        hiloA.start();
        hiloB.start();
    }

    private static void runEjemplo2() {
        System.out.println("Ejemplo 2");
        //Instanciar Hilo
        HiloProceso procesoA= new HiloProceso("Proceso A");
        HiloProceso procesoB= new HiloProceso("Proceso B");
        procesoA.start();
        procesoB.run();
        System.out.println("Continua el hilo principal");
        
        
    }

    private static void runEjemplo1() {
        System.out.println("Ejemplo 1");
        //Instanciar Hilo
        HiloProceso proceso= new HiloProceso("Proceso A");
        proceso.start();
        System.out.println("Continua el hilo principal");
        
        

        
    }
}
