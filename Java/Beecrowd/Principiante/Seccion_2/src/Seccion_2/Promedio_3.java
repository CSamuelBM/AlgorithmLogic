package Seccion_2;
  import java.util.Scanner;
public class Promedio_3 {
    
    private static Scanner cs= new Scanner(System.in);
    
    public static void main(String[] args) {
        
        double N1= cs.nextDouble();
        double N2= cs.nextDouble();
        double N3= cs.nextDouble();
        double N4= cs.nextDouble();
        
        Promedio(N1, N2, N3, N4);
        
    }
    
    public static void Promedio(double N1, double N2, double N3, double N4){
        double n1p= N1*10;
        double n2p= N2*10;
        double n3p= N3*10;
        double n4p= N4*10;
        
        int n1= (int) n1p;
        int n2= (int) n2p;
        int n3= (int) n3p;
        int n4= (int) n4p;
        
        int prePro= (n1* 2)+ (n2* 3)+ (n3* 4)+ (n4* 1);
        
        double promedio= ( prePro )/ 10;
        double promedio1= (promedio)/ 10;
        double N5, promedio2;
        
        if(promedio1>= 5.0 && promedio1<= 6.9){
            N5= cs.nextDouble();
            System.out.printf("Media: %.1f\n", promedio1);
            System.out.println("Aluno em exame.");
            System.out.printf("Nota do exame: %.1f\n", N5);
            promedio2= ( promedio1+ N5 )/ 2;
            if(promedio2>= 5.0)
                System.out.println("Aluno aprovado.");
            else
                System.out.println("Aluno reprovado");
            System.out.printf("Media final: %.1f\n", promedio2);
            
        }else if(promedio1>= 7.0){
            System.out.printf("Media: %.1f\n", promedio1);
            System.out.println("Aluno aprovado.");
        }else{
            System.out.printf("Media: %.1f\n", promedio1);
            System.out.println("Aluno reprovado.");
        }
        
    }
    
}
