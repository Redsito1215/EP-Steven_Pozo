package contable;

public class Facturacion {
    public static double calcular(double subtotal, double descuento) {
        double baseImponible = subtotal - descuento;
        double iva = baseImponible * 0.15;
        return baseImponible + iva;
    }
}
