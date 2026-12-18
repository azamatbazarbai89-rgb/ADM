import java.util.Scanner;

public class Task7 {
    static long count = 0;

    static long paths(int r, int c) {
        count++;
        if (r == 1 || c == 1) {
            return 1;
        }
        return paths(r - 1, c) + paths(r, c - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        if (r <= 0 || c <= 0) {
            System.out.println("r and c must be 1 or more");
            return;
        }
        if (r + c > 34) {
            System.out.println("grid is too big");
            return;
        }
        System.out.println(paths(r, c));
        System.out.println("calls: " + count);
    }
}
