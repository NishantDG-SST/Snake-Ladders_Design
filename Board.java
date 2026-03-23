import java.util.Map;

public class Board {
	private final int size;
	private final Map<Integer, IBoardObject> boardObjects;

	public Board(int size, Map<Integer, IBoardObject> boardObjects) {
		this.size = size;
		this.boardObjects = boardObjects;
	}

	public int getSize() {
		return size;
	}

	public IBoardObject getBoardObjectAt(int position) {
		return boardObjects.get(position);
	}

	public int resolvePosition(int position) {
		IBoardObject boardObject = boardObjects.get(position);
		if (boardObject == null) {
			return position;
		}
		return boardObject.getEnd();
	}

	public boolean isWinningPosition(int position) {
		return position == size;
	}
}