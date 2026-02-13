import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            for (int i = 0; i < 5; i++) {
                // Find smallest
                if (a <= b && a <= c) {
                    a++;
                } else if (b <= a && b <= c) {
                    b++;
                } else {
                    c++;
                }
            }

            long result = (long) a * b * c;
            System.out.println(result);
        }

        sc.close();
    }
}