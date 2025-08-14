import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Teacher {
    // UI components
    private JFrame frame;
    private JButton quizCreationButton;
    private JButton resultCheckingButton;
    private JLabel teacherNameLabel;
    private JButton logoutButton;
    private int index;

    // Data members
    private List<String> teacherNames;
    
    public Teacher() {
    	this.teacherNames = Data.getTeacherName();
    	createGUI();
    }

    public Teacher(int index) {
        // Initialize data members
        this.index = index;
        this.teacherNames = Data.getTeacherName();

        // Ensure the index is valid
        if (index < 0 || index >= teacherNames.size()) {
            throw new IllegalArgumentException("Invalid teacher index.");
        }

        // Create the GUI
        createGUI();
    }

    private void createGUI() {
        // Create and set up the window
        frame = new JFrame("Teacher Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.jpg"));
        frame.setIconImage(icon.getImage());
        
        if (teacherNames == null) {
            // Handle the case where teacherNames is null
            JOptionPane.showMessageDialog(frame, "Teacher names not available.", "Error", JOptionPane.ERROR_MESSAGE);
            new Login();
        }

        // Create and set up the components
        teacherNameLabel = new JLabel("Welcome, " + teacherNames.get(index));
        teacherNameLabel.setFont(new Font("Serif", Font.BOLD, 18));

        quizCreationButton = new JButton("Create Quiz");
        resultCheckingButton = new JButton("Check Results");
        logoutButton = new JButton("Logout");

        // Set layout and add components
        frame.setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();

        // Add teacher name label to the top left corner
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.anchor = GridBagConstraints.FIRST_LINE_START;
        constraints.insets = new Insets(10, 10, 0, 0);
        frame.add(teacherNameLabel, constraints);

        // Add logout button to the top right corner
        constraints.gridx = 1;
        constraints.anchor = GridBagConstraints.FIRST_LINE_END;
        constraints.insets = new Insets(10, 0, 0, 10);
        frame.add(logoutButton, constraints);

        // Add quiz creation and result checking buttons to the center
        constraints.gridx = 0;
        constraints.gridy = 1;
        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(20, 10, 10, 10);
        frame.add(quizCreationButton, constraints);

        constraints.gridx = 1;
        frame.add(resultCheckingButton, constraints);

        // Add action listeners for the buttons
        logoutButton.addActionListener(new LogoutActionListener());
        quizCreationButton.addActionListener(new QuizCreationActionListener());
        resultCheckingButton.addActionListener(new ResultCheckingActionListener());

        // Display the window
        frame.pack();
        frame.setVisible(true);
    }

    // Action listener for logout button
    private class LogoutActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // Handle logout action
            frame.dispose();
            SwingUtilities.invokeLater(Login::new);
        }
    }

    // Action listener for quiz creation button
    private class QuizCreationActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // Handle quiz creation action
            frame.dispose();
            SwingUtilities.invokeLater(() -> new QuizCreation());
        }
    }

    // Action listener for result checking button
    private class ResultCheckingActionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            // Handle result checking action
            frame.dispose();
            SwingUtilities.invokeLater(Result::new);
        }
    }
    
    public int getIndex() {
    	return index;
    }
}
