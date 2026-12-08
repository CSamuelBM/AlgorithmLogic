package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Sum_of_Consecutive_Odd_Numbers_III {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int n= Integer.parseInt(br.readLine());
        int x;
        int y;
        int parar= 1;
        
        while(true){
            StringTokenizer st= new StringTokenizer(br.readLine());
            
            x= Integer.parseInt(st.nextToken());
            y= Integer.parseInt(st.nextToken());
            
            Secuencia(x, y);
            
            if(n== parar)
                break;
            
            parar++;
            
        }
    }
    
    public static void Secuencia(int x, int y){
        int cont= 0;
        int sum= 0;
        
        while(true){
            if(cont== y)
                break;
            else if(x% 2!= 0){
                sum+= x;
                cont++;
            }
            x++;
            
        }
        System.out.println(sum);
    }
    
}
