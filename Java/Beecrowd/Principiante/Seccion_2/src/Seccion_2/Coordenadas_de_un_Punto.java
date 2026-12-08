package Seccion_2;

import java.util.Scanner;

public class Coordenadas_de_un_Punto {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        float x= cs.nextFloat();
        float y= cs.nextFloat();
        
        Coordenadas(x, y); 
        
    }

    public static void Coordenadas(float x, float y) {
        
        if(x== 0 || y== 0){
            if(x< 0 || x> 0 && y== 0)
                System.out.println("Eixo X");
            else if(y< 0 || y> 0 && x== 0)
                System.out.println("Eixo Y");
            else
                System.out.println("Origem");
        }
        else if(x< 0 && y < 0 || x> 0 && y> 0){
            if(x> 0 && y> 0)
                System.out.println("Q1");
            else 
                System.out.println("Q3");
        }
        else{
            if(x> 0 && y< 0)
                System.out.println("Q4");
            else 
                System.out.println("Q2");
        }   
        
    }
    
}
