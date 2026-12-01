import java.util.*;

public class SimOpBanc {
    public static void main(String[] args) {
        int saldo = 1000;
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int id_inicial= 1;
        Queue<Operacion> cola = new ArrayDeque<>();
        Deque<Operacion> pila = new ArrayDeque<>();
        ArrayList<Operacion> historial = new ArrayList<>();

        System.out.println("====================================");
        System.out.println("Simulador de Operaciones Bancarias");
        System.out.println("====================================");
        System.out.println("Por: Equipo 9");
        System.out.println();

        while ( opcion != 8){
            System.out.println("Que operacion quieres hacer \n" +
                    "1)Deposito\n" +
                    "2)Retiro\n" +
                    "3)Procesar operaciones\n" +
                    "4)Historial\n" +
                    "5)Cancelar ultima operacion\n" +
                    "6)Saldo\n" +
                    "7)Operaciones Pendientes \n" +
                    "8)salir");

            opcion =  sc.nextInt();
            switch (opcion) {
                case 1: {
                    System.out.println("Cuanto desea depositar");
                    Double deposito = sc.nextDouble();
                    if (deposito <= 0) {
                        System.out.println("Cantidad no valida");
                        break;
                    }
                    Operacion op = new Operacion(id_inicial++, "Deposito", deposito);

                    cola.offer(op);
                    historial.add(op);
                    break;
                }
                case 2: {
                    System.out.println("cuanto desea retirar");
                    double retiro = sc.nextDouble();
                    if (retiro <= 0) {
                        System.out.println("Cantidad no valida");
                        break;
                    }
                    Operacion op = new Operacion(id_inicial++, "retiro", retiro);

                    cola.offer(op);
                    historial.add(op);
                    break;
                }
                case 3: {
                    Operacion op = cola.poll();
                    if (op.tipo_operacion.equals("Deposito")) {
                        saldo += op.cantidad;
                        op.estado = "procesada";
                        pila.push(op);
                    }
                    else {
                        if (saldo >= op.cantidad){
                            saldo -= op.cantidad;
                            op.estado = "procesada";
                            pila.push(op);
                        }
                        else {
                            op.estado = "rechazado";
                        }
                    }
                    break;
                }
                case 4:{
                    System.out.println("---Hisotiral----");
                    for (Operacion op : historial) {
                        System.out.println(
                                "-----------------------------" +
                                        "\nID: " + op.id +
                                        "\nTipo: " + op.tipo_operacion +
                                        "\nMonto: $" + op.cantidad +
                                        "\nEstado: " + op.estado
                        );
                    }
                    break;
                }
                case 5:{
                    Operacion op = pila.pop();

                    if (op.tipo_operacion.equals("Deposito")) {
                        saldo -= op.cantidad;
                    } else {
                        saldo += op.cantidad;
                    }

                    op.estado = "Deshecha";
                    break;
                }
                case  6:{
                    System.out.println("Tu saldo actual es: "+saldo);
                }
                case 7:{
                    for (Operacion op : cola) {
                        System.out.println(
                                "-----------------------------" +
                                        "\nID: " + op.id +
                                        "\nTipo: " + op.tipo_operacion +
                                        "\nMonto: $" + op.cantidad +
                                        "\nEstado: " + op.estado
                        );
                    }
                }
                break;
            }


        }
    }
}
