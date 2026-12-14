import java.util.Arrays;
public class Diff {
    public static int firstDiffIndex(
            byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }
    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40, 50};

        byte[] replica = {10, 20, 35, 40, 50};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First different index: " + result);
        byte[] array1 = {10, 20, 30};
        byte[] array2 = {10, 20, 30};
        System.out.println(
            "Identical arrays: " +
            firstDiffIndex(array1, array2)
        );
        byte[] array3 = {10, 20};
        byte[] array4 = {10, 20, 30};
        System.out.println(
            "Prefix arrays: " +
            firstDiffIndex(array3, array4)
        );
    }
}
