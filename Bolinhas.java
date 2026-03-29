import java.util.Scanner;

public class Bolinhas{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);

        int bolas, caixas, a;

        System.out.print("\fQuantas bolinhas serão embaladas?");
        bolas = in.nextInt();

        caixas = bolas/100;
        a = bolas%100;

        if (a>0)
            caixas = (bolas/100)+1;

        System.out.print(caixas);
    }
}