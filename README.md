# Student Management System  
A menu-driven Java application for managing students, professors, administrators, and course enrollments.  
Built for an academic assignment at the University of Pennsylvania.

---

## 📚 Overview

The system supports **three different user roles**, each with distinct functionality:

---

### 👨‍🎓 Student Features
- View all available courses  
- Add a course  
  - Detects time conflicts  
  - Checks course capacity  
  - Prevents duplicate enrollment  
- Drop a course  
- View enrolled courses  
- View past grades  

---

### 👨‍🏫 Professor Features
- View all courses that the professor teaches  
- View the list of students enrolled in a specific course  

---

### 🛠️ Admin Features
- Add / delete courses  
- Add / delete students  
- Add / delete professors  
- Prevent adding a course with an existing ID  
- Prevent assigning courses that conflict with a professor’s schedule  
- Prevent deleting a professor who is still teaching  
- Inline professor creation when adding a course  
- Manage the entire system through a looping admin menu  

---

## 📁 Project Structure
StudentManagementSystem/
│
├── src/
│ ├── Controller.java # Main controller + program logic
│ │
│ ├── roles/
│ │ ├── User.java
│ │ ├── Student.java
│ │ ├── Professor.java
│ │ └── Admin.java
│ │
│ ├── courses/
│ │ └── Course.java # Course model + schedule + conflict detection
│ │
│ ├── files/
│ │ └── FileInfoReader.java # Loads professors/admins/courses/students from text files
│ │
│ └── tests/
│ ├── StudentTest.java
│ ├── CourseTest.java
│ └── ProfessorTest.java
│
├── adminInfo.txt
├── courseInfo.txt
├── profInfo.txt
└── studentInfo.txt


---

## ▶️ How to Run

### ✔️ Using Eclipse
1. Import the folder as a Java project  
2. Ensure `JUnit 5` is installed (for running tests)  
3. Open `Controller.java`  
4. Run → `Run As` → `Java Application`  
5. Follow the menu prompts

---

## 🧪 Unit Testing (JUnit 5)

This project includes **full JUnit test coverage** for all public methods except:
- File I/O methods  
- Simple getters and setters  

### Included Test Files
- `StudentTest.java`
- `CourseTest.java`
- `ProfessorTest.java`

### Run Tests in Eclipse
Right-click /tests folder → Run As → JUnit Test

---


---

## 🔧 Key Features & Design Notes

- Pure Java implementation (no external frameworks)  
- Uses `HashMap<String, ...>` to store entities  
- Clean separation of roles (Student / Professor / Admin)  
- Bi-directional relationships maintained:
  - Students ↔ Courses  
  - Professors ↔ Courses  
- Time conflict detection implemented in `Course.hasTimeConflict()`  
- Admin menus follow assignment requirements (loop until user quits)

---

## 🚀 Possible Future Enhancements

- Persisting edited data back into files  
- GPA calculation  
- Improved CLI formatting / colors  
- Switch to JSON or database storage  
- JavaFX GUI front-end  
- Exporting course rosters  

---

## 📜 License
This project is for academic and educational purposes only.  
Feel free to fork or modify as needed.

---

### 🎉 Thank you for checking out this project!
