package Seccion_3;

import java.util.Scanner;

public class Fixed_Password {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n;
        
        while(true){
            n= cs.nextInt();
            
            if(n== 2002){
                System.out.println("Acesso Permitido");
                break;
            }
            else
                System.out.println("Senha Invalida");
            
        }
        
    }
    
}
