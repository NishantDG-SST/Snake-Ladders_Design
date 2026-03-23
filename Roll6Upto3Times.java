class Roll6Upto3Times implements MakeMoveStrategy {

    @Override
    public int getMove(Player player) {
        int total = 0;
        int sixCount = 0;
        while (true) {
            int dice = Dice.roll();
            System.out.println("Player " + player.getName() + " rolled: " + dice);
            if (dice == 6) {
                sixCount++;
                if (sixCount >= 3) {
                    System.out.println("Player " + player.getName() + " rolled a 6 three times. Move canceled.");
                    return 0;
                }
                total += 6;
                System.out.println("Player " + player.getName() + " rolled a 6! Rolling again...");
                continue;
            }
            total += dice;
            return total;
        }
    }
}