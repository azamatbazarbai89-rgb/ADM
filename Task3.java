import java.util.Scanner;

public class Task3 {
    static int count1 = 0;
    static int count2 = 0;

    static long power1(long a, long n, long m) {
        count1++;
        if (n == 0) {
            return 1 % m;
        }
        return a * power1(a, n - 1, m) % m;
    }

    static long power2(long a, long n, long m) {
        count2++;
        if (n == 0) {
            return 1 % m;
        }
        long half = power2(a, n / 2, m);
        long res = half * half % m;
        if (n % 2 == 1) {
            res = res * a % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();
        if (n < 0) {
            System.out.println("n must be 0 or more");
            return;
        }
        if (m <= 0) {
            System.out.println("m must be more than 0");
            return;
        }
        a = a % m;
        if (a < 0) {
            a = a + m;
        }

        System.out.println(power2(a, n, m));
        System.out.println("calls of second function: " + count2);

        try {
            System.out.println(power1(a, n, m));
            System.out.println("calls of first function: " + count1);
        } catch (StackOverflowError e) {
            System.out.println("first function: stack overflow, too many calls");
        }
    }
}
