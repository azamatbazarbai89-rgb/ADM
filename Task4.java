import java.util.Scanner;

public class Task4 {
    static long count = 0;

    static long G(int n, long p, long q) {
        count++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("n must be 0 or more");
            return;
        }
        if (n > 45) {
            System.out.println("n is too big");
            return;
        }
        System.out.println(G(n, p, q));
        System.out.println("calls: " + count);
    }
}
