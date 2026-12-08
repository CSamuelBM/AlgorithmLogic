package Seccion_3;

import java.util.Scanner;

public class PUM {
 
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int N= cs.nextInt()* 4;
        
        for(int i= 1; i<= N; i++){
            if(Verif(i))
                System.out.println("PUM");
            else 
                System.out.print(i+" ");
            
        }
    }
    
    public static boolean Verif(int n){
        return n% 4== 0;
    }
    
}
