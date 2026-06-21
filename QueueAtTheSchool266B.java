import java.util.Scanner;

public class QueueAtTheSchool266B {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int letters = sc.nextInt();
        int turns = sc.nextInt();
        StringBuilder inputString = new StringBuilder(sc.next());

        for (int i = 0; i < turns; i++) {
            for (int j = 0; j < letters - 1; j++) {
                if (inputString.charAt(j) == 'B' && inputString.charAt(j + 1) == 'G') {
                    inputString.setCharAt(j, 'G');
                    inputString.setCharAt(j + 1, 'B');
                    j++;
                }
            }
        }
        System.out.println(inputString);

    }
}