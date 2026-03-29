import java.util.Scanner;
import java.lang.Math;

public class CasaDeShow{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);

        int C,NEsp, Pol;
        double PLuc, POcMin,OcMin, Luc, CIng ;

        System.out.print("\fQual o custo total do espetaculo");
        C = in.nextInt();

        System.out.print("Quantas poltronas o local possui?");
        Pol = in.nextInt();

        System.out.print("Qual a porcentagem de lucro desejada?(sem %)");
        PLuc = in.nextDouble()/100;

        System.out.print("Qual a lotação minima percentual desejada (sem %)");
        POcMin = in.nextDouble()/100;

        System.out.print("Quantos espetáculos serão realizados?");
        NEsp = in.nextInt();

        OcMin = Pol*POcMin;
        Luc = C*PLuc;
        CIng = (OcMin*Luc)/NEsp;

        System.out.print("O preço será de R$ "+CIng+" por ingresso");
    }
}