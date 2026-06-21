import java.util.Scanner;

public class dominoPiling50A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int multiple = m * n;
        if (multiple % 2 == 0) {
            System.out.println(multiple / 2);
        } else {
            System.out.println((multiple - 1) / 2);
        }
    }

}
