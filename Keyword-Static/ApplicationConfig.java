class AppConfig {
    static String appName;
    static String version;
    static int maxUsers;
    static {
        appName = "Student Management System";
        version = "2.0";
        maxUsers = 100;

        System.out.println("Configuration Loaded Successfully");
    }
    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }
    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version " + v + " is Supported");
        } else {
            System.out.println("Version " + v + " is Not Supported");
        }
    }
}
public class ApplicationConfig {
    public static void main(String[] args) {
        AppConfig.display();
        AppConfig.checkVersion("2.0");
        AppConfig.checkVersion("3.0");
    }
}
