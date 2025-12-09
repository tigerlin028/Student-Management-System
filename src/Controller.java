import java.util.HashMap;
import java.util.Scanner;

import files.FileInfoReader;
import roles.*;
import courses.Course;

/**
 * The main controller class that runs the student management system.
 */
public class Controller {

    private static Scanner scanner = new Scanner(System.in);

    private static HashMap<String, Student> students;
    private static HashMap<String, Professor> professors;
    private static HashMap<String, Admin> admins;
    private static HashMap<String, Course> courses;

    public static void main(String[] args) {

        System.out.println("===== Student Management System =====");

        // Load files
        FileInfoReader loader = new FileInfoReader();
        loader.loadAllFiles();

        students = loader.getStudents();
        professors = loader.getProfessors();
        admins = loader.getAdmins();
        courses = loader.getCourses();

        // Main menu loop
        mainMenu();
    }

    /**
     * Displays the main menu: student / professor / admin / quit
     */
    private static void mainMenu() {
        while (true) {
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Student Login");
            System.out.println("2. Professor Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Quit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    studentLogin();
                    break;
                case "2":
                    professorLogin();
                    break;
                case "3":
                    adminLogin();
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid input.");
            }
        }
    }

	/**
	 * Handles student login.
	 */
	private static void studentLogin() {
	    System.out.print("Enter student username: ");
	    String username = scanner.nextLine();
	
	    System.out.print("Enter password: ");
	    String password = scanner.nextLine();
	
	    // Find student by username
	    Student logged = null;
	    for (Student s : students.values()) {
	        if (s.getUsername().equals(username) && s.getPassword().equals(password)) {
	            logged = s;
	            break;
	        }
	    }
	
	    if (logged == null) {
	        System.out.println("Invalid username or password.");
	        return;
	    }
	
	    System.out.println("\nWelcome, " + logged.getName() + "!");
	    studentMenu(logged);
	}

	/**
	 * Student menu after successful login.
	 */
	private static void studentMenu(Student s) {

	    while (true) {
	        System.out.println("\n===== Student Menu =====");
	        System.out.println("1. View all courses");
	        System.out.println("2. Add a course");
	        System.out.println("3. View enrolled courses");
	        System.out.println("4. Drop a course");
	        System.out.println("5. View grades");
	        System.out.println("6. Return to main menu");
	        System.out.print("Enter choice: ");

	        String choice = scanner.nextLine();

	        switch (choice) {
		        case "1":
		            viewAllCourses();
		            break;
		        case "2":
		            addCourseForStudent(s);
		            break;
		        case "3":
		            viewEnrolledCoursesForStudent(s);
		            break;
		        case "4":
		            dropCourseForStudent(s);
		            break;
		        case "5":
		            viewGradesForStudent(s);
		            break;
		        case "6":
		            return;
		        default:
		            System.out.println("Invalid input.");
		    }
	    }
	}
	
	/**
	 * Prints all courses in the system.
	 */
	private static void viewAllCourses() {
	    System.out.println("\n===== All Courses =====");

	    for (Course c : courses.values()) {
	        System.out.println(c);
	    }
	}

	/**
	 * Student continuously adds courses until they type 'q'.
	 */
	private static void addCourseForStudent(Student s) {
	    while (true) {
	        System.out.println("Please select the course ID you want to add to your list, eg. 'CIT590'.");
	        System.out.println("Or enter 'q' to return to the previous menu.");

	        String id = scanner.nextLine().trim();

	        if (id.equalsIgnoreCase("q")) {
	            return;  // go back to student menu
	        }

	        // Check existence
	        if (!courses.containsKey(id)) {
	            System.out.println("The course you selected does not exist.");
	            continue;
	        }

	        Course courseToAdd = courses.get(id);

	        // Already in list
	        if (s.hasCourse(id)) {
	            System.out.println("The course you selected is already in your list");
	            continue;
	        }

	        // Time conflict
	        boolean conflict = false;
	        for (Course c : s.getEnrolledCourses()) {
	            if (c.hasTimeConflict(courseToAdd)) {
	                System.out.println("The course time conflicts with " + c.getCourseId());
	                conflict = true;
	                break;
	            }
	        }
	        if (conflict) continue;

	        // Capacity
	        if (courseToAdd.getEnrolledStudents().size() >= courseToAdd.getCapacity()) {
	            System.out.println("Course is full.");
	            continue;
	        }

	        // Add course
	        s.addCourse(courseToAdd);
	        courseToAdd.addStudent(s);

	        System.out.println("Course added successfully");
	    }
	}
	
