package Seccion_3;

import java.util.ArrayList;
import java.util.Scanner;

public class El_Mas_Alto_y_Su_Posicion {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        ArrayList<Integer> lista= new ArrayList<>();
        
        int n;
        
        for(int i= 1; i<= 100; i++){
            lista.add(n= cs.nextInt());
        }
        
        MasAlto(lista);
        
    }

    public static void MasAlto(ArrayList<Integer> lista) {

        int masAlto= lista.get(0);
        int pos= 0;
        
        for(int i: lista){
            if(i> masAlto){
                masAlto= i;
                pos= lista.indexOf(masAlto)+1;
            }
        }
            
        System.out.println(masAlto);  
        System.out.println(pos);

    }
    
}
