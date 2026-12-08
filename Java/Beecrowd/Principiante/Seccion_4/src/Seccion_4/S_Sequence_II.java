package Seccion_4;

public class S_Sequence_II {
    public static void main(String[] args) {
        
        float s= 1;
        float a= 3;
        float b= 2;
        
        while(true){
            s+= a/ b;
            
            if(a== 39)
                break;
            a+= 2;
            b*= 2;
        }
        System.out.printf("%.2f%n", s);
    }
}
