import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Data implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FILENAME = "data.ser";

    // Lists to store user data
    private static List<String> teacherUserName = new ArrayList<>();
    private static List<String> teacherPasskey = new ArrayList<>();
    private static List<String> subject = new ArrayList<>();
    private static List<String> studentUserName = new ArrayList<>();
    private static List<String> studentPasskey = new ArrayList<>();
    private static List<String> teacherName = new ArrayList<>();
    private static List<String> studentName = new ArrayList<>();

    // Lists to store quiz questions and options
    private static List<List<List<Object>>> questionsAndOptions = new ArrayList<>();

    // Lists to store student's results
    private static List<List<String>> results = new ArrayList<>();

    // Load data from file
    static {
        loadData();
    }

    // Adding teacher's data
    public static synchronized void addTeacherData(String name, String username, String password, String Subject) {
        teacherUserName.add(username);
        teacherPasskey.add(password);
        subject.add(Subject);
        teacherName.add(name);
        saveData(); // Save data after modification
    }

    // Adding Student's data
    public static synchronized void addStudentData(String name, String username, String password) {
        studentUserName.add(username);
        studentPasskey.add(password);
        studentName.add(name);
        saveData();
    }

    // Getter methods for user data
    public static List<String> getTeacherName() {
        return Collections.unmodifiableList(teacherName);
    }

    public static List<String> getCourse() {
        return Collections.unmodifiableList(subject);
    }

    public static List<String> getTeacherUserName() {
        return Collections.unmodifiableList(teacherUserName);
    }

    public static List<String> getTeacherPasskey() {
        return Collections.unmodifiableList(teacherPasskey);
    }

    public static List<String> getStudentName() {
        return Collections.unmodifiableList(studentName);
    }

    public static List<String> getStudentUserName() {
        return Collections.unmodifiableList(studentUserName);
    }

    public static List<String> getStudentPasskey() {
        return Collections.unmodifiableList(studentPasskey);
    }

    // Methods to handle quiz questions and their respective options along with answer
    public static synchronized void addQuestionWithOptionsAndAnswer(int subjectIndex, String question, String option1, String option2, String option3, String option4, int correctOption) {
        List<List<Object>> subjectQuestionsAndOptions;
        while (questionsAndOptions.size() <= subjectIndex) {
            questionsAndOptions.add(new ArrayList<>());
        }
        subjectQuestionsAndOptions = questionsAndOptions.get(subjectIndex);

        List<Object> questionWithOptionsAndAnswer = new ArrayList<>();
        questionWithOptionsAndAnswer.add(question);
        questionWithOptionsAndAnswer.add(option1);
        questionWithOptionsAndAnswer.add(option2);
        questionWithOptionsAndAnswer.add(option3);
        questionWithOptionsAndAnswer.add(option4);
        questionWithOptionsAndAnswer.add(correctOption);

        subjectQuestionsAndOptions.add(questionWithOptionsAndAnswer);
        saveData();
    }

    public static List<List<Object>> getQuestionsAndOptions(int subjectIndex) {
        return Collections.unmodifiableList(questionsAndOptions.get(subjectIndex));
    }

    public static synchronized void addResults(int courseIndex, int studentIndex, String studentMarks) {
        while (results.size() <= courseIndex) {
            results.add(new ArrayList<>());
        }

        List<String> courseResults = results.get(courseIndex);

        while (courseResults.size() <= studentIndex) {
            courseResults.add("");
        }

        if (studentIndex < courseResults.size()) {
            courseResults.set(studentIndex, studentMarks);
        }

        saveData();
    }

    public static List<List<String>> getResults() {
        return Collections.unmodifiableList(results);
    }

    // Save data to file
    private static synchronized void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
            out.writeObject(teacherUserName);
            out.writeObject(teacherPasskey);
            out.writeObject(subject);
            out.writeObject(teacherName);
            out.writeObject(studentUserName);
            out.writeObject(studentPasskey);
            out.writeObject(studentName);
            out.writeObject(questionsAndOptions);
            out.writeObject(results);
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Load data from file
    @SuppressWarnings("unchecked")
    private static synchronized void loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILENAME))) {
            teacherUserName = (ArrayList<String>) in.readObject();
            teacherPasskey = (ArrayList<String>) in.readObject();
            subject = (ArrayList<String>) in.readObject();
            teacherName = (ArrayList<String>) in.readObject();
            studentUserName = (ArrayList<String>) in.readObject();
            studentPasskey = (ArrayList<String>) in.readObject();
            studentName = (ArrayList<String>) in.readObject();
            questionsAndOptions = (ArrayList<List<List<Object>>>) in.readObject();
            results = (ArrayList<List<String>>) in.readObject();
        } catch (FileNotFoundException e) {
            // File not found, create a new file
            System.out.println("File not found. Creating a new file.");
            saveData(); // Save empty data to create the file
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
