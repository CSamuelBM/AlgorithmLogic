package Seccion_3;

import java.util.Scanner;

public class Secuencia_de_Numeros_y_Suma {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int M;
        int N;
        
        while(true){
            M= cs.nextInt();
            N= cs.nextInt();
            
            if(M<= 0 || N<= 0)
                break;
            
            if(M> 0 && N> 0)
                Suma(M, N);
        }
        
    }

    public static void Suma(int M, int N) {
        int suma= 0;

        if(M> N){
            int aux= M;
            M= N;
            N= aux;
        }
        
        for(int i= M; i<= N; i++){
            suma+= i;
            System.out.print(i+" ");
        }
        System.out.println("Sum="+ suma);
    }
    
}
