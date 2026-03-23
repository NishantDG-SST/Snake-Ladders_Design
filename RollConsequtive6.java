class RollConsequtive6 implements MakeMoveStrategy {

    @Override
    public int getMove(Player player) {
        int total = 0;
        while (true) {
            int dice = Dice.roll();
            System.out.println("Player " + player.getName() + " rolled: " + dice);
            total += dice;
            if (dice != 6) {
                break;
            }
            System.out.println("Player " + player.getName() + " rolled a 6! Rolling again...");
        }
        return total;
    }
}