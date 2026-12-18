import java.util.Scanner;

public class Task6 {
    static int moves = 0;
    static int count = 0;

    static void hanoi(int n, char from, char to, char other) {
        count++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, other, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;
        hanoi(n - 1, other, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("n must be 0 or more");
            return;
        }
        if (n > 20) {
            System.out.println("n is too big");
            return;
        }
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + count);
    }
}
