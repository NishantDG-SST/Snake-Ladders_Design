import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class GameLogic {
    private final Board board;
    private final MakeMoveStrategy moveStrategy;
    private final PriorityQueue<Player> playerQueue;
    private int turnCounter;

    public GameLogic(Board board, List<Player> players, MakeMoveStrategy moveStrategy) {
        this.board = board;
        this.moveStrategy = moveStrategy;
        this.playerQueue = new PriorityQueue<>(Comparator.comparingInt(player -> player.getTurnIndex()));
        this.turnCounter = 0;
        for (Player player : players) {
            player.setTurnIndex(turnCounter++);
            playerQueue.add(player);
        }
    }

    public void start() {
        while (playerQueue.size() >= 2) {
            Player current = playerQueue.poll();
            int move = moveStrategy.getMove(current);
            makeMove(board, current, move);

            if (board.isWinningPosition(current.getCurrentPosition())) {
                System.out.println("Player " + current.getName() + " wins!");
                continue;
            }

            current.setTurnIndex(turnCounter++);
            playerQueue.add(current);
        }
    }

    public static void makeMove(Board board, Player player, int move) {
        if (move <= 0) {
            System.out.println("Player " + player.getName() + " stays at " + player.getCurrentPosition());
            return;
        }

        int target = player.getCurrentPosition() + move;
        if (target > board.getSize()) {
            System.out.println("Player " + player.getName() + " needs exact roll. Staying at " + player.getCurrentPosition());
            return;
        }

        int resolved = board.resolvePosition(target);
        if (resolved != target) {
            IBoardObject boardObject = board.getBoardObjectAt(target);
            String type = (boardObject instanceof Snake) ? "Snake" : "Ladder";
            System.out.println("Player " + player.getName() + " hit a " + type + " from " + target + " to " + resolved);
        }

        player.setCurrentPosition(resolved);
        System.out.println("Player " + player.getName() + " moved to " + resolved);
    }
}
