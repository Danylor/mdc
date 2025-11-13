package mdc;


import java.math.BigInteger;


public class MathUtil {
    public static int mdc(int a, int b) {
        //P3 e P7
        a = Math.abs(a);
        b = Math.abs(b);

        // P6
        final int maior = Math.max(a, b);
        b = Math.min(a, b);
        a = maior;

        System.out.printf("Calculando mdc(%d, %d)\n", a, b);
        // P1 e P8
        if (b > 0 && a % b == 0)
            return b;

        //P3
        if(b == 0)
            return a;

        //P₈ e P12 (quando forem passados primos iguais)
        if(a == b)
            return a;

        if(new BigInteger(Integer.toString(a)).isProbablePrime(100))
            return 1;

        return mdc(a - b, b);
    }

    public static int mdc(int ...valores) {
        int a = valores[0];
        for (int i = 1; i < valores.length; i++) {
            final int b = valores[i];
            a = mdc(a, b);
        }

        return a;
    }
}
