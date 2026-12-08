package Seccion_1;

import java.util.Scanner;

public class Distancia_Entre_dos_Puntos {

    public static void main(String[]args){

        Scanner cs= new Scanner(System.in);

        double x1, y1, x2, y2;
        
        x1= cs.nextDouble();
        y1= cs.nextDouble();
        x2= cs.nextDouble();
        y2= cs.nextDouble();

        System.out.printf("%.4f\n", distancia(x1, y1, x2, y2));

    }

    public static double distancia(double x1, double y1, double x2, double y2){
        return Math.sqrt(Math.pow((x2- x1), 2)+ Math.pow((y2- y1), 2));
    }

}