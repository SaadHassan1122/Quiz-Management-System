import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Login {
    private JFrame frame;
    private JPanel panel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel usernameLabel, passwordLabel;
    private JRadioButton teacherRadioButton, studentRadioButton;
    private ButtonGroup userGroup;
    private JButton loginButton, registerButton;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login());
    }
    
    public Login() {
    	createAndShowGUI();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.jpg"));
        frame.setIconImage(icon.getImage());

        panel = new JPanel(new GridBagLayout());
        frame.add(panel);
        placeComponents(panel);

        frame.setVisible(true);
    }

    private void placeComponents(JPanel panel) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Username label
        usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(usernameLabel, gbc);

        // Username text field
        usernameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(usernameField, gbc);

        // Password label
        passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(passwordLabel, gbc);

        // Password text field
        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(passwordField, gbc);

        // Radio buttons
        teacherRadioButton = new JRadioButton("Teacher");
        studentRadioButton = new JRadioButton("Student");
        userGroup = new ButtonGroup();
        userGroup.add(teacherRadioButton);
        userGroup.add(studentRadioButton);

        teacherRadioButton.setSelected(true);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(teacherRadioButton, gbc);
        gbc.gridx = 1;
        panel.add(studentRadioButton, gbc);

        // Login button
        loginButton = new JButton("Login");
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        panel.add(loginButton, gbc);

        // Register button
        registerButton = new JButton("Register");
        gbc.gridx = 2;
        panel.add(registerButton, gbc);

        // Add action listeners
        loginButton.addActionListener(new LoginActionListener());
        registerButton.addActionListener(e -> {
            frame.dispose();
            new Register();
        });
    }

    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String userName = usernameField.getText();
            char[] password = passwordField.getPassword();

            if (teacherRadioButton.isSelected()) {
                if (isValidTeacher(userName, password)) {
                    JOptionPane.showMessageDialog(frame, "Login successful.");
                    frame.dispose();
                    int index = Data.getTeacherUserName().indexOf(userName);
                    new Teacher(index);
                } else {
                    showError();
                }
            } else if (studentRadioButton.isSelected()) {
                if (isValidStudent(userName, password)) {
                    JOptionPane.showMessageDialog(frame, "Login successful.");
                    int index = Data.getStudentUserName().indexOf(userName);
                    new Student(index);
                    frame.dispose();
                } else {
                    showError();
                }
            }

            // Clear password for security
            passwordField.setText("");
            frame.dispose();
        }

        private boolean isValidTeacher(String username, char[] password) {
            List<String> teacherUsernames = Data.getTeacherUserName();
            int index = teacherUsernames.indexOf(username);
            if (index >= 0) {
                String storedPassword = Data.getTeacherPasskey().get(index);
                return new String(password).equals(storedPassword);
            }
            return false;
        }

        private boolean isValidStudent(String username, char[] password) {
            List<String> studentUsernames = Data.getStudentUserName();
            int index = studentUsernames.indexOf(username);
            if (index >= 0) {
                String storedPassword = Data.getStudentPasskey().get(index);
                return new String(password).equals(storedPassword);
            }
            return false;
        }

        private void showError() {
            JOptionPane.showMessageDialog(frame, "Invalid Username or Password!");
            SwingUtilities.invokeLater(() -> new Login());
        }
    }
}
