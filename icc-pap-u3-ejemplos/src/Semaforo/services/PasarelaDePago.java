package Semaforo.services;

import Semaforo.Pedido;

import Semaforo.Pedido;

public class PasarelaDePago {
    public boolean procesar(Pedido pedido) throws InterruptedException {
        System.out.println(pedido + "-> procesando pago");
        Thread.sleep(2000);
        System.out.println(pedido + "-> Pago aprovado");
        return true;
    }
}

        
    


        
    
    

