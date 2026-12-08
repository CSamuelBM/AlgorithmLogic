package Seccion_3;

import java.util.Scanner;

public class Type_of_Fuel {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int n;
        boolean salir= false;
        int cont1= 0;
        int cont2= 0;
        int cont3= 0;

        while(!salir){
            n= cs.nextInt();
            
            if(n== 4){
                salir= true;
                Result(cont1, cont2, cont3);
            }
            cont1+= Contador(Verif(n, 1));
            cont2+= Contador(Verif(n, 2));
            cont3+= Contador(Verif(n, 3));
            
        }
        
    }
    
    public static boolean Verif(int n, int m) {
        return n== m;
    }
    
    public static int Contador(boolean verif){
        if(!verif)
            return 0;
        
        return 1;
    }

    public static void Result(int cont1, int cont2, int cont3) {
        System.out.println("MUITO OBRIGADO");
        System.out.println("Alcool: "+ cont1);
        System.out.println("Gasolina: "+ cont2);
        System.out.println("Diesel: "+ cont3);
    }

}
