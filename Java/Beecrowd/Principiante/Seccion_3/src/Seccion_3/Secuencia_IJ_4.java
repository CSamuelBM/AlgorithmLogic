package Seccion_3;

public class Secuencia_IJ_4 {
 
    public static void main(String[] args) {
        
        float i= 0;
        float j= 1;
        float ij= 0;
        int cont= 0;
        
        while(i< 2.2 && ij!= 5){
            
            if(cont== 3){
                i+= .2;
                j= 1;
                cont= 0;
            }
            
            ij= i+j;
            
            if(i== 0 || i== 1 || i> 2){
                System.out.printf("I=%.0f", i);
                System.out.printf(" J=%.0f", ij);
            }
            else{
                System.out.printf("I=%.1f", i);
                System.out.printf(" J=%.1f", ij);
            }
            
            j++;
            cont++;
            System.out.println();
        }
        
    }
    
}
