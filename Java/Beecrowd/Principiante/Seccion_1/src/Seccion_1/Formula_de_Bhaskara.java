package Seccion_1;
  import java.util.Scanner;
public class Formula_de_Bhaskara {
    
    public static void main(String[] args) {
        Scanner cs= new Scanner(System.in);
        
        double A= cs.nextDouble();
        double B= cs.nextDouble();
        double C= cs.nextDouble();
        
        formulaGeneral(A, B, C);
        
    }
    
    public static void formulaGeneral(double A, double B, double C){
        double potencia= Math.pow(B, 2);
        double multiplicacion= 4* A* C;
        
        double sacarRaiz= potencia- multiplicacion;
        double raiz= Math.sqrt(sacarRaiz);
        
        double divicion= 2* A;
        double menosB= -B;
        
        double R1= (menosB + raiz)/ divicion;
        double R2= (menosB - raiz)/ divicion;
        
        if(sacarRaiz< 0 || A== 0 || B== 0 || C== 0)
           System.out.println("Impossivel calcular");
        else{
           System.out.printf("R1 = %.5f\n", R1);
           System.out.printf("R2 = %.5f\n", R2);
        }
    }
    
}
