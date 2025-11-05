import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    @Test
    void deveSomarDoisNumeros() {
        Calculadora calc = new Calculadora();
        int resultado = calc.somar(2, 3);
        assertEquals(5, resultado); // Esperado 5
    }

    @Test
    void deveSubtrairDoisNumeros() {
        Calculadora calc = new Calculadora();
        int resultado = calc.subtrair(10, 4);
        assertEquals(6, resultado);
    }

    @Test
    void deveMultiplicarDoisNumeros() {
        Calculadora calc = new Calculadora();
        int resultado = calc.multiplicar(4, 5);
        assertEquals(20, resultado);
    }


}