	/**
	 * Prints all courses currently enrolled by the student.
	 */
	private static void viewEnrolledCoursesForStudent(Student s) {
	    System.out.println("\n===== Your Enrolled Courses =====");

	    if (s.getEnrolledCourses().isEmpty()) {
	        System.out.println("You are not enrolled in any courses.");
	        return;
	    }

	    for (Course c : s.getEnrolledCourses()) {
	        System.out.println(c);
	    }
	}
	
	/**
	 * Student continuously drops courses until they type 'q'.
	 */
	private static void dropCourseForStudent(Student s) {

	    while (true) {
	        System.out.println("\nThe courses in your list:");
	        for (Course c : s.getEnrolledCourses()) {
	            System.out.println(c);
	        }

	        System.out.println("\nPlease enter the ID of the course which you want to drop, eg. 'CIT591'.");
	        System.out.println("Or enter 'q' to return to the previous menu");

	        String id = scanner.nextLine().trim();

	        if (id.equalsIgnoreCase("q")) {
	            return;   // return to student menu
	        }

	        // Not in schedule
	        if (!s.hasCourse(id)) {
	            System.out.println("The course isn't in your schedule.");
	            continue;
	        }

	        Course courseToDrop = courses.get(id);

	        // Drop
	        s.dropCourse(courseToDrop);
	        courseToDrop.removeStudent(s);

	        System.out.println("Course dropped successfully");
	    }
	}
	
	/**
	 * Prints all grades for the student.
	 */
	private static void viewGradesForStudent(Student s) {
	    System.out.println("\n===== Your Grades =====");

	    if (s.getGrades().isEmpty()) {
	        System.out.println("No grades available.");
	        return;
	    }

	    s.getGrades().forEach((course, grade) -> {
	        System.out.println(course + ": " + grade);
	    });
	}

	/**
	 * Handles professor login.
	 */
	private static void professorLogin() {
	    System.out.print("Enter professor username: ");
	    String username = scanner.nextLine();

	    System.out.print("Enter password: ");
	    String password = scanner.nextLine();

	    Professor logged = null;
	    for (Professor p : professors.values()) {
	        if (p.getUsername().equals(username) && p.getPassword().equals(password)) {
	            logged = p;
	            break;
	        }
	    }

	    if (logged == null) {
	        System.out.println("Invalid username or password.");
	        return;
	    }

	    System.out.println("\nWelcome, Professor " + logged.getName() + "!");
	    professorMenu(logged);
	}
	
	/**
	 * Professor menu after successful login.
	 */
	private static void professorMenu(Professor p) {

	    while (true) {
	        System.out.println("\n===== Professor Menu =====");
	        System.out.println("1. View my courses");
	        System.out.println("2. View students in a course");
	        System.out.println("3. Return to main menu");
	        System.out.print("Enter choice: ");

	        String choice = scanner.nextLine();

	        switch (choice) {
	            case "1":
	                viewProfessorCourses(p);
	                break;
	            case "2":
	                viewStudentsInCourse(p);
	                break;
	            case "3":
	                return;
	            default:
	                System.out.println("Invalid input.");
	        }
	    }
	}

	/**
	 * Prints all courses taught by a professor.
	 */
	private static void viewProfessorCourses(Professor p) {
	    System.out.println("\n===== Courses You Teach =====");

	    if (p.getCoursesTaught().isEmpty()) {
	        System.out.println("You are not teaching any courses.");
	        return;
	    }

	    for (Course c : p.getCoursesTaught()) {
	        System.out.println(c);
	    }
	}

