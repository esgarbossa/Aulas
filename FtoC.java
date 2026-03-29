import java.util.Scanner;
import java.lang.Math;

public class FtoC{
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);

        double f, c;

        System.out.println("\fDigite a temperatura em Farenheit");
        f = teclado.nextDouble();

        c = (5.0/9)*(f-32);
        System.out.println("O equivalente em celcius é "+c+" graus");
    }
}