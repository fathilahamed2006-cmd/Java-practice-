class Examination {
    void calculateResult() {
        System.out.println("General Examination Result");
    }
    static void examType() {
        System.out.println("General Examination");
    }
    void displayResult(int mark) {
        System.out.println("Integer Mark: " + mark);
    }
    void displayResult(double mark) {
        System.out.println("Double Mark: " + mark);
    }
}
class TheoryExamination extends Examination {
    double written, internal;
    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }
    @Override
    void calculateResult() {
        double result = written * 0.80 + internal * 0.20;
        System.out.println("Theory Result: " + result);
    }
    static void examType() {
        System.out.println("Theory Examination");
    }
}
class PracticalExamination extends Examination {
    double practical, viva;
    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }
    @Override
    void calculateResult() {
        double result = practical * 0.60 + viva * 0.40;
        System.out.println("Practical Result: " + result);
    }
}
class ProjectExamination extends Examination {
    double project, presentation;
    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }
    @Override
    void calculateResult() {
        double result = project * 0.70 + presentation * 0.30;
        System.out.println("Project Result: " + result);
    }
}
public class ResultCalculation {
    public static void main(String[] args) {
        Examination[] exams = new Examination[3];
        exams[0] = new TheoryExamination(90, 80);
        exams[1] = new PracticalExamination(85, 90);
        exams[2] = new ProjectExamination(95, 85);
        for (int i = 0; i < exams.length; i++) {
            exams[i].calculateResult();
        }
        System.out.println("\nStatic Method Hiding:");
        Examination e = new TheoryExamination();
        e.examType();
        System.out.println("\nMethod Overloading:");
        e.displayResult(90);
        e.displayResult(90.5);
    }
}
