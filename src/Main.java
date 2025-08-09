import operacionesMatematica.OperacionesMatematicas;

public class Main {
    public static void main(String[] args) {
        int resultSuma = OperacionesMatematicas.sumar(5,3);
        int resultResta = OperacionesMatematicas.restar(5,3);
        System.out.println("Suma "+resultSuma);
        System.out.println("Resta " +resultResta);
    }
}