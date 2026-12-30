package contable;

public class Descuentos {
    public static double calcular(double precio, double porcentaje) {
        double descuento = precio * porcentaje / 100.0;
        return precio - descuento;
    }
}
