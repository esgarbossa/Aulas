import java.util.Scanner;
import java.lang.Math;

public class ConsumoMedio{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);

        int cons, distMax, abast, dist, tanq;

        System.out.print("\fQual a capacidade do tanque?");
        tanq = in.nextInt();
        System.out.print("Qual o consumo médio do carro?");
        cons = in.nextInt();
        System.out.print("Qual a distancia a ser percorrida?");
        dist = in.nextInt();

        distMax = tanq*cons;
        abast = dist/distMax;
        System.out.print("Você terá que parar para abastecer no mínimo "+abast+" vez(es) até o destino");
    }
}