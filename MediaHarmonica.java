import java.util.Scanner;
import java.lang.Math;

public class MediaHarmonica{
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);

        double n1, n2, n3, media;

        System.out.println("\fDigite o primeiro número");
        n1 = teclado.nextDouble();

        System.out.println("Digite o segundo número");
        n2 = teclado.nextDouble();

        System.out.println("Digite o terceiro número");
        n3 = teclado.nextDouble();

        media = 3/((1/n1)+(1/n2)+(1/n3));

        System.out.println("Sua média harmonica é " + media);
    }
}