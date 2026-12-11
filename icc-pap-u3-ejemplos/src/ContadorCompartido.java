public class ContadorCompartido {
    private int value;
    
    public ContadorCompartido(int value) {
        this.value=value;
    }
    public synchronized void incrementar(){
        value++;
    }
    public synchronized int getValue(){
        return value;
    }
    
}
