import java.util.Scanner;
import java.lang.Math;

public class PrecoCusto
{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);

        double custoP, pFin;

        System.out.println("Qual o custo do produto?");
        custoP = in.nextDouble();

        if(custoP < 10.0){
            pFin = (custoP*0.7)+custoP;
        }else if(10.0<=custoP && custoP<30){
            pFin = (custoP*0.5)+custoP;
        }else if(30<=custoP && custoP<50){
            pFin = (custoP*0.4)+custoP;
        }else{
            pFin = (custoP*0.3)+custoP;
        }

        System.out.println("O preço final é: R$ "+pFin);
    }
}