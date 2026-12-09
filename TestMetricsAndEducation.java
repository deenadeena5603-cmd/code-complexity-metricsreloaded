import java.util.Arrays;
import java.util.List;

public class TestMetricsAndEducation {

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Test failed: " + message);
        }
    }

    public static void main(String[] args) {
        // Test EducationSystem
        EducationSystem sys = new EducationSystem();
        double grade = EducationSystem.gradeAssignment("12345678901234567890");
        check(Math.abs(grade - 2.0) < 1e-6, "gradeAssignment should divide length by 10");
        check(Math.abs(EducationSystem.gradeAssignment("x".repeat(200)) - 10.0) < 1e-6,
                "gradeAssignment should cap at 10.0");

        sys.addGrade("s1", 8.0);
        sys.addGrade("s1", 9.0);
        check(Math.abs(sys.calculateAverage("s1") - 8.5) < 1e-6, "average should be 8.5");

        sys.addPreference("s1", "Cloud Computing");
        check(sys.getRecommendedPath("s1").contains("Cloud Computing"),
                "recommended path should include Cloud Computing");

        sys.answerQuestion(true);
        check(sys.getCurrentDifficulty() == 2, "difficulty should increment on correct answer");
        sys.answerQuestion(false);
        sys.answerQuestion(false);
        check(sys.getCurrentDifficulty() == 1, "difficulty should floor at 1");

        // Test MetricsAnalyzer static calculation
        List<String> sampleJava = Arrays.asList(
                "public class Sample {",
                "    private int count = 0;",
                "    public int check(int x) {",
                "        if (x > 0) {",
                "            return x;",
                "        }",
                "        return 0;",
                "    }",
                "}"
        );
        Object[] row = MetricsAnalyzer.computeMetrics("Sample.java", sampleJava);
        check("Sample.java".equals(row[0]), "file name mismatch");
        check((Integer) row[1] == 1, "expected 1 class");
        check((Integer) row[5] >= 2, "expected cyclomatic complexity >= 2");

        System.out.println("All Java tests passed!");
    }
}
