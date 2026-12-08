package Seccion_1;

import java.util.Scanner;

public class Edad_en_Dias {
    
    public static void main(String[]args){
        
        Scanner cs= new Scanner(System.in);
        
        int numeroDias= cs.nextInt();
        
        edad(numeroDias);
        
    }
    
    public static void edad(int numeroDias){
        int anio= numeroDias/ 360;
        int anioSobrante= anio* 365;
        int anioReciduo= numeroDias- anioSobrante;
        
        int mes= anioReciduo/ 30;
        int mesSobrante= mes* 30;
        
        int dia= anioReciduo- mesSobrante;
           
        System.out.println(anio+" ano(s)");
        System.out.println(mes+" mes(es)");
        System.out.println(dia+" dia(s)");
          
    }
    
}
