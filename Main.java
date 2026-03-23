import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Difficulty difficulty = Difficulty.EASY;
        int dimension = 10;
        Board board = BoardFactory.createRandomBoard(dimension);

        List<Player> players = new ArrayList<>();
        players.add(new Player("A"));
        players.add(new Player("B"));
        players.add(new Player("C"));

        MakeMoveStrategy moveStrategy = MoveStrategyFactory.create(difficulty);
        GameLogic gameLogic = new GameLogic(board, players, moveStrategy);
        gameLogic.start();
    }
}