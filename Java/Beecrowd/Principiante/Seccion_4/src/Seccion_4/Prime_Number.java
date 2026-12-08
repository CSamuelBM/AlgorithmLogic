package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Prime_Number {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int n= Integer.parseInt(br.readLine());
        int x;
        int cont= 1;
        
        while(true){
            x= Integer.parseInt(br.readLine());
            Primo(x);
            if(cont== n)
                break;
            
            cont++;
        }
        
    }

    public static void Primo(int x) {
        double n= Math.sqrt(x);
        boolean esPrimo= false;
        
        for(int i= 2; i<= n; i++){
            if(x% i== 0)
                esPrimo= true;
        }
        if(!esPrimo)
            System.out.println(x+ " eh primo");
        else
            System.out.println(x+ " nao eh primo");
        
    }
    
}
