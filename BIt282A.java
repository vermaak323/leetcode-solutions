import java.util.Scanner;

public class BIt282A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String arr[] = new String[n];
        int x = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }
        for (int i = 0; i < n; i++) {
            if (arr[i].contains("+")) {
                x++;
            } else if (arr[i].contains("-")) {
                x--;
            }
        }
        System.out.println(x);
    }

}
