import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class QuizCreation extends Teacher{
    private JFrame frame;
    private JPanel panel;
    private JTextField optionText1, optionText2, optionText3, optionText4, correctOptionNum;
    private JTextArea questionText;
    private JLabel option1, option2, option3, option4, question, correctOption;
    private JButton nextButton, endButton;
    private int courseIndex = getIndex();
    

    public QuizCreation() {
        
        createGUI();
    }

    private void createGUI() {
        frame = new JFrame("Quiz Creation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.jpg"));
        frame.setIconImage(icon.getImage());
        panel = new JPanel(new GridBagLayout());
        frame.add(panel);

        createLabels();
        createTextArea();
        createTextFields();
        createButtons();

        frame.setVisible(true);
    }

    private void createLabels() {
        question = new JLabel("Question:");
        option1 = new JLabel("Option 1:");
        option2 = new JLabel("Option 2:");
        option3 = new JLabel("Option 3:");
        option4 = new JLabel("Option 4:");
        correctOption = new JLabel("Correct Option:");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(question, gbc);

        gbc.gridy = 1;
        panel.add(option1, gbc);

        gbc.gridy = 2;
        panel.add(option2, gbc);

        gbc.gridy = 3;
        panel.add(option3, gbc);

        gbc.gridy = 4;
        panel.add(option4, gbc);

        gbc.gridy = 5;
        panel.add(correctOption, gbc);
    }

    private void createTextArea() {
        questionText = new JTextArea(5, 30);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(new JScrollPane(questionText), gbc);
    }

    private void createTextFields() {
        optionText1 = new JTextField(20);
        optionText2 = new JTextField(20);
        optionText3 = new JTextField(20);
        optionText4 = new JTextField(20);
        correctOptionNum = new JTextField(20);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(optionText1, gbc);

        gbc.gridy = 2;
        panel.add(optionText2, gbc);

        gbc.gridy = 3;
        panel.add(optionText3, gbc);

        gbc.gridy = 4;
        panel.add(optionText4, gbc);

        gbc.gridy = 5;
        panel.add(correctOptionNum, gbc);
    }

    private void createButtons() {
        nextButton = new JButton("Next");
        endButton = new JButton("End");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(nextButton, gbc);

        gbc.gridx = 1;
        panel.add(endButton, gbc);

        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleNextButtonAction();
            }
        });

        endButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleEndButtonAction();
            }
        });
    }

    private void handleNextButtonAction() {
        try {
            String question = questionText.getText();
            String option1 = optionText1.getText();
            String option2 = optionText2.getText();
            String option3 = optionText3.getText();
            String option4 = optionText4.getText();
            String correctOption = correctOptionNum.getText();

            if (question.isEmpty() || option1.isEmpty() || option2.isEmpty() || option3.isEmpty() || option4.isEmpty() || correctOption.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int correctOptionIndex = Integer.parseInt(correctOption);
            if (correctOptionIndex < 1 || correctOptionIndex > 4) {
                JOptionPane.showMessageDialog(frame, "Correct option number must be between 1 and 4.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Data.addQuestionWithOptionsAndAnswer(courseIndex, question, option1, option2, option3, option4, correctOptionIndex);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid number for the correct option.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleEndButtonAction() {
        frame.dispose();
        SwingUtilities.invokeLater(() -> new Teacher());
    }

    private void clearFields() {
        questionText.setText("");
        optionText1.setText("");
        optionText2.setText("");
        optionText3.setText("");
        optionText4.setText("");
        correctOptionNum.setText("");
    }
}
