import java.util.Scanner;
import java.lang.Math;

public class Cedulas
{
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);

        int valor, c100, c50, c20, c10, c5, c2, m1;

        System.out.println("\fInsira um valor inteiro");
        valor = teclado.nextInt();

        c100 = valor/100;
        valor = valor%100;

        c50 = valor/50;
        valor = valor%50;

        c20 = valor/20;
        valor = valor%20;

        c10 = valor/10;
        valor = valor%10;

        c5 = valor/5;
        valor = valor%5;

        c2 = valor/2;
        valor = valor%2;

        m1 = valor;

        System.out.println(c100 + " nota(s) de 100");
        System.out.println(c50 + " nota(s) de 50");
        System.out.println(c20 + " nota(s) de 20");
        System.out.println(c10 + " nota(s) de 10");
        System.out.println(c5 + " nota(s) de 5");
        System.out.println(c2 + " nota(s) de 2");
        System.out.println(m1 + " moeda(s) de 1");
    }
}