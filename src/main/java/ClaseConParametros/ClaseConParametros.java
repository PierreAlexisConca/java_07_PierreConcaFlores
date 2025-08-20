package ClaseConParametros;

public class ClaseConParametros {
    public void mostrarSuma(int a, int b) {
        System.out.println("La suma es: " + (a + b));
    }

    public void mostrarResta(int a, int b) {
        System.out.println("La resta es: " + (a - b));
    }

    public static void main(String[] args) {
        ClaseConParametros op = new ClaseConParametros();
        op.mostrarSuma(7, 3);
        op.mostrarResta(10, 6);
    }
}
