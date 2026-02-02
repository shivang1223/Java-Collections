package Student;

import java.util.ArrayList;

public class StudentScore {
    private ArrayList<Integer> scoreList = new ArrayList<>();

    public void addScore(int score) {
        scoreList.add(score);
    }
    public ArrayList<Integer> findScoresAboveCutoff(int score) {
        ArrayList<Integer> resultList = new ArrayList<>();
        for(Integer s : scoreList) {
            if(s > score) {
                resultList.add(s);
            }
        }
        return resultList;
    }
}
