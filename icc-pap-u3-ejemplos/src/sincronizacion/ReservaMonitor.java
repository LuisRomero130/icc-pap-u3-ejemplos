package sincronizacion;

public class ReservaMonitor extends Reserva{
    private final Object monitor;

    public ReservaMonitor(int disponibles){
        super(disponibles);
        monitor= new Object();
    }
    @Override
    public boolean reservar(){
        String nombre= Thread.currentThread().getName();
        System.out.println(nombre + " -> solicitar una reserva");

        //El hilo 1 va a intentar adquirir el monitor (obj)
        synchronized(monitor){
            //inicio de la seccion critica
            if(disponibles > 0 ){
            System.out.println(nombre + "-> encuentra "+ disponibles + "plaza");
            //Tiempo de simulacion de espera reservada
            simularProceso();
            disponibles--;
            System.out.println(nombre + "-> realizo la reserva");
            return true;

            }

            
            System.out.println(nombre + "-> no encontro plazas");
            return  false;
        }
    }
    @Override
    public int getDisponibles(){
        synchronized(monitor){
            return disponibles;
        }
    }
}

        
    
    

