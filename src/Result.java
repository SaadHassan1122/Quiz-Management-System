import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.TableColumn;

public class Result {
    private JFrame frame;
    private JTable table;
    private JButton returnButton;
    private JScrollPane scrollPane;

    public Result() {
        createGUI();
    }

    private void createGUI() {
        // Ensure GUI updates are done on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            frame = new JFrame("Results");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.jpg"));
            frame.setIconImage(icon.getImage());
            frame.setLayout(new BorderLayout());

            createTable();
            createButton();

            frame.setVisible(true);
        });
    }

    private void createTable() {
        List<List<String>> results = Data.getResults();
        List<String> studentNames = Data.getStudentName();
        List<String> courseNames = Data.getCourse();

        if (results.isEmpty() || courseNames.isEmpty() || studentNames.isEmpty()) {
            // Handle empty data gracefully
            JOptionPane.showMessageDialog(frame, "No results available.", "Information", JOptionPane.INFORMATION_MESSAGE);
            frame.dispose();
            SwingUtilities.invokeLater(Teacher::new);
            return;
        }
        setColumnWidths(table);
        table.setRowHeight(24);

        // Determine the size of the table based on the number of students and courses
        int numRows = courseNames.size();
        int numCols = studentNames.size() + 1;

        // Create a 2D array to hold the data for the table
        String[][] data = new String[numRows][numCols];

        for (int i = 0; i < courseNames.size() && i < results.size(); i++) {
            data[i][0] = courseNames.get(i); 
        }

        // Fill in the first column with course names
        String[] columnNames = new String[numCols];

        // Set course name as the first column name
        columnNames[0] = "";

        // Set student names as column names
        for (int i = 0; i < studentNames.size(); i++) {
            columnNames[i + 1] = studentNames.get(i); 
        }

        // Fill in the table data with results
        for (int i = 0; i < courseNames.size() && i < results.size(); i++) {
            List<String> courseResults = results.get(i); 
            for (int j = 0; j < studentNames.size() && j < courseResults.size(); j++) {
                data[i][j + 1] = courseResults.get(j);
            }
            // Fill the remaining cells in the row with "Not attempted."
            for (int j = courseResults.size(); j < studentNames.size(); j++) {
                data[i][j + 1] = "Not attempted.";
            }
        }

        // Create JTable using the data and column names
        table = new JTable(data, columnNames);

        // Create JScrollPane and add table to it
        scrollPane = new JScrollPane(table);

        // Add JScrollPane to frame
        frame.add(scrollPane, BorderLayout.CENTER);
    }
    
    private void setColumnWidths(JTable table) {
        // Set the preferred, minimum, and maximum width for each column as needed
        TableColumn column;
        int[] columnWidths = {150, 100, 100, 100, 100}; // Example widths, adjust as needed

        for (int i = 0; i < columnWidths.length; i++) {
            column = table.getColumnModel().getColumn(i);
            column.setPreferredWidth(columnWidths[i]);
            column.setMinWidth(columnWidths[i]);
            column.setMaxWidth(columnWidths[i] * 2); // Set a maximum width if needed
        }
    }

    private void createButton() {
        returnButton = new JButton("Return");
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); // Dispose the current frame
                SwingUtilities.invokeLater(() -> new Teacher());
            }
        });

        frame.add(returnButton, BorderLayout.SOUTH);
    }
}
