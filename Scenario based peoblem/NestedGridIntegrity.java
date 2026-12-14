import java.util.Arrays;
class NestedGridIntegrity {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }
    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }
    public static void main(String[] args) {
        Object[][] sheet1 = {
            {"Name", "Age", 20},
            {"John", 25, 85.5},
            {"David", 22, 90.0}
        };
        Object[][] sheet2 = {
            {"Name", "Age", 20},
            {"John", 25, 85.5},
            {"David", 22, 90.0}
        };
        System.out.println("Sheet 1:");
        System.out.println(Arrays.deepToString(sheet1));
        System.out.println("Sheet 2:");
        System.out.println(Arrays.deepToString(sheet2));
        System.out.println("Are Sheets Equal: " + areSheetsEqual(sheet1, sheet2));
        System.out.println("Sheet 1 Digest: " + sheetDigest(sheet1));
        System.out.println("Sheet 2 Digest: " + sheetDigest(sheet2));
        System.out.println("Are Digests Equal: " + (sheetDigest(sheet1) == sheetDigest(sheet2)));
    }
}
