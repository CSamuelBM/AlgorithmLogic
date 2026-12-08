package Seccion_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Above_the_Secundary_Diagonal {
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        
        String opc= br.readLine();
        float mat[][]= new float[12][12];
        
        for(int i= 0; i< mat.length; i++){
            for(int j= 0; j< mat.length; j++){
                mat[i][j]= Float.parseFloat(br.readLine());
            }
        }
        
        Array(mat, opc);
        
    }

    public static void Array(float[][] mat, String opc) {
        int c1= 0;
        int c2= 11;
        int c3= 0;
        int cont= 0;
        float sum= 0;
        
        for(int i= 0; i< mat.length; i++){
            for(int j= 0; j< mat.length; j++){
                if(c3> c1){
                   c1+= 1;
                   c2-= 1;
                }
                if(i== c1 && j< c2){
                    sum+= mat[i][j];
                    if(opc.equals("M"))
                        cont++;
                }
            }
            c3++;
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
