package Seccion_1;

import java.util.Scanner;

public class Billetes_y_Monedas {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
     
        float valorMonetarioI= cs.nextFloat();
        int valorMonetario= (int)Math.round(valorMonetarioI* 100);
        
        int billetes[]= {10000, 5000, 2000, 1000, 500, 200};
        int monedas[]= {100, 50, 25, 10, 5, 1};
        
        billetesMonedas(valorMonetario, billetes, monedas);
        
    }
    
    public static void billetesMonedas(int valorMonetario, int billetes[], int monedas[]){
       
       String billetesV[]= {"100.00", "50.00", "20.00", "10.00", "5.00", "2.00"};
       String monedasV[]= {"1.00", "0.50", "0.25", "0.10", "0.05", "0.01"}; 
        
       System.out.println("NOTAS:");
       
       for(int i= 0; i< billetes.length; i++){
           
           int contadorB= (valorMonetario/ billetes[i]);
           valorMonetario= (valorMonetario% billetes[i]);
           
           System.out.println(contadorB +" nota(s) de R$ "+ billetesV[i]);
           
       }
       
       int residuo= valorMonetario;
       
       System.out.println("MOEDAS:");
       
       for(int j= 0; j< monedas.length; j++){
           
           int contadorM= (residuo/ monedas[j]);
           residuo= (residuo% monedas[j]);
           
           System.out.println(contadorM +" moeda(s) de R$ "+ monedasV[j]);
           
       }
       
    }
    
}
