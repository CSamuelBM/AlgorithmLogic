package Seccion_3;

import java.util.Scanner;

public class Grenais {
    
    public static Resultado verif;
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        boolean salir= false;
        int opc;
        int a;
        int b;
        int grenais= 0;
        int Inter= 0;
        int Gremio= 0;
        int Empates= 0;
        
        while(!salir){
            a= cs.nextInt();
            b= cs.nextInt();
            grenais++;
            
            verif= Verif(a, b);
            
            switch(verif){
                case INTER -> Inter++;
                case GREMIO -> Gremio++;
                case EMPATES -> Empates++;
            }
                
            if(grenais>= 1){
                System.out.println("Novo grenal (1-sim 2-nao)");
                opc= cs.nextInt();
                if(opc== 2){
                    salir= true;
                    Salida(grenais, Inter, Gremio, Empates);
                }
            }
            
        }
    }

    enum Resultado {
        INTER,
        GREMIO,
        EMPATES
    }
    
    public static Resultado Verif(int n, int m){
        if(n> m)
            return Resultado.INTER;
        else if(n< m)
            return Resultado.GREMIO;
        else 
            return Resultado.EMPATES;
    }
    
    public static void Salida(int grenais, int Inter, int Gremio, int Empates) {
        
        System.out.printf("%d grenais%n", grenais);
        System.out.println("Inter:"+ Inter);
        System.out.println("Gremio:"+ Gremio);
        System.out.println("Empates:"+ Empates);
        
        verif= Verif(Inter, Gremio);
        switch(verif){
            case INTER:
                System.out.println("Inter venceu mais");
            break;
            case GREMIO:
                System.out.println("Gremio venceu mais");
            break;
            case EMPATES:
                System.out.println("Nao houve vencedor");
            break;
        }
    }
    
}
