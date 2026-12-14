import java.util.Arrays;
import java.util.List;
class FixedViewMutation {
    static List<String> resetShiftRoster(String[] roster,String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }
    public static void main(String[] args) {

        String[] roster = {"Manager", "Developer", "Tester"};

        System.out.println("Original Roster:");
        System.out.println(Arrays.toString(roster));

        List<String> shiftList = resetShiftRoster(roster, "OPEN");

        System.out.println("After Reset:");
        System.out.println(shiftList);
        shiftList.set(1, "Developer");

        System.out.println("After Modifying List:");
        System.out.println(Arrays.toString(roster));
        try {
            shiftList.add("Designer");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation is not allowed!");
        }
    }
}
