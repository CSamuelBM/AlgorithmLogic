package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Easy_Fibonacci {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int N= Integer.parseInt(br.readLine());
        
        Serie1(N);
        //FormatoSerie2(N);
    }

    public static void Serie1(int n) {
       int a= 0;
       int b= 1;
       int c;
       
       for(int i= 0; i< n; i++){
           c= b;
           b= a;
           
           if(i!= n-1)
               System.out.print(a+" ");
           else
               System.out.print(a);
           
           a= b+ c;
       }
       System.out.println();
    }

    public static int Serie2(int N) {
        if(N== 0)
            return 0;
        if(N== 1)
            return 1;
        
        return Serie2(N-1)+ Serie2(N-2);
    }
    
    public static void FormatoSerie2(int N){
        for(int i= 0; i< N; i++){
            if(i!= N-1)
                System.out.print(Serie2(i)+" ");
            else
                System.out.print(Serie2(i));
        }
        System.out.println();
        
    }
    
}
