import java.util.Scanner;
import java.lang.Math;
public class ValoresInteiros
{
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);

        double n1, n2, soma, dif, med, dist, high, low;

        System.out.println("\fInsira o primeiro número");
        n1 = teclado.nextDouble();
        System.out.println("Insira o segundo número");
        n2 = teclado.nextDouble();

        soma = n1+n2;
        dif = n1-n2;
        med = (n1+n2)/2.0;
        dist = Math.abs(n1-n2);
        high = Math.max(n1, n2);
        low = Math.min(n1, n2);

        System.out.println("Soma "+soma);
        System.out.println("Diferença "+dif);
        System.out.println("Média "+med);
        System.out.println("Distancia "+dist);
        System.out.println("Maior "+high);
        System.out.println("Menor "+low);
    }
}