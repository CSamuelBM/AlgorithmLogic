package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ages {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int edad;
        int cont= 0;
        int contEdad= 0;
        
        while(true){
            edad= Integer.parseInt(br.readLine());
            
            if(edad> -1){
                contEdad+= edad;
                cont++;
            }
            else{
                Promedio(contEdad, cont);
                break;
            }
            
        }
    }
    
    public static void Promedio(float edades, float cantidadEdades){
        System.out.printf("%.2f%n", (edades/ cantidadEdades));
    }
    
}
