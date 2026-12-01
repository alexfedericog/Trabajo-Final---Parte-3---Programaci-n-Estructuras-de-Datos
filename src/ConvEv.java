import java.util.ArrayDeque;
import java.util.Deque;

public class ConvEv {

    private String Postfija;
    private double Resultado;

    public ConvEv(String infija) {
        Postfija = Convertir(infija);
        Resultado = Evaluar(Postfija);
    }

    public double getResultado() {
        return Resultado;
    }

    public String getPostfija() {
        return Postfija;
    }

    public static int Prioridad(char operador) {
        if (operador == '*' || operador == '/') {
            return 2;
        } else if (operador == '+' || operador == '-') {
            return 1;
        }
        return 0;
    }


    public static String Convertir(String Infija) {
        String Postfija = "";
        Deque<Character> Pila = new ArrayDeque<>();
        int i = 0;

        while (i < Infija.length()) {
            char caracter = Infija.charAt(i);
            if (Character.isDigit(caracter)) {
                Postfija += caracter;
            } else if (caracter == '(') {
                Pila.push(caracter);
            } else if (caracter == '+' || caracter == '-' ||
                    caracter == '*' || caracter == '/') {
                while (!Pila.isEmpty() && Pila.peek() != '(' &&
                        Prioridad(Pila.peek()) >= Prioridad(caracter)) {
                    char operador = Pila.pop();
                    Postfija += operador;
                }
                Pila.push(caracter);
            } else if (caracter == ')') {
                while (!Pila.isEmpty() && Pila.peek() != '(') {
                    Postfija += Pila.pop();
                }
                if (Pila.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Hay un parentesis de cierre sin apertura."
                    );
                }
                Pila.pop();
            }
            i++;
        }

        while (!Pila.isEmpty()) {
            if (Pila.peek() == '(') {
                throw new IllegalArgumentException(
                        "Hay parentesis sin cerrar."
                );
            }
            Postfija += Pila.pop();
        }
        return Postfija;
    }

    public static double Evaluar(String Postfija) {

        Deque<Double> Pila = new ArrayDeque<>();
        int i = 0;

        while (i < Postfija.length()) {
            char caracter = Postfija.charAt(i);
            if (Character.isDigit(caracter)) {
                Pila.push((double) Character.getNumericValue(caracter));
            } else if (caracter == '+' || caracter == '-' ||
                    caracter == '*' || caracter == '/') {
                double num2 = Pila.pop();
                double num1 = Pila.pop();
                double resultado = 0;

                if (caracter == '+') {
                    resultado = num1 + num2;
                } else if (caracter == '-') {
                    resultado = num1 - num2;
                } else if (caracter == '*') {
                    resultado = num1 * num2;
                } else if (caracter == '/') {
                    if (num2 == 0) {
                        throw new ArithmeticException("No se puede dividir entre cero.");
                    }
                    resultado = num1 / num2;
                }
                Pila.push(resultado);
            }
            i++;
        }
        return Pila.pop();
    }
}