import java.util.Scanner;
import java.lang.Math;

public class Idade{
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);
        
        int idade;
        int meses;
        int dias;
        
        System.out.println("\fInforme sua idade");
        idade = teclado.nextInt();
        
        meses = idade*12;
        dias = idade*365;
        
        System.out.println("Sua idade é: " + idade + " anos ou aproximadamente " +  meses + " meses ou aproximadamente " +  dias + " dias");
        
    }
}