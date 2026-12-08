package Seccion_2;

import java.util.Scanner;

public class Tiempo_de_Juego {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int Tc= cs.nextInt();
        int Tf= cs.nextInt();
        
        Tiempo(Tc, Tf);
        
    }
    
    public static void Tiempo(int Tc, int Tf){
        
        int contH= 0;
        
        if(Tc== Tf)
            System.out.println("O JOGO DUROU 24 HORA(S)");
        else{
            if(Tc> Tf){
                for(int i= Tc; i< 24; i++)
                    contH++;
                System.out.printf("O JOGO DUROU %d HORA(S)%n", contH+Tf);
            }else{
                for(int i= Tc; i< Tf; i++)
                    contH++;
                System.out.printf("O JOGO DUROU %d HORA(S)%n", contH);
            }
        }
    }
    
}
