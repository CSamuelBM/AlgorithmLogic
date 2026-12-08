package Seccion_2;

import java.util.Scanner;

public class Suma_de_Numeros_Consecutivos_Impares_I {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int x= cs.nextInt();
        int y= cs.nextInt();
        int may, men;
        
        if(x> y){
            may= x;
            men= y;
        }
        else{
            may= y;
            men= x;
        }
        
        suma(may, men);
        
    }

    public static void suma(int may, int men) {

        int sum= 0;
        
        for(int i= men+1; i< may; i++){
            if(i% 2!= 0)
                sum+= i;
        }
            
        System.out.println(sum);
        
    }
    
}
