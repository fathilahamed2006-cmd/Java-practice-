
class GradeProcessor {

    static void process(int m1, int m2, int m3, double w1, double w2, double w3) {

        double average =
            (m1 * w1 + m2 * w2 + m3 * w3) /
            (w1 + w2 + w3);

        String grade =
            average >= 90 ? "A" :
            average >= 75 ? "B" :
            average >= 60 ? "C" : "F";

        int count = 0;

        if (m1 >= 35) count++;
        if (m2 >= 35) count++;
        if (m3 >= 35) count++;

        boolean pass = average >= 40 && count >= 2;

        System.out.println("Marks: " + m1 + ", " + m2 + ", " + m3);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));

        System.out.println();
    }
}

public class Main {

    public static void main(String[] args) {

        GradeProcessor.process(95, 90, 92, 0.4, 0.3, 0.3);
        GradeProcessor.process(80, 75, 70, 0.4, 0.3, 0.3);
        GradeProcessor.process(60, 65, 30, 0.4, 0.3, 0.3);
        GradeProcessor.process(20, 30, 35, 0.4, 0.3, 0.3);
    }
}
