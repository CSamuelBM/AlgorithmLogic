import java.util.Scanner;

public class Prefacio {
    private static int division(int a, int b) {
        return a / b;
    }

    private static int residue(int a, int b) {
        return a % b;
    }

    private static String logicTertiary(int a, int b, int q, int r) {
        if (r < 0) {
            while (true) {
                int qPrima = q + 1;
                int rPrima = r + (b * (-1));
                if (((b * qPrima) + rPrima) == a) {
                    return qPrima+ " "+ rPrima;
                }
                q = qPrima;
                r = rPrima;
            }
        }
        return q+ " "+ r;
    }

    private static String logicSecondary(int b, int q, int r) {
        int qPrima = q - 1;
        int rPrima = r + b;
        return qPrima+ " "+ rPrima;
    }

    private static String logicPrimary(int a, int b) {
        int q = division(a, b);
        int r = residue(a, b);
        if (a < 0 && b < 0) {
            return logicTertiary(a, b, q, r);
        }else if (r < 0) {
            return logicSecondary(b, q, r);
        }
        return q+ " "+ r;
    }

    private static void showData(int a, int b) {
        System.out.printf("%s%n", logicPrimary(a, b));
    }

    private static void inData() {
        Scanner cs = new Scanner(System.in);
        int a = cs.nextInt();
        int b = cs.nextInt();
        showData(a, b);
    }

    public static void main(String[] args) {
        inData();
    }
}
