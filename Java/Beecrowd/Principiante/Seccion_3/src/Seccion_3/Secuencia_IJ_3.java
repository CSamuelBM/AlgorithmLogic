package Seccion_3;

public class Secuencia_IJ_3 {
    
    public static void main(String[] args) {
        
        int i= 1;
        int j= 7;
        int cont= 0;
        
        while(i!= 11 && j!= 17){
            
            if(cont== 3){
                i+= 2;
                j+= 5;
                cont= 0;
            }
            
            if(i== 11 && j== 17)
                return;
            
            System.out.print("I="+ i);
            System.out.print(" J="+ j--);
            System.out.println();
            
            cont++;
        }
        
    }
    
}
