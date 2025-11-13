package mdc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static mdc.MathUtil.mdc;
import static org.junit.jupiter.api.Assertions.*;





class MathUtilTest {
    @Test
    void mdcP1Pares(){
        final int a = 16, b = 8, esperado = b;
        final int obtido = mdc(a, b);
        assertEquals(esperado, obtido);
    }

    @Test
    void mdcP1Impares(){
        final int a = 9, b = 3, esperado = b;
        final int obtido = mdc(a, b);
        assertEquals(esperado, obtido);
    }

    @Test
    void mdcP1ParImpar(){
        final int a = 6, b = 3, esperado = b;
        final int obtido = mdc(a, b);
        assertEquals(esperado, obtido);
    }

    @Test
    void mdcP1ParesIguais(){
        final int a = 6, b = a, esperado = b;
        final int obtido = mdc(a, b);
        assertEquals(esperado, obtido);
    }

    @Test
    void mdcCasoGeral() {
        final int a = 30, b = 12;
        final int obtido = mdc(a, b);
        final int esperado = 6;
        assertEquals(esperado, obtido);
    }

    @Test
    void mdcP2() {
        final int a = 36, b = 8, divisor = 2;
        final int obtido = mdc(a,b);
        assertTrue(obtido % divisor == 0);
    }

    @Test
    void mdcP3Negativo() {
        final int a = -9, esperado = 9;
        final int obtido = mdc(a, 0);
        assertEquals(esperado, obtido);
    }

    @Test
    void mdcP3Positivo() {
        final int a = 9, esperado = 9;
        final int obtido = mdc(a, 0);
        assertEquals(esperado, obtido);
    }

    @Test
    void mdcP6Pares() {
        final int a = 8, b = 4;
        assertEquals(mdc(a, b), mdc(b, a));
    }

    @Test
    void mdcP6Impares() {
        final int a = 13, b = 5;
        final int esperado = mdc(a, b);
        final int obtido = mdc(b, a);
        assertEquals(esperado, obtido);
    }

    @ParameterizedTest
    @CsvSource(
            {
                    "9,3",
                    "6,2",
                    "8,4",
            }
    )
    void mdcP7(final int a, final int b) {
        assertEquals(mdc(a, b), mdc(-a, -b));
        assertEquals(mdc(-a, b), mdc(-a, -b));
        assertEquals(mdc(a, -b), mdc(-a, -b));
    }

    @ParameterizedTest
    @CsvSource({
            "9",
            "6",
            "8",
            "3",
            "2",
    })
    void mdcP8(final int a) {
        assertEquals(a, mdc(a, a));
    }

    @Test
    void mdcP9() {
        // TODO A var "esperado" não está sendo usada
        int a = 12, b = 6, c = 4, esperado = 2;
        assertEquals( mdc(a, mdc(b,c)), mdc(mdc(a,b), c) );
        assertEquals( mdc(a, mdc(b,c)), mdc(a,b,c) );
        assertEquals( mdc(mdc(a,b), c), mdc(a,b,c) );
    }

    @ParameterizedTest
    @CsvSource({
            "7,2,1",
            "7,7,7"
    })
    void mdcP12Primos(int p, int a, int esperado) {
        assertEquals(esperado, mdc(p, a));
    }
}

