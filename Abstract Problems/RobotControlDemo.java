abstract class RobotModule {
    final int moduleId;
    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }
    abstract void initialize();
    abstract void executeOperation();
    void displayModuleId() {
        System.out.println("Module ID: " + moduleId);
    }
}
class NavigationModule extends RobotModule {
    NavigationModule(int id) {
        super(id);
    }
    @Override
    void initialize() {
        System.out.println("Navigation Module Initialized");
    }
    @Override
    void executeOperation() {
        System.out.println("Robot Navigation Started");
    }
}
class ObjectDetectionModule extends RobotModule {
    ObjectDetectionModule(int id) {
        super(id);
    }
    @Override
    void initialize() {
        System.out.println("Object Detection Module Initialized");
    }
    @Override
    void executeOperation() {
        System.out.println("Detecting Objects");
    }
}
class ObstacleAvoidanceModule extends RobotModule {
    ObstacleAvoidanceModule(int id) {
        super(id);
    }
    @Override
    void initialize() {
        System.out.println("Obstacle Avoidance Module Initialized");
    }
    @Override
    void executeOperation() {
        System.out.println("Detecting and Avoiding Obstacles");
    }
}
public class RobotControlDemo {
    public static void main(String[] args) {
        NavigationModule n = new NavigationModule(101);
        System.out.println("NAVIGATION");
        n.displayModuleId();
        n.initialize();
        n.executeOperation();
        System.out.println();
        ObjectDetectionModule o = new ObjectDetectionModule(102);
        System.out.println("OBJECT DETECTION");
        o.displayModuleId();
        o.initialize();
        o.executeOperation();
        System.out.println();
        ObstacleAvoidanceModule a = new ObstacleAvoidanceModule(103);
        System.out.println("OBSTACLE AVOIDANCE");
        a.displayModuleId();
        a.initialize();
        a.executeOperation();
    }
}
