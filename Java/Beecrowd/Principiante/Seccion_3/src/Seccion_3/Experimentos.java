package Seccion_3;

import java.util.ArrayList;
import java.util.Scanner;

public class Experimentos {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        ArrayList<Integer> listaC= new ArrayList<>();
        ArrayList<Integer> listaR= new ArrayList<>();
        ArrayList<Integer> listaS= new ArrayList<>();
        
        int n= cs.nextInt();
        int cant;
        char tipo;
        
        for(int i= 0; i< n; i++){
            
            cant= cs.nextInt();
            tipo= cs.next().charAt(0);
            
            switch(tipo){
                case 'C':
                    listaC.add(cant);
                break;
                case 'R':
                    listaR.add(cant);
                break;
                case 'S':
                    listaS.add(cant);
                break;
            }
            
        }
        
        Cantidades(listaC, listaR, listaS);
        
    }

    public static void Cantidades(ArrayList<Integer> listaC, ArrayList<Integer> listaR, ArrayList<Integer> listaS) {
        
        int C= Suma(listaC);
        int R= Suma(listaR);
        int S= Suma(listaS);
        
        int total= C+ R+ S;
        
        System.out.println("Total: "+ total +" cobaias");
        
        System.out.println("Total de coelhos: "+ C);
        System.out.println("Total de ratos: "+ R);
        System.out.println("Total de sapos: "+ S);
        
        System.out.printf("Percentual de coelhos: %.2f %%%n", Porcentaje(C, total));
        System.out.printf("Percentual de ratos: %.2f %%%n", Porcentaje(R, total));
        System.out.printf("Percentual de sapos: %.2f %%%n", Porcentaje(S, total));
        
    }
    
    private static int Suma(ArrayList<Integer> listaN){
        
        int suma= 0;
        
        for(int i: listaN)
            suma+= i;
        
        return suma;
        
    }
    
    private static float Porcentaje(float n, float total){
        
        return (n/ total)*100;
        
    }
    
}
