public class Operacion {
    int id;
    String tipo_operacion;
    double cantidad;
    String estado;

    public Operacion(int id, String tipo_operacion, double cantidad) {
        this.id = id;
        this.tipo_operacion = tipo_operacion;
        this.cantidad = cantidad;
        this.estado = "Pendiente";
    }
}
