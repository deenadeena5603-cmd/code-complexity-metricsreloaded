import java.util.*;

public class EducationSystem {

    // 1. Automated Grading System
    public static double gradeAssignment(String submission) {
        return Math.min(submission.length() / 10.0, 10.0); // Simple grading logic: max grade is 10
    }

    // 2. Personalized Learning Paths
    Map<String, List<String>> studentPreferences = new HashMap<>();
    List<String> availableTopics = Arrays.asList(
            "Data Structures", "Machine Learning", "Artificial Intelligence",
            "Web Development", "Database Management",
            "Software Engineering", "Mobile App Development",
            "Cyber Security", "Cloud Computing", "DevOps"
    );

    public void addPreference(String studentId, String topic) {
        studentPreferences.putIfAbsent(studentId, new ArrayList<>());
        studentPreferences.get(studentId).add(topic);
    }

    public List<String> getRecommendedPath(String studentId) {
        return studentPreferences.getOrDefault(studentId, new ArrayList<>());
    }

    // 3. Student Performance Analytics
    private Map<String, List<Double>> studentGrades = new HashMap<>();

    public void addGrade(String studentId, double grade) {
        studentGrades.putIfAbsent(studentId, new ArrayList<>());
        studentGrades.get(studentId).add(grade);
    }

