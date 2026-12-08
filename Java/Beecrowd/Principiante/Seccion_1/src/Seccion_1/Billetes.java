package Seccion_1;

import java.util.Scanner;

public class Billetes {
    
    public static void main(String[]args){
        
        Scanner cs= new Scanner(System.in);
        
        int billete= cs.nextInt();
        int arrBilletes[]= {100, 50, 20, 10, 5, 2, 1};  
        
        System.out.println(billete);
        contador(billete, arrBilletes);
        
    }
    
    public static void contador(int billete, int arrBilletes[]){
        for(int i= 0; i< arrBilletes.length; i++){
            
            int contador= (billete/ arrBilletes[i]);
            billete= (billete% arrBilletes[i]);
            
            System.out.println(contador +" nota(s) de R$ "+ arrBilletes[i]+",00");
        }
    }
    
}
