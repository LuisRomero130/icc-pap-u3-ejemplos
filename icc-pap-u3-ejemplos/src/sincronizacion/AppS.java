package sincronizacion;

public class AppS {
    public static void main(String[] args) throws Exception {
        //runEjemplo1();
        //runEjemplo2();
        runEjemplo3();
        
    }
    //Acceso con sincronizacion pero no todo el metodo
    //solo protege lo neccesario

    private static void runEjemplo3() throws InterruptedException{
        System.out.println("\nE1 -> Con sincroizacion especifica");
        ReservaMonitor reserva= new ReservaMonitor(1);
        Hiloreserva hiloreserva1=  new Hiloreserva("Juan", reserva);
        Hiloreserva hiloreserva2=  new Hiloreserva("Pepe", reserva);
        hiloreserva1.start();
        hiloreserva2.start();

        hiloreserva1.join();
        hiloreserva2.join();
        System.out.println("Plazas disponibles: "+ reserva.getDisponibles());
        
    }

    private static void runEjemplo2() throws InterruptedException {
        System.out.println("\nE1 -> Con sincroizacion");
        ReservaSincronizada reserva= new ReservaSincronizada(1);
        Hiloreserva hiloreserva1=  new Hiloreserva("Juan", reserva);
        Hiloreserva hiloreserva2=  new Hiloreserva("Pepe", reserva);
        hiloreserva1.start();
        hiloreserva2.start();

        hiloreserva1.join();
        hiloreserva2.join();
        System.out.println("Plazas disponibles: "+ reserva.getDisponibles());
        
    }

    private static void runEjemplo1() throws  InterruptedException{
        System.out.println("\nE1 -> Sin sincroizacion");
        Reserva reserva= new Reserva(1);
        Hiloreserva hiloreserva1=  new Hiloreserva("Juan", reserva);
        Hiloreserva hiloreserva2=  new Hiloreserva("Pepe", reserva);
        hiloreserva1.start();
        hiloreserva2.start();

        hiloreserva1.join();
        hiloreserva2.join();
        System.out.println("Plazas disponibles: "+ reserva.getDisponibles());


        
    }
    
}