	/**
	 * Allows professor to view student list for one of their courses.
	 */
	private static void viewStudentsInCourse(Professor p) {
	    System.out.print("Enter course ID: ");
	    String id = scanner.nextLine().trim();

	    // Check if professor teaches this course
	    Course target = null;
	    for (Course c : p.getCoursesTaught()) {
	        if (c.getCourseId().equals(id)) {
	            target = c;
	            break;
	        }
	    }

	    if (target == null) {
	        System.out.println("You do not teach this course.");
	        return;
	    }

	    System.out.println("\n===== Students in " + id + " =====");

	    if (target.getEnrolledStudents().isEmpty()) {
	        System.out.println("No students enrolled.");
	        return;
	    }

	    for (Student s : target.getEnrolledStudents()) {
	        System.out.println(s.getId() + " - " + s.getName());
	    }
	}

	/**
	 * Handles admin login.
	 */
	private static void adminLogin() {
	    System.out.print("Enter admin username: ");
	    String username = scanner.nextLine();

	    System.out.print("Enter password: ");
	    String password = scanner.nextLine();

	    Admin logged = null;
	    for (Admin a : admins.values()) {
	        if (a.getUsername().equals(username) && a.getPassword().equals(password)) {
	            logged = a;
	            break;
	        }
	    }

	    if (logged == null) {
	        System.out.println("Invalid username or password.");
	        return;
	    }

	    System.out.println("\nWelcome, Admin " + logged.getName() + "!");
	    adminMenu(logged);
	}

	/**
	 * Admin menu with full system control.
	 */
	private static void adminMenu(Admin a) {

	    while (true) {
	        System.out.println("\n===== Admin Menu =====");
	        System.out.println("1. View all courses");
	        System.out.println("2. Add a course");
	        System.out.println("3. Delete a course");	        
	        System.out.println("4. Add a professor");
	        System.out.println("5. Delete a professor");
	        System.out.println("6. Add a student");
	        System.out.println("7. Delete a student");

	        System.out.println("8. Return to main menu");
	        System.out.print("Enter choice: ");

	        String choice = scanner.nextLine();

	        switch (choice) {
	            case "1":
	                viewAllCourses();
	                break;
	            case "2":
	                adminAddCourse();
	                break;
	            case "3":
	                adminDeleteCourse();
	                break;	            
	            case "4":
	                adminAddProfessor();
	                break;
	            case "5":
	                adminDeleteProfessor();
	                break;
	            case "6":
	                adminAddStudent();
	                break;
	            case "7":
	                adminDeleteStudent();
	                break;
	            case "8":
	                return;
	            default:
	                System.out.println("Invalid input.");
	        }
	    }
	}

	/**
	 * Admin adds a new course with auto-creation of missing professor.
	 */
	private static void adminAddCourse() {

		String id;

		while (true) {
		    System.out.print("Please enter the course ID, or type 'q' to end.\n");
		    id = scanner.nextLine().trim();

		    if (id.equalsIgnoreCase("q")) {
		        return;  // quit adding course
		    }

		    if (courses.containsKey(id)) {
		        System.out.println("The course already exist");
		    } else {
		        break;  // valid ID
		    }
		}

	    System.out.print("Enter course name: ");
	    String name = scanner.nextLine().trim();

	    System.out.print("Enter course start time (HH:MM): ");
	    String start = scanner.nextLine().trim();

	    System.out.print("Enter course end time (HH:MM): ");
	    String end = scanner.nextLine().trim();

	    System.out.print("Enter course date (e.g., 'MW'): ");
	    String days = scanner.nextLine().trim();

	    System.out.print("Enter course capacity: ");
	    int capacity = Integer.parseInt(scanner.nextLine().trim());

	    System.out.print("Enter the course lecturer's ID: ");
	    String lecturerId = scanner.nextLine().trim();

	    // 1. Check lecturer existence
	    Professor prof = professors.get(lecturerId);

	    if (prof == null) {
	        System.out.println("The professor isn't in the system, please add this professor first");

	        // Auto inline professor creation
	        prof = adminAddProfessorInline();
	        if (prof == null) {
	            System.out.println("Professor creation aborted. Course will not be added.");
	            return;
	        }
	    }

	    // 2. Create course object
	    Course newCourse = new Course(id, name, prof.getName(), days, start, end, capacity);

	    // 3. Time conflict check
	    for (Course c : prof.getCoursesTaught()) {
	        if (c.hasTimeConflict(newCourse)) {
	            System.out.println("Time conflict with professor's existing course: " + c.getCourseId());
	            return;
	        }
	    }

	    // 4. Add course
	    courses.put(id, newCourse);
	    prof.addCourse(newCourse);

	    System.out.println("Successfully added the course: " + newCourse);
	}

