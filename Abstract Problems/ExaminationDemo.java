abstract class ExamQuestion {
    String questionText;
    final int maxMarks;
    ExamQuestion(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }
    abstract void evaluateAnswer(String answer);
    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}
class MCQQuestion extends ExamQuestion {
    String correctAnswer;
    MCQQuestion(String questionText, int maxMarks, String correctAnswer) {
        super(questionText, maxMarks);
        this.correctAnswer = correctAnswer;
    }
    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Obtained: " + maxMarks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Obtained: 0");
        }
    }
}
class DescriptiveQuestion extends ExamQuestion {
    DescriptiveQuestion(String questionText, int maxMarks) {
        super(questionText, maxMarks);
    }
    @Override
    void evaluateAnswer(String answer) {
        int marksObtained = 4;
        System.out.println("Descriptive Answer Evaluated");
        System.out.println("Marks Obtained: " + marksObtained);
    }
}
public class ExaminationDemo {
    public static void main(String[] args) {
        MCQQuestion mcq = new MCQQuestion(
            "What is Java?",
            5,
            "Programming Language"
        );
        System.out.println("MCQ QUESTION");
        mcq.displayQuestion();
        mcq.evaluateAnswer("Programming Language");
        System.out.println();
        DescriptiveQuestion dq = new DescriptiveQuestion(
            "Explain OOP concepts",
            10
        );
        System.out.println("DESCRIPTIVE QUESTION");
        dq.displayQuestion();
        dq.evaluateAnswer("OOP is a programming approach");
    }
}
