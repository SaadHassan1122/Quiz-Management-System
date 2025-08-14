import javax.swing.*;
import java.awt.*;

public class Register {
    private JFrame frame;
    private JPanel panel;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JComboBox<String> userTypeDropdown;
    private JLabel nameLabel, usernameLabel, courseLabel, passwordLabel, confirmPasswordLabel;
    private JTextField nameField, usernameField, courseField;

    public Register() {
        createGUI();
    }

    private void createGUI() {
        frame = new JFrame("Registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.jpg"));
        frame.setIconImage(icon.getImage());
        panel = new JPanel(new GridBagLayout());
        frame.add(panel);

        createLabels();
        createTextFields();
        createPasswordFields();
        createUserTypeDropdown();
        createRegisterButton();

        frame.setVisible(true);
    }

    private void createLabels() {
        nameLabel = new JLabel("Name:");
        usernameLabel = new JLabel("Username:");
        courseLabel = new JLabel("Course:");
        passwordLabel = new JLabel("Password:");
        confirmPasswordLabel = new JLabel("Confirm Password:");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(nameLabel, gbc);

        gbc.gridy++;
        panel.add(usernameLabel, gbc);

        gbc.gridy++;
        panel.add(courseLabel, gbc);

        gbc.gridy++;
        panel.add(passwordLabel, gbc);

        gbc.gridy++;
        panel.add(confirmPasswordLabel, gbc);
    }

    private void createTextFields() {
        nameField = new JTextField(20);
        usernameField = new JTextField(20);
        courseField = new JTextField(20);
        courseField.setEnabled(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        panel.add(nameField, gbc);
        gbc.gridy++;
        panel.add(usernameField, gbc);
        gbc.gridy++;
        panel.add(courseField, gbc);
    }

    private void createPasswordFields() {
        passwordField = new JPasswordField(20);
        confirmPasswordField = new JPasswordField(20);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridy = 3;
        panel.add(passwordField, gbc);

        gbc.gridy++;
        panel.add(confirmPasswordField, gbc);
    }

    private void createUserTypeDropdown() {
        String[] options = {"Student", "Teacher"};
        userTypeDropdown = new JComboBox<>(options);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);

        panel.add(userTypeDropdown, gbc);

        userTypeDropdown.addItemListener(e -> {
            if (userTypeDropdown.getSelectedItem().equals("Teacher")) {
                courseField.setEnabled(true);
            } else {
                courseField.setEnabled(false);
            }
        });
    }

    private void createRegisterButton() {
        JButton registerButton = new JButton("Register");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);

        panel.add(registerButton, gbc);

        registerButton.addActionListener(e -> registerUser());
    }

    private void registerUser() {
        String name = nameField.getText();
        String username = usernameField.getText();
        char[] password = passwordField.getPassword();
        char[] confirmPassword = confirmPasswordField.getPassword();
        String userType = (String) userTypeDropdown.getSelectedItem();

        if (name.isEmpty() || username.isEmpty() || password.length == 0 || confirmPassword.length == 0) {
            JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
            return;
        }

        if (Data.getTeacherUserName().contains(username) || Data.getStudentUserName().contains(username)) {
            int option = JOptionPane.showConfirmDialog(frame, "Username already exists.", "Username Exists", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                usernameField.setText("");
                return;
            }
            return;
        }

        if (!new String(password).equals(new String(confirmPassword))) {
            JOptionPane.showMessageDialog(frame, "Passwords do not match. Please try again.");
            return;
        }

        if (userType.equals("Teacher")) {
            String course = courseField.getText();
            if (course.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in the course field for teachers.");
                return;
            }
            Data.addTeacherData(name, username, new String(password), course);
        } else {
            Data.addStudentData(name, username, new String(password));
        }

        frame.dispose();
        SwingUtilities.invokeLater(() -> new Login());
    }
}
