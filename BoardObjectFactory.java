public class BoardObjectFactory {

    public static IBoardObject create(BoardObjectType type, int start, int end) {
        switch (type) {
            case SNAKE:
                return new Snake(start, end);
            case LADDER:
                return new Ladder(start, end);
            default:
                throw new IllegalArgumentException("Unsupported board object type: " + type);
        }
    }
}
