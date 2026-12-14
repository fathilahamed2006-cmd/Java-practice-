import java.util.Arrays;
import java.util.Comparator;
public class rank {
    public static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException(
                "Players and scores must have equal lengths"
            );
        }
        Integer[] indexes = new Integer[players.length];
        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }
        Arrays.sort(indexes, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                int scoreCompare =
                    Integer.compare(scores[b], scores[a]);

                if (scoreCompare != 0) {
                    return scoreCompare;
                }
                return players[a].compareToIgnoreCase(players[b]);
            }
        });
        for (int index : indexes) {
            System.out.println(
                players[index] + " - " + scores[index]
            );
        }
    }

    public static void main(String[] args) {

        String[] players = {
            "John", "alice", "Bob", "David"
        };

        int[] scores = {90, 100, 90, 80};

        rankPlayers(players, scores);
    }
}
