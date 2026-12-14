import java.util.Arrays;
class UnsignedHeaderComparison {
    static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }
    public static void main(String[] args) {
        byte[] header1 = {(byte) 200};
        byte[] header2 = {(byte) 50};
        byte[] header3 = {(byte) 127};
        System.out.println("Header 1: " + Arrays.toString(header1));
        System.out.println("Header 2: " + Arrays.toString(header2));
        System.out.println("Header 3: " + Arrays.toString(header3));
        System.out.println("Comparing 200 and 50: " + compareUnsignedHeaders(header1, header2));
        System.out.println("Comparing 200 and 127: " + compareUnsignedHeaders(header1, header3));
        System.out.println("Comparing 50 and 127: " + compareUnsignedHeaders(header2, header3));
        assert compareUnsignedHeaders(header1, header2) > 0;
        assert compareUnsignedHeaders(header1, header3) > 0;

        System.out.println("All assertions passed!");
    }
}
