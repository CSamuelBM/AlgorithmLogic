package Seccion_2;

import java.util.Scanner;

public class Animal {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        String palabra1= cs.next();
        String palabra2= cs.next();
        String palabra3= cs.next();
        
        QueAnimal(palabra1, palabra2, palabra3);
        
    }

    public static void QueAnimal(String palabra1, String palabra2, String palabra3) {

        if(palabra1.equals("vertebrado")){
            if(palabra2.equals("ave")){
                switch(palabra3){
                    case "carnivoro":
                        System.out.println("aguia");
                    break;
                    case "onivoro":
                        System.out.println("pomba");
                    break;
                }
            }
            else{
                switch(palabra3){
                    case "onivoro":
                        System.out.println("homem");
                    break;
                    case "herbivoro":
                        System.out.println("vaca");
                    break;
                }
            }
        }
        else{
            if(palabra2.equals("inseto")){
                switch(palabra3){
                    case "hematofago":
                        System.out.println("pulga");
                    break;
                    case "herbivoro":
                        System.out.println("lagarta");
                    break;
                }
            }
            else{
                switch(palabra3){
                    case "hematofago":
                        System.out.println("sanguessuga");
                    break;
                    case "onivoro":
                        System.out.println("minhoca");
                    break;
                }
            }
        }

    }
    
}
