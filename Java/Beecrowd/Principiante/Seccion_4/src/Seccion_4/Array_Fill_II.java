package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Array_Fill_II {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int n= Integer.parseInt(br.readLine())-1;
        int cont= -1;
        int contI= -1;
        
        while(true){
            
            if(contI== 999)
                break;
            
            contI++;
            
            if(cont>= n)
                cont= -1;
            
            cont++;
            
            System.out.printf("N[%d] = %d%n", contI, cont);
        }
        
    }
}
