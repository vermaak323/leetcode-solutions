import java.util.Scanner;

public class team231A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int questions = sc.nextInt();
        int teamStats[][] = new int[questions][3];
        for (int i = 0; i < questions; i++) {
            teamStats[i][0] = sc.nextInt();
            teamStats[i][1] = sc.nextInt();
            teamStats[i][2] = sc.nextInt();
        }

        int finalAns = 0;
        for (int i = 0; i < questions; i++) {
            if (teamStats[i][0] + teamStats[i][1] + teamStats[i][2] >= 2) {
                finalAns++;
            }
        }
        System.out.println(finalAns);
    }

}
