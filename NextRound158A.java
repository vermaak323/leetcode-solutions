import java.util.Scanner;

public class NextRound158A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int participants = sc.nextInt();
        int highScoreParticipantPlace = sc.nextInt();

        int participantScores[] = new int[participants];

        for (int i = 0; i < participants; i++) {
            participantScores[i] = sc.nextInt();
        }

        int highestScore = participantScores[highScoreParticipantfPlace - 1];
        int count = 0;
        for (int i = 0; i < participants; i++) {
            if (participantScores[i] >= highestScore && participantScores[i] != 0) {
                count++;
            }
        }
        System.out.println(count);

    }

}
