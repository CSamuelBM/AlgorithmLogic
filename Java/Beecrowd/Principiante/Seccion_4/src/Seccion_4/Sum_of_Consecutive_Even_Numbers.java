package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Sum_of_Consecutive_Even_Numbers {
    
    public static void main(String[] args)throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int x;
        
        while(true){
            x= Integer.parseInt(br.readLine());
            
            if(x== 0)
                break;
            
            Secuencia(x);
            
        }
        
    }

    public static void Secuencia(int x) {
       int cont= 0;
       int sum = 0;
       
       while(true){
           
           if(cont== 5)
               break;
           else if(x% 2== 0){
               sum+= x;
               cont++;
           }
           
           x++;
       }
       System.out.println(sum);
       
    }
    
}