	/**
	 * Creates a professor inline when adding a course.
	 * Returns the created Professor object or null if aborted.
	 */
	private static Professor adminAddProfessorInline() {

	    System.out.print("Please enter the professor's ID, or type 'q' to quit: ");
	    String id = scanner.nextLine().trim();
	    if (id.equalsIgnoreCase("q")) return null;

	    if (professors.containsKey(id)) {
	        System.out.println("Professor ID already exists.");
	        return professors.get(id);
	    }

	    System.out.print("Please enter professor's name, or type 'q' to end: ");
	    String name = scanner.nextLine().trim();
	    if (name.equalsIgnoreCase("q")) return null;

	    System.out.print("Please enter a username: ");
	    String username = scanner.nextLine().trim();

	    // Username duplication check
	    for (Professor p : professors.values()) {
	        if (p.getUsername().equals(username)) {
	            System.out.println("Username already taken.");
	            return null;
	        }
	    }

	    System.out.print("Please enter a password: ");
	    String password = scanner.nextLine().trim();

	    Professor newProf = new Professor(id, name, username, password);
	    professors.put(id, newProf);

	    System.out.println("Successfully added the new professor: " + id + " " + name);

	    return newProf;
	}

	/**
	 * Admin deletes courses.
	 */
	private static void adminDeleteCourse() {

	    while (true) {
	        System.out.print("Enter course ID to delete, or type 'q' to quit: ");
	        String id = scanner.nextLine().trim();

	        // quit to admin menu
	        if (id.equalsIgnoreCase("q")) {
	            return;
	        }

	        if (!courses.containsKey(id)) {
	            System.out.println("Course does not exist.");
	            continue;
	        }

	        Course target = courses.get(id);

	        // 1. Remove from professor's list
	        for (Professor p : professors.values()) {
	            p.getCoursesTaught().remove(target);
	        }

	        // 2. Remove from all students
	        for (Student s : students.values()) {
	            if (s.hasCourse(id)) {
	                s.dropCourse(target);
	            }
	        }

	        // 3. Remove from course map
	        courses.remove(id);

	        System.out.println("Course deleted successfully.");
	    }
	}

	/**
	 * Admin adds a new student (PDF-compliant behavior).
	 */
	private static void adminAddStudent() {

	    String id;

	    // 1. ID loop
	    while (true) {
	        System.out.print("Please enter the student's ID, or type 'q' to quit\n");
	        id = scanner.nextLine().trim();

	        if (id.equalsIgnoreCase("q")) {
	            return;
	        }

	        if (students.containsKey(id)) {
	            System.out.println("The ID already exists");
	        } else {
	            break;
	        }
	    }

	    // 2. Name
	    System.out.print("Please enter student's name, or type'q' to end\n");
	    String name = scanner.nextLine().trim();
	    if (name.equalsIgnoreCase("q")) return;

	    // 3. Username loop
	    String username;
	    while (true) {
	        System.out.print("Please enter a username\n");
	        username = scanner.nextLine().trim();

	        boolean exists = false;
	        for (Student stu : students.values()) {
	            if (stu.getUsername().equals(username)) {
	                exists = true;
	                break;
	            }
	        }

	        if (exists) {
	            System.out.println("The username you entered is not available.");
	        } else {
	            break;
	        }
	    }

	    // 4. Password
	    System.out.print("Please enter a password\n");
	    String password = scanner.nextLine().trim();

	    // 5. Create student object
	    Student newStudent = new Student(id, name, username, password);

	    // 6. Add historical courses & grades
	    while (true) {
	        System.out.println("Please enter ID of a course which this student already took, one in a time");
	        System.out.println("Type 'q' to quit, type 'n' to stop adding.");

	        String cid = scanner.nextLine().trim();

	        if (cid.equalsIgnoreCase("q")) return;   // quit whole add student
	        if (cid.equalsIgnoreCase("n")) break;    // stop adding courses

	        if (!courses.containsKey(cid)) {
	            System.out.println("Course does not exist.");
	            continue;
	        }

	        System.out.print("Please enter the grade, eg, 'A'\n");
	        String grade = scanner.nextLine().trim();

	        // store: key=courseID, value=grade
	        newStudent.getGrades().put(cid, grade);
	    }

	    // 7. Save student
	    students.put(id, newStudent);

	    System.out.println("Successfully added the new student: " + id + " " + name);
	}

