import java.util.Scanner;

public class Task1 {
    static int count = 0;

    static long sumDigits(long n, int b) {
        count++;
        if (n < b) {
            return n;
        }
        return n % b + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int b = sc.nextInt();
        if (b < 2) {
            System.out.println("base must be 2 or more");
            return;
        }
        if (n < 0) {
            n = -n;
        }
        long answer = sumDigits(n, b);
        System.out.println(answer);
        System.out.println("calls: " + count);
    }
}
