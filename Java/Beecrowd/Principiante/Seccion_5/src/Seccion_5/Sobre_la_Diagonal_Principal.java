package Seccion_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Sobre_la_Diagonal_Principal {
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        String opc= br.readLine();
        float mat[][]= new float[12][12];
        
        for(int i= 0; i< mat.length; i++){
            for(int j= 0; j< mat.length; j++){
                mat[i][j]= Float.parseFloat(br.readLine());
            }
        }
        
        Array(opc, mat);
        
    }

    public static void Array(String opc, float[][] mat) {
        float sum= 0;
        int cont= 0;
        
        for(int i= 0; i< mat.length; i++){
            for(int j= 0; j< mat.length; j++){
                if(i!= j && i< j){
                    sum+= mat[i][j];
                    if(opc.equals("M"))
                        cont++;
                }
            }
        }
        
        switch(opc){
            case "S":
                System.out.printf("%.1f%n", sum);
            break;
            case "M":
                System.out.printf("%.1f%n", sum/ cont);
            break;
        }
        
    }
    
}
