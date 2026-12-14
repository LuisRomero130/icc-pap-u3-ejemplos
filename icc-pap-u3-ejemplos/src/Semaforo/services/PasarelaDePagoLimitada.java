package Semaforo.services;

import java.util.concurrent.Semaphore;

import Semaforo.Pedido;

public class PasarelaDePagoLimitada extends PasarelaDePago{
    private final Semaphore semaforo;
    public PasarelaDePagoLimitada(int cantidad){
        semaforo= new Semaphore(cantidad);
    }
    @Override
    public boolean procesar(Pedido pedido) throws InterruptedException{
        System.out.println(pedido + "-> Solisita permiso");
        semaforo.acquire();
        try {
            System.out.println(pedido+ "-> Permiso adquirido");
            return super.procesar(pedido);
        } finally {
            semaforo.release();
            System.out.println(pedido + "-> Permiso devuelto");
            
        }


    }
    public int getPermisosDisponibles(){
        return semaforo.availablePermits();
    }

    
}
