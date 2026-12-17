class User {
    String username;
    String password;

    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println();
    }

    User(String u, String p) {
        username = u;
        password = p;
    }
    static boolean canLogin(int attempts, boolean locked) {
        return attempts < maxAttempts && !locked;
    }
    void login(String enteredPassword) {

        if (!canLogin(attempts, locked)) {
            System.out.println(username + " Account is Locked");
            return;
        }
        if (password.equals(enteredPassword)) {
            System.out.println(username + " Login Successful");
        } else {
            attempts++;

            System.out.println(username + " Incorrect Password");
            System.out.println("Attempts: " + attempts);

            if (attempts == maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
        System.out.println();
    }
}
public class LoginSecurity {
    public static void main(String[] args) {

        User u1 = new User("Arun", "1234");
        User u2 = new User("Bala", "5678");
        User u3 = new User("David", "9999");

        u1.login("1234");

        u2.login("1111");
        u2.login("5678");

        u3.login("1111");
        u3.login("2222");
        u3.login("3333");

        u3.login("9999");
    }
}
