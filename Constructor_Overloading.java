
class User {
    String firstName;
    String lastName;

    // Constructor 1: No parameters
    User() {
        // default constructor
    }

    // Constructor 2: One parameter
    User(String firstName) {
        this.firstName = firstName;
    }

    // Constructor 3: Two parameters
    User(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void display() {
        System.out.println("First Name: " + firstName + ", Last Name: " + lastName);
    }
}

class Constructor_Overloading {
    public static void main(String[] args) {
        // Using different constructors
        User u1 = new User();                  // Calls constructor 1
        User u2 = new User("Alice");           // Calls constructor 2
        User u3 = new User("Bob", "Smith");    // Calls constructor 3

        // Display the values
        u1.display(); // First Name: null, Last Name: null
        u2.display(); // First Name: Alice, Last Name: null
        u3.display(); // First Name: Bob, Last Name: Smith
    }
}
