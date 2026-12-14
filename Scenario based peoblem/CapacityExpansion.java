import java.util.Arrays;
class CapacityExpansion {
    static String[] growQueue(String[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }
        return Arrays.copyOf(current, newCapacity);
    }
    public static void main(String[] args) {

        String[] events = {"Event1", "Event2", "Event3"};

        System.out.println("Original Queue:");
        System.out.println(Arrays.toString(events));

        String[] newQueue = growQueue(events, 5);

        System.out.println("Expanded Queue:");
        System.out.println(Arrays.toString(newQueue));

        System.out.println("New Capacity: " + newQueue.length);
    }
}
