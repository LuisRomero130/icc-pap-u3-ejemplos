package Semaforo;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import Semaforo.services.PasarelaDePago;
import Semaforo.services.PasarelaDePagoLimitada;



public class AppSemaforo {
    /**
     * Garantizar el acceso unico para que un hilo pueda usar una seccion critica en un momento determinado.
     * - Limitando la cantidad de hilos que puedan acceder a la SC
     * - Coordinar varios hilos para que comiencen de manera simultanea
     * - Actualizar componentes mediante operaciones atomicas
     * - Combinar varios mecanismos de sincronizacion
     *
     * @param args argumentos de linea de comandos
     * @throws Exception si ocurre un error durante la ejecucion
     */
    public static void main(String[] args) throws InterruptedException {
        Pedido[] pedidos = new Pedido[] {
            new Pedido(1, "Ana", 120.00),
            new Pedido(2, "Carlos", 85.50),
            new Pedido(3, "Pepe", 0),
            new Pedido(4, "Juan", 0)
        };

       // runEjemplo1(pedidos);
       //runEjemplo2(pedidos);
        runEjemplo3(pedidos);
    }
    /**
     * 
     * Incorporar un proceso de cierre por lotes
     * y antes de enviar un lote de pedidos a procesamiento bancario todos deben aver completado una preetapa de validacion
     * @param pedidos
     */
    private static void runEjemplo3(Pedido[] pedidos) throws InterruptedException {
    System.out.println("\n\n Ejemplo 3 - Con ciclos de barrera");
    PasarelaDePago pasarela = new PasarelaDePago();
    CyclicBarrier barrier = new CyclicBarrier(pedidos.length);
    Thread[] hilos = new Thread[pedidos.length];

    for (int i = 0; i < hilos.length; i++) {
        Pedido p = pedidos[i];
        hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
            try {
                // Fase 1
                p.validar();
                System.out.println(p + " -> esperando lote");
                barrier.await(1, TimeUnit.SECONDS);

                // Fase 2
                pasarela.procesar(p);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (BrokenBarrierException | TimeoutException e) {
                System.out.println(p + " -> Lote cancelado");
            }
        });
    }

    initiAll(hilos);
    joinAll(hilos);
}
       

    private static void runEjemplo1(Pedido[] pedidos) throws InterruptedException {
        System.out.println("Ejemplo 1 - Sin restricciones");
        PasarelaDePago pago = new PasarelaDePago();
        Thread[] hilos = new Thread[pedidos.length];

        for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
                try {
                    pago.procesar(p);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        initiAll(hilos);
        joinAll(hilos);
    }

    private static void initiAll(Thread[] hilos) {
        for (Thread thread : hilos) {
            thread.start();
        }
    }

    private static void joinAll(Thread[] hilos) throws InterruptedException {
        for (Thread thread : hilos) {
            thread.join();
        }
    }
    public static void runEjemplo2(Pedido[] pedidos) throws InterruptedException {
    System.out.println("Ejemplo 2 - Con restricciones");

    PasarelaDePagoLimitada pasarela = new PasarelaDePagoLimitada(2);
    Thread[] hilos = new Thread[pedidos.length];

    for (int i = 0; i < hilos.length; i++) {
        Pedido p = pedidos[i];
        hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
            try {
                pasarela.procesar(p);
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    initiAll(hilos);
    joinAll(hilos);
}
}