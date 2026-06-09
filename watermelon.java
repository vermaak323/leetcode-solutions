import java.util.Scanner;

public class watermelon {

    public static String calcWeight(int n) {
        if (n > 2 && n % 2 == 0) {
            return "YES";
        }
        return "NO";
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(calcWeight(n));
    }

}
