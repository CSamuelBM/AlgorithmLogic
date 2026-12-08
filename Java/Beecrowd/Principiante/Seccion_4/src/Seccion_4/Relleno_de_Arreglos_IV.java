package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Relleno_de_Arreglos_IV {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int n;
        int cont= 1;
        int contP= 0;
        int contI= 0;
        int p[]= new int[5];
        int i[]= new int[5];
        
        while(true){
            n= Integer.parseInt(br.readLine());
            
            if(!isParImpar(n)){
                p[contP]= n;
                if(contP== 4){
                    Par(n, p, contP);
                    contP= -1;
                    System.out.println(cont);
                }
                
                contP++;
            }
            else{
                i[contI]= n;
                if(contI== 4){
                    Impar(n, i, contI);
                    contI= -1;
                    System.out.println(cont);
                }
                
                contI++;
            }
            
            if(cont== 15){
                Impar(n, i, contI-1);
                Par(n, p, contP-1);
                break;
            }
            
            cont++;
        }
        
    }
    
    public static void Par(int n, int p[], int contP) {
        
        for(int i= 0; i<= contP; i++)
            System.out.printf("par[%d] = %d%n", i, p[i]);
        
    }
    
    public static void Impar(int n, int i[], int contI) {
        
        for(int j= 0; j<= contI; j++)
            System.out.printf("impar[%d] = %d%n", j, i[j]);
        
    }
    
    public static boolean isParImpar(int n) {
        return n% 2!= 0;
    }
    
}