    public double calculateAverage(String studentId) {
        List<Double> grades = studentGrades.getOrDefault(studentId, Collections.emptyList());
        return grades.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    // 4. Feedback Mechanism
    private Map<String, List<String>> feedbacks = new HashMap<>();

    public void addFeedback(String studentId, String feedback) {
        feedbacks.putIfAbsent(studentId, new ArrayList<>());
        feedbacks.get(studentId).add(feedback);
    }

    public List<String> getFeedbacks(String studentId) {
        return feedbacks.getOrDefault(studentId, new ArrayList<>());
    }

    // 5. Resource Recommendation Engine
    private Map<String, List<String>> resources = new HashMap<>();

    public void addResource(String topic, String resource) {
        resources.putIfAbsent(topic, new ArrayList<>());
        resources.get(topic).add(resource);
    }

    public List<String> recommendResources(String topic) {
        return resources.getOrDefault(topic, new ArrayList<>());
    }

    // 6. Course Scheduling Optimization
    public void scheduleCourse(String courseName, List<String> preferredTimes) {
        System.out.println("Scheduled " + courseName + " at " + preferredTimes);
    }

    // 7. Adaptive Quiz System
    private int difficultyLevel = 1;

    public void answerQuestion(boolean isCorrect) {
        if (isCorrect) {
            difficultyLevel++;
        } else {
            difficultyLevel = Math.max(1, difficultyLevel - 1);
        }
    }

    public int getCurrentDifficulty() {
        return difficultyLevel;
    }

    // 8. Learning Analytics Dashboard
    private Map<String, Double> engagementScores = new HashMap<>();

    public void updateEngagement(String studentId, double score) {
        engagementScores.put(studentId, score);
    }

    public void displayDashboard(String studentId) {
        System.out.println("Engagement Score for " + studentId + ": "
                + engagementScores.getOrDefault(studentId, 0.0));
    }

    public static void main(String[] args) {
        EducationSystem system = new EducationSystem();
        Scanner scanner = new Scanner(System.in);

        String[] defaultSubmissions = {
                "This essay discusses the importance of data structures in programming.",
                "The research paper analyzes the impact of machine learning on various industries.",
                "Here is my implementation of a binary search algorithm in Python.",
                "Attached are my presentation slides on artificial intelligence.",
                "Solutions to problem set 3 from the course textbook.",
                "A short story about a programmer who discovers a hidden code.",
                "This case study evaluates machine learning algorithms in ecommerce.",
                "Lab report detailing the experiment on sorting algorithms.",
                "Discussion post exploring ethical implications of AI.",
                "Final project report on building a web application using React."
        };

        // Add resources for each topic
        system.addResource("Data Structures", "Introduction to Algorithms by Cormen et al.");
        system.addResource("Data Structures", "Data Structures and Algorithms in Java by Goodrich.");
        system.addResource("Data Structures", "GeeksforGeeks Data Structures Articles.");
        system.addResource("Data Structures", "Coursera Data Structures Course.");
        system.addResource("Data Structures", "EdX Data Structures Course.");

        system.addResource("Machine Learning", "Pattern Recognition and Machine Learning by Bishop.");
        system.addResource("Machine Learning", "Hands-On Machine Learning with Scikit-Learn, Keras, and TensorFlow by Geron.");
        system.addResource("Machine Learning", "Coursera Machine Learning Course by Andrew Ng.");
        system.addResource("Machine Learning", "Deep Learning Specialization by Andrew Ng.");
        system.addResource("Machine Learning", "Introduction to Statistical Learning.");

        system.addResource("Artificial Intelligence", "Artificial Intelligence: A Modern Approach by Russell.");
        system.addResource("Web Development", "The Complete Web Developer Bootcamp - Online Course");
        system.addResource("Web Development", "HTML & CSS: Design and Build Web Sites - Book");
        system.addResource("Web Development", "JavaScript: The Good Parts - Book");
        system.addResource("Web Development", "Front-End Web Development: HTML, CSS, JavaScript - Online Course");
        system.addResource("Web Development", "YouTube Web Development Tutorials - Video Series");
        system.addResource("Web Development", "Web Development Bootcamp - Udemy - Online Course");
        system.addResource("Web Development", "Learning Web Design - Book");
        system.addResource("Web Development", "Modern JavaScript from The Beginning - Online Course");
        system.addResource("Web Development", "Responsive Web Design Certification - freeCodeCamp - Online Course");
        system.addResource("Web Development", "The Road to React - Book");

        system.addResource("Database Management", "Database System Concepts by Silberschatz.");
        system.addResource("Software Engineering", "Software Engineering by Sommerville.");
        system.addResource("Mobile App Development", "Android Programming: The Big Nerd Ranch Guide.");
        system.addResource("Cyber Security", "Cybersecurity Essentials by Cisco.");
        system.addResource("Cloud Computing", "Cloud Computing: Concepts, Technology & Architecture.");
        system.addResource("DevOps", "The Phoenix Project: A Novel About IT, DevOps, and Helping Your Business Win.");

        System.out.println("Enter Student ID:");
        String studentId = scanner.nextLine();

        System.out.println("Enter number of assignments submitted (up to 10):");
        int numAssignments = Math.min(scanner.nextInt(), 10);
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < numAssignments; i++) {
            String submission = defaultSubmissions[i];
            double grade = gradeAssignment(submission);
            system.addGrade(studentId, grade);
            System.out.println("Graded Assignment " + (i + 1) + ": " + grade + "/10.0");
        }

        System.out.println("Enter first topic preference:");
        String topic1 = scanner.nextLine();
        System.out.println("Enter second topic preference:");
        String topic2 = scanner.nextLine();

        system.addPreference(studentId, topic1);
        system.addPreference(studentId, topic2);

        List<String> recommendedPaths = system.getRecommendedPath(studentId);
        System.out.println("Recommended Learning Paths:");
        for (String path : recommendedPaths) {
            System.out.println("Topic: " + path);
            List<String> topicResources = system.recommendResources(path);
            if (!topicResources.isEmpty()) {
                System.out.println("Recommended Resources: " + topicResources);
            }
        }

        double averageGrade = system.calculateAverage(studentId);
        System.out.println("Average Grade for " + studentId + ": " + averageGrade + "/10.0");

        System.out.println("Leave feedback for the course:");
        String feedback = scanner.nextLine();
        system.addFeedback(studentId, feedback);
        System.out.println("Feedback submitted!");

        System.out.println("Feedbacks:");
        System.out.println(system.getFeedbacks(studentId));

        system.updateEngagement(studentId, 85.0);
        system.displayDashboard(studentId);

        scanner.close();
    }
}
