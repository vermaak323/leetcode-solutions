import java.util.Scanner;

public class WayTooLongWords71A {

    public static void calcLetter(String arr[]) {
        String outputArray[] = new String[arr.length - 1];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() > 10) {
                System.out.print(arr[i].charAt(0));
                System.out.print(arr[i].length() - 2);
                System.out.print(arr[i].charAt(arr[i].length() - 1));
                System.out.println();
            } else {
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int numberOfWords = sc.nextInt();
        String inputArray[] = new String[numberOfWords];
        for (int i = 0; i < numberOfWords; i++) {
            inputArray[i] = sc.next();
        }
        calcLetter(inputArray);

    }

}