	/**
	 * Admin deletes students.
	 */
	private static void adminDeleteStudent() {

	    while (true) {
	        System.out.print("Please enter the student ID to delete, or type 'q' to quit: ");
	        String id = scanner.nextLine().trim();

	        if (id.equalsIgnoreCase("q")) {
	            return;
	        }

	        if (!students.containsKey(id)) {
	            System.out.println("The student does not exist.");
	            continue;
	        }

	        Student stu = students.get(id);

	        // Remove from all courses
	        for (Course c : courses.values()) {
	            if (stu.hasCourse(c.getCourseId())) {
	                c.removeStudent(stu);
	            }
	        }

	        // Remove from system
	        students.remove(id);

	        System.out.println("Student deleted successfully.");
	    }
	}

	/**
	 * Admin adds a new professor
	 */
	private static void adminAddProfessor() {

	    String id;

	    // 1. Loop until ID is valid
	    while (true) {
	        System.out.print("Enter professor ID, or type 'q' to quit: ");
	        id = scanner.nextLine().trim();

	        if (id.equalsIgnoreCase("q")) {
	            return;   // user quits
	        }

	        if (professors.containsKey(id)) {
	            System.out.println("The ID already exists");
	        } else {
	            break;  // valid ID
	        }
	    }

	    // 2. Get name
	    System.out.print("Enter professor's name, or type 'q' to quit: ");
	    String name = scanner.nextLine().trim();
	    if (name.equalsIgnoreCase("q")) return;

	    // 3. Loop until username is valid
	    String username;
	    while (true) {
	        System.out.print("Enter a username: ");
	        username = scanner.nextLine().trim();

	        boolean exists = false;
	        for (Professor p : professors.values()) {
	            if (p.getUsername().equals(username)) {
	                exists = true;
	                break;
	            }
	        }

	        if (exists) {
	            System.out.println("The username you entered is not available.");
	        } else {
	            break;
	        }
	    }

	    // 4. Password
	    System.out.print("Enter a password: ");
	    String password = scanner.nextLine().trim();

	    // 5. Add professor
	    Professor newProf = new Professor(id, name, username, password);
	    professors.put(id, newProf);

	    System.out.println("Successfully added the new professor: " + id + " " + name);
	}


	/**
	 * Admin deletes professors.
	 */
	private static void adminDeleteProfessor() {

	    while (true) {
	        System.out.print("Please enter the professor ID to delete, or type 'q' to quit: ");
	        String id = scanner.nextLine().trim();

	        if (id.equalsIgnoreCase("q")) {
	            return;
	        }

	        if (!professors.containsKey(id)) {
	            System.out.println("The professor does not exist.");
	            continue;
	        }

	        Professor prof = professors.get(id);

	        // Check if professor teaches any course
	        if (!prof.getCoursesTaught().isEmpty()) {
	            System.out.println("This professor is still teaching courses and cannot be deleted.");
	            continue;
	        }

	        // Remove from system
	        professors.remove(id);

	        System.out.println("Professor deleted successfully.");
	    }
	}

}
