package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Excediendo_Z {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int A= Integer.parseInt(br.readLine());
        int Z= Integer.parseInt(br.readLine());
        
        while(Z<= A)
            Z= Integer.parseInt(br.readLine());
        
        Extencion(A, Z);
        
    }
    
    public static void Extencion(int A, int Z){
        int suma;
        if(Z<= 0)
            suma= A;
        else
            suma= 0;
        
        int cont= 1;
        
        while(true){
            suma+= A;
            if(suma< Z)
                A+= 1;
            else
                break;
            
            cont++;
        }
        
        System.out.println(cont);
    
    }
    
}
