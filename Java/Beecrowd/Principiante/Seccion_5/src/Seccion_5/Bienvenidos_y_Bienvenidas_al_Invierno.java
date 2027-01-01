import java.util.Scanner;

public class Bienvenidos_y_Bienvenidas_al_Invierno {
    private static String humor(boolean flag) {
        return flag ? ":)" : ":(";
    }

    private static boolean figure(int a, int b, int c) {
        if (a > b && (b < c || b == c)) {
            return true;
        } else if (a < b && (b > c || b == c)) {
            return false;
        } else if (a < b && b < c) {
            return (c - b) >= (b - a);
        } else if (a > b && b > c) {
            return (b - c) < (a - b);
        } else if (a == b) {
            return b < c;
        }
        return false;
    }

    private static boolean inData() {
        Scanner cs = new Scanner(System.in);
        int a = cs.nextInt();
        int b = cs.nextInt();
        int c = cs.nextInt();
        return figure(a, b, c);
    }

    private static void showData() {
        boolean flag = inData();
        System.out.printf("%s%n", humor(flag));
    }

    public static void main(String[] args) {
        showData();
    }
}
