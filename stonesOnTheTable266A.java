import java.util.Scanner;

public class stonesOnTheTable266A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        String inputString = sc.next();
        int count = 0;
        for (int i = 0; i < number; i++) {
            if (i + 1 < number && inputString.charAt(i) == inputString.charAt(i + 1)) {
                while (i + 1 < number && inputString.charAt(i) == inputString.charAt(i + 1)) {
                    count++;
                    i++;
                }
            }
        }
        System.out.println(count);
    }
}