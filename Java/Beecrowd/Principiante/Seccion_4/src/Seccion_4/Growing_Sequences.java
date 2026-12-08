package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Growing_Sequences {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int X;
        
        while(true){
            X= Integer.parseInt(br.readLine());
            
            if(X== 0)
                break;
            
            Secuencia(X);
        }
        
    }

    public static void Secuencia(int n) {
        StringBuilder sb= new StringBuilder();
        
        for(int i= 1; i<= n; i++){
            sb.append(i);
            
            if(i< n) 
                sb.append(" ");
        } 
        System.out.println(sb);
    }
    
}
