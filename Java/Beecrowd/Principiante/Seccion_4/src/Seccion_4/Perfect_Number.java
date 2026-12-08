package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Perfect_Number {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int n= Integer.parseInt(br.readLine());
        int x;
        int cont= 1;
        
        while(true){
            x= Integer.parseInt(br.readLine());
            Perfecto(x);
            if(cont== n)
                break;
            
            cont++;
        }
    
    }

    public static void Perfecto(int n) {
        int sum= 0;
        
        for(int i= 1; i< n; i++){
            if(n% i== 0)
                sum+= i;
        }
        
        if(sum== n)
            System.out.println(n+ " eh perfeito");
        else
            System.out.println(n+ " nao eh perfeito");
    }
    
}
