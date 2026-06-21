import java.util.Scanner;

public class Elephant617A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int friendsPoint = sc.nextInt();
        int stepCount = 0;
        while (friendsPoint > 0) {
            stepCount += 1;
            friendsPoint -= 5;
        }
        System.out.println(stepCount);
    }

}
