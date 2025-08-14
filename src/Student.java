import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class Student extends Data {
    private JFrame frame;
    private JButton logoutButton;
    private JLabel studentNameLabel;
    private JPanel panel;
    private int studentIndex;
    private List<String> studentNames;
    private static List<String> subjects = new ArrayList<>();

    public Student(int index) {
        this.studentIndex = index;
        createGUI();
    }

    public Student() {
        createGUI();
    }

    private void createGUI() {
        studentNames = Data.getStudentName();
        subjects = Data.getCourse();

        frame = new JFrame("Student Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null); // Center the frame on the screen
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.jpg"));
        frame.setIconImage(icon.getImage());

        panel = new JPanel(new GridBagLayout());
        frame.add(panel);

        studentNameLabel = new JLabel(studentNames.get(studentIndex), SwingConstants.LEFT);
        studentNameLabel.setFont(new Font("Serif", Font.BOLD, 18));
        logoutButton = new JButton("Logout");

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.anchor = GridBagConstraints.FIRST_LINE_START;
        constraints.insets = new Insets(10, 10, 0, 0);
        panel.add(studentNameLabel, constraints);

        constraints.gridx = 4;
        constraints.gridy = 0;
        constraints.anchor = GridBagConstraints.FIRST_LINE_END;
        constraints.insets = new Insets(10, 0, 0, 10);
        panel.add(logoutButton, constraints);

        addSubjectButtons();
        
        frame.setVisible(true);
    }

    private void addSubjectButtons() {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 1; // Start from the row below the student name and logout button
        constraints.gridwidth = 4; // Span the entire width
        constraints.fill = GridBagConstraints.HORIZONTAL; // Expand horizontally
        constraints.insets = new Insets(10, 10, 0, 10);

        for (int i = 0; i < subjects.size(); i++) {
            JButton subjectButton = new JButton(subjects.get(i));
            constraints.gridy += 2; // Move to the next row for each subject button
            panel.add(subjectButton, constraints);

            final int subjectIndex = i; // Required to be final or effectively final to be accessed inside ActionListener
            subjectButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    frame.dispose();
                    new ShowQuestions(subjectIndex, studentIndex);
                }
            });
        }

        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                SwingUtilities.invokeLater(() -> new Login());
            }
        });
    }
}
