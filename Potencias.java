import java.util.Scanner;
import java.lang.Math;

public class Potencias
{
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);

        double n, pow2, pow3, pow4;

        System.out.println("\fInsira um numero");
        n = teclado.nextDouble();

        pow2 = Math.pow(n, 2);
        pow3 = Math.pow(n, 3);
        pow4 = Math.pow(n, 4);

        System.out.println("Seu numero ao quadrado é " +pow2);
        System.out.println("Seu numero ao cubo é " +pow3);
        System.out.println("Seu numero na quarta é " +pow4);
    }
}