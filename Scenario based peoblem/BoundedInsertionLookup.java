import java.util.Arrays;
class BoundedInsertionLookup {
    static int findOrInsertionSlot(long[] timestamps,int fromIndex,int toIndex, long targetKey) {

        int result = Arrays.binarySearch(timestamps, fromIndex, toIndex, targetKey
        );
        if (result >= 0) {
            return result;
        }
        return -result - 1;
    }
    public static void main(String[] args) {

        long[] timestamps = {100, 200, 300, 400, 500, 600};

        int fromIndex = 1;
        int toIndex = 5;

        long targetKey = 350;

        System.out.println("Timestamp Array: " + Arrays.toString(timestamps));

        System.out.println("Target Key: " + targetKey);
        int position = findOrInsertionSlot(timestamps, fromIndex, toIndex, targetKey
        );
        System.out.println("Insertion Position: " + position);
    }
}
