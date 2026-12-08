package Seccion_1;

import java.util.Scanner;

public class Conversion_de_Tiempo {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int duracionS= cs.nextInt();
        
        conversion(duracionS);
    }
    
    public static void conversion(int duracionS){
        int horas= duracionS/ 3600;
        int residuos= horas* 3600;
        int segundoS= duracionS- residuos;
        
        int minutos= segundoS/ 60;
        int residuoS= minutos* 60;
        
        int segundos= segundoS- residuoS;
        
        System.out.println(horas+":"+minutos+":"+segundos);
    }
    
}
