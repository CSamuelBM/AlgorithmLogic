import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class La_Carrera_de_Babosas {
    private final static Scanner cs = new Scanner(System.in);

    private static int maxSpeed(List<Integer> speeds) {
        int max = speeds.get(0);
        for (int speed : speeds) {
            if (speed > max) {
                max = speed;
            }
        }
        return max;
    }

    private static int showLevel(int maxSpeed) {
        if (maxSpeed < 10) {
            return 1;
        } else if (maxSpeed >= 10 && maxSpeed < 20) {
            return 2;
        } else {
            return 3;
        }
    }

    private static void showData(List<Integer> speeds) {
        System.out.println(showLevel(maxSpeed(speeds)));
    }

    private static void inData(int sizeSlugs) {
        List<Integer> speeds = new ArrayList<>();
        while (true) {
            if (sizeSlugs == 0) {
                showData(speeds);
                return;
            }
            speeds.add(cs.nextInt());
            sizeSlugs--;
        }
    }

    private static void eof() {
        while (cs.hasNextInt()) {
            int sizeSlugs = cs.nextInt();
            inData(sizeSlugs);
        }
    }

    public static void main(String[] args) {
        eof();
    }
}
