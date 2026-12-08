package Seccion_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Lowest_Number_and_Position {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        int n= Integer.parseInt(br.readLine());
        int x[]= new int[n];
        
        StringTokenizer st= new StringTokenizer(br.readLine());
        
        for(int i= 0; i< x.length; i++)
            x[i]= Integer.parseInt(st.nextToken());
        
        Format(x);
        
    }
    
    public static void Format(int n[]){
        int menor= n[0];
        int pos= 0;
        
        for(int i= 0; i< n.length; i++){
            if(menor> n[i]){
                menor= n[i];
                pos= i;
            }
        }
        System.out.println("Menor valor: "+ menor);
        System.out.println("Posicao: "+ pos);
    }
    
}
