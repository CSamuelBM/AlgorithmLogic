import java.util.Scanner;

public class Consumo {

    public static void main(String[]args){

        Scanner cs= new Scanner(System.in);
        
        int X= cs.nextInt();
        double Y= cs.nextDouble();

        System.out.printf("%.3f km/l\n", combustibleGastado(X, Y));

    }

    public static double combustibleGastado(int X, double Y){
        return X/ Y;
    }

}
