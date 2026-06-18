import java.util.Scanner;

public class petyaAndStrings112A {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String firstString = sc.nextLine().toLowerCase();
        String secondString = sc.nextLine().toLowerCase();

        for (int i = 0; i < firstString.length(); i++) {

            if (firstString.charAt(i) < secondString.charAt(i)) {
                System.out.println("-1");
                return;
            }
            if (firstString.charAt(i) > secondString.charAt(i)) {
                System.out.println("1");
                return;
            }

        }
        System.out.println("0");
    }
}
