package Seccion_2;

import java.util.Scanner;

public class Clasificacion_Simple {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int arr[]= new int[3];
        int arrN[]= new int[arr.length];
        
        for(int i= 0; i< arr.length; i++){
            arr[i]= cs.nextInt();
            arrN[i]= arr[i];
        }
        
        Clasificacion(arr); 
        
        System.out.println("");
        
        for(int i= 0; i< arrN.length; i++)
            System.out.println(arrN[i]);
        
    }

    public static void Clasificacion(int arr[]) {
        
        for(int i= 0; i< arr.length-1; i++){
            for(int j= 0; j< arr.length-1; j++){
                if(arr[j]> arr[j+1]){
                    int aux= arr[j+1];
                    arr[j+1]= arr[j];
                    arr[j]= aux;
                }
            }
        }
        
        for(int i= 0; i< arr.length; i++)
            System.out.println(arr[i]);
        
    }
    
    
}
