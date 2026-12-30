package contable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SistemaContableTest {
    private static final double TOLERANCIA = 0.000001;

    @ParameterizedTest
    @CsvSource({"500, 50, 517.50", "80, 0, 92", "70, 70, 0"})
    void facturacion(double subtotal, double descuento, double esperado) {
        assertEquals(esperado, Facturacion.calcular(subtotal, descuento), TOLERANCIA);
    }

    @ParameterizedTest
    @CsvSource({"100, 10, 90", "240, 12.5, 210", "55, 100, 0"})
    void descuentos(double precio, double porcentaje, double esperado) {
        assertEquals(esperado, Descuentos.calcular(precio, porcentaje), TOLERANCIA);
    }

    @ParameterizedTest
    @CsvSource({"600, 60, 540", "750.50, 40.25, 710.25", "480, 0, 480"})
    void nomina(double sueldo, double aporte, double esperado) {
        assertEquals(esperado, Nomina.calcular(sueldo, aporte), TOLERANCIA);
    }

    @ParameterizedTest
    @CsvSource({"100, 20, 80", "15, 15, 0", "7, 0, 7"})
    void inventario(double stock, double vendidos, double esperado) {
        assertEquals(esperado, Inventario.calcular(stock, vendidos));
    }

    @ParameterizedTest
    @CsvSource({"1000, 400, 600", "200, 250, -50", "75, 75, 0"})
    void utilidades(double ingresos, double gastos, double esperado) {
        assertEquals(esperado, Utilidades.calcular(ingresos, gastos), TOLERANCIA);
    }
}
