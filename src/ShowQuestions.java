import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ShowQuestions {
    private JFrame frame;
    private JPanel panel;
    private JButton nextButton;
    private JLabel questionLabel;
    private JRadioButton[] options;

    private int currentQuestionIndex;
    private int correctAnswers;
    private int totalQuestions;
    private int courseIndex;
    private List<List<Object>> subjectQuestionsAndOptions;
    private int studentIndex; // Added student index to identify the student

    public ShowQuestions(int subjectIndex, int studentIndex) {
        this.currentQuestionIndex = 0;
        this.correctAnswers = 0;
        this.courseIndex = subjectIndex;
        this.subjectQuestionsAndOptions = Data.getQuestionsAndOptions(subjectIndex);
        this.totalQuestions = subjectQuestionsAndOptions.size();
        this.studentIndex = studentIndex;
        createGUI();
    }

    private void createGUI() {
        frame = new JFrame("Quiz");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null); // Center the frame on the screen
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.jpg"));
        frame.setIconImage(icon.getImage());

        panel = new JPanel(new GridBagLayout());
        frame.add(panel);

        displayQuestion();
        displayOptions();
        createNextButton();

        frame.setVisible(true);
    }

    private void displayQuestion() {
    	if(subjectQuestionsAndOptions.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No quiz available.", "Information", JOptionPane.INFORMATION_MESSAGE);
            frame.dispose();
            SwingUtilities.invokeLater(() -> new Student());
            return;
    	}
        List<Object> currentQuestion = subjectQuestionsAndOptions.get(currentQuestionIndex);
        String questionText = (String) currentQuestion.get(0);
        questionLabel = new JLabel(questionText);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 10, 10, 10);
        panel.add(questionLabel, gbc);
    }

    private void displayOptions() {
        List<Object> currentQuestion = subjectQuestionsAndOptions.get(currentQuestionIndex);
        options = new JRadioButton[currentQuestion.size() - 2];
        ButtonGroup buttonGroup = new ButtonGroup();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 10, 5, 10);

        for (int i = 1; i < currentQuestion.size() - 1; i++) {
            String optionText = (String) currentQuestion.get(i);
            options[i - 1] = new JRadioButton(optionText);
            buttonGroup.add(options[i - 1]);
            gbc.gridy = i;
            panel.add(options[i - 1], gbc);
        }
    }

    private void createNextButton() {
        nextButton = new JButton("Next");
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processAnswer();
                if (currentQuestionIndex < totalQuestions - 1) {
                    currentQuestionIndex++;
                    panel.removeAll(); // Clear the panel
                    displayQuestion();
                    displayOptions();
                    createNextButton();
                    panel.revalidate();
                    panel.repaint();
                } else {
                    saveResult(); // Save the result when all questions are answered
                    showResult();
                }
            }
        });
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = options.length + 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 10, 10, 10);
        panel.add(nextButton, gbc);
    }

    private void processAnswer() {
        List<Object> currentQuestion = subjectQuestionsAndOptions.get(currentQuestionIndex);
        int correctOptionIndex = (int) currentQuestion.get(currentQuestion.size() - 1);
        if (options[correctOptionIndex - 1].isSelected()) {
            correctAnswers++;
        }
    }

    private void saveResult() {
        
        double percentage = ((double) correctAnswers / totalQuestions) * 100;
        String result = correctAnswers + "/" + totalQuestions + " (" + String.format("%.2f", percentage) + "%)";
        Data.addResults(courseIndex, studentIndex, result);
    }

    private void showResult() {
        double percentage = ((double) correctAnswers / totalQuestions) * 100;
        JOptionPane.showMessageDialog(frame, "You scored: " + correctAnswers + " out of " + totalQuestions +
                " (" + String.format("%.2f", percentage) + "%)");
        // Pass the result to another class if needed
        frame.dispose(); // Close the frame after displaying the result
        SwingUtilities.invokeLater(() -> new Student());
    }
}
