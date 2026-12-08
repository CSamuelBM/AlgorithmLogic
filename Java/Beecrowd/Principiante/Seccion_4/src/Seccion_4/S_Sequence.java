package Seccion_4;

public class S_Sequence {
    public static void main(String[] args) {
        
        float s= 1;
        
        for(int i= 2; i<= 100; i++)
            s+= Math.pow(i, -1);
        
        System.out.printf("%.2f%n", s);
        
    }
    
}
