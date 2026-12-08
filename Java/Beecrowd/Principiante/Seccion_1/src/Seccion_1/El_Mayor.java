package Seccion_1;
  import java.util.Scanner;
public class El_Mayor {
    
    public static void main(String[] args) {
        
        Scanner cs= new Scanner(System.in);
        
        int A= cs.nextInt();
        int B= cs.nextInt();
        int C= cs.nextInt();
        
        System.out.println(mayor(A, B, C)+ " eh o maior");
        
    }
    
    public static int mayor(int A, int B, int C){
        int mayor;
        
        if(A> B && A> C) mayor= A;
        else if(B> C) mayor= B;
        else mayor= C;
        
        return mayor;
    }
    
}
