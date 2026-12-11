public class HiloEstados extends Thread {
    public HiloEstados(String name){
        super(name);
    }
    @Override
    public void run() {
        System.out.println("Ejecutandose en: "+ Thread.currentThread().getClass());
        try {
            Thread.sleep(3000);
    
        } catch (Exception e) {
            // TODO: handle exception
        }

    }
}
