import java.util.Scanner;
import java.lang.Math;

public class SateliteTerra {
    public static void main(String args[]){
        Scanner teclado = new Scanner(System.in);

        double g, m, r, pi, h, tseg, tmin, divisor, dividendo;

        g = 6.67426*(Math.pow(10, -11));
        m = 5.97*(Math.pow(10, 24));
        r = 6371000;
        pi = Math.PI;

        System.out.println("\fInsira um tempo em minutos");
        tmin = teclado.nextDouble();
        tseg = tmin*60;

        dividendo = g*m*Math.pow(tseg, 2);
        divisor = 4*Math.pow(pi, 2);


        h = Math.pow((dividendo/divisor), 1.0/3) - r;
        System.out.println("h equivale a "+(h/1000)+" km");
    }
}