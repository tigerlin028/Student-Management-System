package roles;

/**
 * The abstract base class representing a user in the student management system.
 * This class stores basic authentication and identity information shared by
 * Student, Professor, and Admin.
 */
public abstract class User {

    /** Unique ID of the user (student ID / professor ID / admin ID). */
    protected String id;

    /** Full name of the user. */
    protected String name;

    /** Username used to log in. */
    protected String username;

    /** Password used to log in. */
    protected String password;

    /**
     * Constructs a new User object.
     *
     * @param id       the user ID
     * @param name     the user's name
     * @param username the login username
     * @param password the login password
     */
    public User(String id, String name, String username, String password) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    /** @return the user's ID */
    public String getId() {
        return id;
    }

    /** @return the user's name */
    public String getName() {
        return name;
    }

    /** @return the login username */
    public String getUsername() {
        return username;
    }

    /** @return the login password */
    public String getPassword() {
        return password;
    }

    /** Sets the name of the user. */
    public void setName(String name) {
        this.name = name;
    }

    /** Sets the username of the user. */
    public void setUsername(String username) {
        this.username = username;
    }

    /** Sets the password of the user. */
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return name + " (ID: " + id + ")";
    }
}
