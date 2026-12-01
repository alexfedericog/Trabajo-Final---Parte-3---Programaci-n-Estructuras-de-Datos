import java.util.Scanner;

public class EvExpAri {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("Convertidor de expresiones infijas a postfijas");
        System.out.println("==============================================");
        System.out.println("Por: Equipo 9");
        System.out.println();
        System.out.println("Escriba a continuacion la expresion infija  que desee pasar a postfija:");
        String Infija = sc.nextLine();

        try {

            ConvEv conversion = new ConvEv(Infija);

            System.out.println("La nueva expresion en Postfija quedo: ");
            System.out.println(conversion.getPostfija());

            System.out.println("El resultado de la operacion es: ");
            System.out.println(conversion.getResultado());

        }
        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
