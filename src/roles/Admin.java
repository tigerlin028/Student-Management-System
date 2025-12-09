package roles;

/**
 * Represents an administrator in the student management system.
 * Admins can add/delete/edit/view courses, students, and professors.
 */
public class Admin extends User {

    /**
     * Constructs a new Admin object.
     *
     * @param id       admin ID
     * @param name     admin name
     * @param username login username
     * @param password login password
     */
    public Admin(String id, String name, String username, String password) {
        super(id, name, username, password);
    }

    @Override
    public String toString() {
        return "Admin: " + name + " (ID: " + id + ")";
    }
}
