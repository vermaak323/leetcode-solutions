import java.util.Scanner;

public class StringTask118A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next().toLowerCase();
        StringBuilder outputString = new StringBuilder("");
        for (int i = 0; i < inputString.length(); i++) {
            if (inputString.charAt(i) == 'a'
                    || inputString.charAt(i) == 'e'
                    || inputString.charAt(i) == 'i'
                    || inputString.charAt(i) == 'o'
                    || inputString.charAt(i) == 'u'
                    || inputString.charAt(i) == 'y') {
            } else {
                outputString.append('.').append(inputString.charAt(i));
            }
        }
        System.out.println(outputString);
    }
}