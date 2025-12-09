package files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

import courses.Course;
import roles.Admin;
import roles.Professor;
import roles.Student;

/**
 * Reads and parses all data files required for the student management system.
 * Loads students, professors, admins, and courses into memory.
 */
public class FileInfoReader {

    private HashMap<String, Student> students;
    private HashMap<String, Professor> professors;
    private HashMap<String, Admin> admins;
    private HashMap<String, Course> courses;

    /**
     * Constructs a FileInfoReader and loads all data from text files.
     */
    public FileInfoReader() {
        students = new HashMap<>();
        professors = new HashMap<>();
        admins = new HashMap<>();
        courses = new HashMap<>();
    }

    /**
     * Loads all files in correct dependency order:
     * 1. professors
     * 2. admins
     * 3. courses
     * 4. students
     */
    public void loadAllFiles() {
        loadProfessors("profInfo.txt");
        loadAdmins("adminInfo.txt");
        loadCourses("courseInfo.txt");
        loadStudents("studentInfo.txt");
    }

    // ==================== 1. Load Professors ====================

    private void loadProfessors(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                // Format: name; id; username; password
                String[] parts = line.split(";");
                String name = parts[0].trim();
                String id = parts[1].trim();
                String username = parts[2].trim();
                String password = parts[3].trim();

                Professor p = new Professor(id, name, username, password);
                professors.put(id, p);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ==================== 2. Load Admins ====================

    private void loadAdmins(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                // Format: id; name; username; password
                String[] parts = line.split(";");
                String id = parts[0].trim();
                String name = parts[1].trim();
                String username = parts[2].trim();
                String password = parts[3].trim();

                Admin a = new Admin(id, name, username, password);
                admins.put(id, a);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ==================== 3. Load Courses ====================

    private void loadCourses(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                // Format: id; name; lecturer; days; start; end; capacity
                String[] parts = line.split(";");

                String id = parts[0].trim();
                String name = parts[1].trim();
                String lecturer = parts[2].trim();
                String days = parts[3].trim();
                String start = parts[4].trim();
                String end = parts[5].trim();
                int capacity = Integer.parseInt(parts[6].trim());

                // Create course
                Course c = new Course(id, name, lecturer, days, start, end, capacity);
                courses.put(id, c);

                // Match lecturer -> professor
                for (Professor p : professors.values()) {
                    if (p.getName().equalsIgnoreCase(lecturer)) {
                        p.addCourse(c);
                        break;
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ==================== 4. Load Students ====================

    private void loadStudents(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                // Format: id; name; username; password; course: grade, ...
                String[] parts = line.split(";");

                String id = parts[0].trim();
                String name = parts[1].trim();
                String username = parts[2].trim();
                String password = parts[3].trim();

                Student s = new Student(id, name, username, password);

                // Parse grades if exist
                if (parts.length > 4) {
                    String[] gradePairs = parts[4].split(",");

                    for (String gp : gradePairs) {
                        gp = gp.trim();
                        if (gp.contains(":")) {
                            String[] kv = gp.split(":");
                            String courseId = kv[0].trim();
                            String grade = kv[1].trim();
                            s.addGrade(courseId, grade);
                        }
                    }
                }

                students.put(id, s);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ==================== Getters ====================

    public HashMap<String, Student> getStudents() {
        return students;
    }

    public HashMap<String, Professor> getProfessors() {
        return professors;
    }

    public HashMap<String, Admin> getAdmins() {
        return admins;
    }

    public HashMap<String, Course> getCourses() {
        return courses;
    }
}
