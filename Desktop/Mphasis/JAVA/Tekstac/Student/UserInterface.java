package Student;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentScore studentScore = new StudentScore();

        System.out.println("Enter number of students");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter student scores");
        for(int i = 0; i < n;  i++){
            Integer score = sc.nextInt();
            studentScore.addScore(score);
        }
        System.out.println("Enter cutoff score");
        Integer searchScore = sc.nextInt();
        ArrayList<Integer> result = studentScore.findScoresAboveCutoff(searchScore);

        if(result.isEmpty()) {
            System.out.println("No score found");
        }
        else{
            System.out.println("Scores above cutoff");
            for(Integer s : result) {
                System.out.println(s);
            }
        }
        sc.close();
    }
}
