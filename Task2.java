import java.util.Scanner;

public class Task2 {
    static int count = 0;

    static void read(Scanner sc, int[] arr, int i) {
        if (i == arr.length) {
            return;
        }
        arr[i] = sc.nextInt();
        read(sc, arr, i + 1);
    }

    static int findMax(int[] arr, int i) {
        count++;
        if (i == arr.length - 1) {
            return arr[i];
        }
        int m = findMax(arr, i + 1);
        if (arr[i] > m) {
            return arr[i];
        } else {
            return m;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("array is empty");
            return;
        }
        int[] arr = new int[n];
        read(sc, arr, 0);
        System.out.println(findMax(arr, 0));
        System.out.println("calls: " + count);
    }
}
