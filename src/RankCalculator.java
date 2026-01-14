public class RankCalculator {
    public static void main(String[] args) {

        int victories = 110;
        int defeats = 98;
        int balanceWins = calculateBalance(victories, defeats);
        String level = determineLevel(victories);

        displayResult(balanceWins, level);
    }

    /**
     * Calculates ranked balance (victory - defeat)
     */
    public static int calculateBalance(int victory, int defeat) {
        return victory - defeat;
    }

    /**
     * Determines the player's level based on wins
     */
    public static String determineLevel(int victory) {
        if (victory <= 10) { return "Iron"; }
        else if (victory <= 20) { return "Bronze"; }
        else if (victory <= 50) { return "Silver"; }
        else if (victory <= 80) { return "Gold"; }
        else if (victory <= 90) { return "Diamond"; }
        else if (victory <= 100) { return "Legendary"; }
        else { return "Immortal"; }
    }

    /**
     * Displays the formatted result as specified
     */
    public static void displayResult(int balanceWins, String level) {
        System.out.println(">>>|RANKED MATCH CALCULATOR SYSTEM|<<<");
        System.out.printf("The hero has a balance of %d and is at the %s level.", balanceWins, level);
    }
}