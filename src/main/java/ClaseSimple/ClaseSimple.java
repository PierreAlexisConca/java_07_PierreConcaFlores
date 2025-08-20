package ClaseSimple;

public class ClaseSimple {
    int numero1;
    int numero2;

    public int sumar() {
        return numero1 + numero2;
    }
    public int restar() {
        return numero1 - numero2;
    }
    public static void main(String[] args) {
        ClaseSimple op = new ClaseSimple();
        op.numero1 = 10;
        op.numero2 = 5;
        System.out.println("Suma: " + op.sumar());
        System.out.println("Resta: " + op.restar());
    }
}
