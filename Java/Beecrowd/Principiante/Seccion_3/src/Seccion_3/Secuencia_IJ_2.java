package Seccion_3;

public class Secuencia_IJ_2 {
    
    public static void main(String[] args) {
        
        int i= 1;
        int j= 7;
        
        while(i!= 11 && j!= 4){
            
            System.out.print("I="+ i);
            
            System.out.print(" J="+ j);
            
            j--;
            
            if(j== 4){
                j= 7;
                i+= 2;
            }
            
            System.out.println();
            
        }
        
    }
    
}
