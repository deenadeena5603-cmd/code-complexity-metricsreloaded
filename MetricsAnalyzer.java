import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.file.Files;
import java.util.List;
import java.util.regex.*;

public class MetricsAnalyzer extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;

    public MetricsAnalyzer() {
        setTitle("Advanced Java Metrics Analyzer (Inspired by MetricsReloaded)");
        setSize(1200, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table headers including extended metrics
        tableModel = new DefaultTableModel(
                new String[]{
                        "File", "Classes", "Methods", "LOC", "Fields", "Cyclomatic",
                        "LCOM", "CBO", "CogC", "ev(G)", "iv(G)", "v(G)", "Smells"
                },
                0
        );

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Load button
        JButton loadButton = new JButton("Select Java File");
        loadButton.addActionListener(e -> chooseAndAnalyze());
        add(loadButton, BorderLayout.NORTH);
    }

    private void chooseAndAnalyze() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            analyzeFile(file);
        }
    }

    /**
     * Compute static complexity metrics for a list of Java source lines.
     */
    public static Object[] computeMetrics(String fileName, List<String> lines) {
        int loc = 0, classCount = 0, methodCount = 0, fieldCount = 0;
        int cyclomaticComplexity = 1;
        int cognitiveComplexity = 0;
        int essentialVars = 0;
        int independentVars = 0;
        int totalVars = 0;
        StringBuilder codeSmells = new StringBuilder();

        Pattern classPattern = Pattern.compile("\\bclass\\s+\\w+");
        Pattern methodPattern = Pattern.compile(
                "\\b(public|private|protected)?\\s+[\\w<>\\[\\]]+\\s+\\w+\\s*\\([^)]*\\)\\s*\\{?"
        );
        Pattern fieldPattern = Pattern.compile(
                "^[ \\t]*(private|public|protected)?[ \\t]+[\\w<>\\[\\]]+[ \\t]+\\w+\\s*(=|;)"
        );
        Pattern decisionPattern = Pattern.compile("\\b(if|for|while|case|catch|\\?)\\b");
        Pattern varPattern = Pattern.compile("\\b(int|double|String|float|boolean|char|long)\\b");

        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("//")
                    || trimmed.startsWith("/*") || trimmed.startsWith("*")) {
                continue;
            }
            loc++;

            if (classPattern.matcher(trimmed).find()) classCount++;
            if (methodPattern.matcher(trimmed).find()) methodCount++;
            if (fieldPattern.matcher(trimmed).find()) fieldCount++;

            Matcher matcher = decisionPattern.matcher(trimmed);
            while (matcher.find()) {
                cyclomaticComplexity++;
                cognitiveComplexity++;
            }

            Matcher varMatcher = varPattern.matcher(trimmed);
            while (varMatcher.find()) {
                totalVars++;
                if (trimmed.contains("=")) essentialVars++;
                if (trimmed.contains("final")) independentVars++;
            }

            if (trimmed.length() > 120) codeSmells.append("Long Line, ");
            if (trimmed.contains("== true") || trimmed.contains("== false")) {
                codeSmells.append("Unnecessary Boolean, ");
            }
        }

        String smellsStr = codeSmells.length() == 0
                ? "None"
                : codeSmells.substring(0, codeSmells.length() - 2);

        return new Object[]{
                fileName,
                classCount,
                methodCount,
                loc,
                fieldCount,
                cyclomaticComplexity,
                "TBD", // LCOM
                "TBD", // CBO
                cognitiveComplexity,
                essentialVars,
                independentVars,
                totalVars,
                smellsStr
        };
    }

    private void analyzeFile(File file) {
        try {
            List<String> lines = Files.readAllLines(file.toPath());
            tableModel.addRow(computeMetrics(file.getName(), lines));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to read file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MetricsAnalyzer gui = new MetricsAnalyzer();
            gui.setVisible(true);
        });
    }
}
