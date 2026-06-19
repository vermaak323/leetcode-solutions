import java.util.Scanner;

public class translation41A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        StringBuilder firstWord = new StringBuilder(sc.next());
        StringBuilder secondWord = new StringBuilder(sc.next());
        if (secondWord.toString().equals(firstWord.reverse().toString())) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

    }

}
