public class Player {
    private final String name;
    private int currentPosition;
    private int turnIndex;

    public Player(String name) {
        this.name = name;
        this.currentPosition = 0;
        this.turnIndex = 0;
    }

    public String getName() {
        return name;
    }

    public int getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(int position) {
        this.currentPosition = position;
    }

    public int getTurnIndex() {
        return turnIndex;
    }

    public void setTurnIndex(int turnIndex) {
        this.turnIndex = turnIndex;
    }
}