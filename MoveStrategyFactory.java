public class MoveStrategyFactory {

    public static MakeMoveStrategy create(Difficulty difficulty) {
        if (difficulty == Difficulty.HARD) {
            return new Roll6Upto3Times();
        }
        return new RollConsequtive6();
    }
}
