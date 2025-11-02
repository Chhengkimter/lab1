import java.util.Scanner;

public class Lab1_6 {
    public static void main(String[] args){
        Scanner Gojo = new Scanner(System.in);
        System.out.print("Input your scorces of 4 subjects (Math, English,Physics, and Programming) :");

        String[] Course = {"Math", "English", "Physics", "Programming"};
        int numCourse = Course.length;
        int[] Score = new int[numCourse];
        
        Double Sumscore = (double) 0;
        for (int i=0; i<Score.length; i++) {
            Score[i] = Gojo.nextInt();
            Sumscore += Score[i];
        }
        Gojo.close();

        int max = Score[0];
        int min = Score[0];
        String maxCourse = Course[0];
        String minCourse = Course[0];
        String S = "course";

        for(int j=1; j<Course.length; j++){
            if (Score[j] > max) {
                max = Score[j];
                maxCourse = Course[j];
            } else if (Score[j] == max) {
                maxCourse += " and " + Course[j];
                S = "courses";
            } 
            if (Score[j] < min) {
                min = Score[j];
                minCourse = Course[j];
            } else if (Score[j] == min) {
                minCourse += " and " + Course[j];
                S = "courses";
            }
        }
        Double Average = (Double) Sumscore/numCourse;

        System.out.println("Max score is:" + max + " (" + maxCourse + " " + S + ")");
        System.out.println("Min score is:" + min + " (" + minCourse + " " + S + ")");
        System.out.println("Average score of this student is: " + Average);

    }
}
