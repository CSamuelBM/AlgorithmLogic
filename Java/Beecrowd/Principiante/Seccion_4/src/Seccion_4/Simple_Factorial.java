package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Simple_Factorial {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int N= Integer.parseInt(br.readLine());
        
        System.out.println(Factorial(N));
        
    }

    private static int Factorial(int N) {
        if(N== 1)
            return N;

        return N*Factorial(N-1);
    }
    
}
