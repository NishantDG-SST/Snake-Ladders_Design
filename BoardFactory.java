import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class BoardFactory {

    public static Board createBoard(int size, List<IBoardObject> boardObjects) {
        Map<Integer, IBoardObject> map = new HashMap<>();
        for (IBoardObject boardObject : boardObjects) {
            map.put(boardObject.getStart(), boardObject);
        }
        return new Board(size, map);
    }

    public static Board createRandomBoard(int n) {
        int size = n * n;
        Map<Integer, IBoardObject> map = new HashMap<>();
        Set<Integer> usedStarts = new HashSet<>();
        Random random = new Random();
        int minPos = 2;
        int maxPos = size - 1;

        int snakesCreated = 0;
        while (snakesCreated < n) {
            int start = randomPosition(random, minPos, maxPos);
            if (start <= n || start > maxPos || usedStarts.contains(start)) {
                continue;
            }
            int maxEnd = Math.min(maxPos, start - n);
            if (maxEnd < minPos) {
                continue;
            }
            int end = randomPosition(random, minPos, maxEnd);
            if (start <= end) {
                continue;
            }
            map.put(start, new Snake(start, end));
            usedStarts.add(start);
            snakesCreated++;
        }

        int laddersCreated = 0;
        while (laddersCreated < n) {
            int start = randomPosition(random, minPos, maxPos);
            if (start > size - n || usedStarts.contains(start)) {
                continue;
            }
            int minEnd = Math.max(minPos, start + n);
            if (minEnd > maxPos) {
                continue;
            }
            int end = randomPosition(random, minEnd, maxPos);
            if (start >= end) {
                continue;
            }
            map.put(start, new Ladder(start, end));
            usedStarts.add(start);
            laddersCreated++;
        }

        return new Board(size, map);
    }

    private static int randomPosition(Random random, int minInclusive, int maxInclusive) {
        if (minInclusive > maxInclusive) {
            return minInclusive;
        }
        return random.nextInt(maxInclusive - minInclusive + 1) + minInclusive;
    }
}
