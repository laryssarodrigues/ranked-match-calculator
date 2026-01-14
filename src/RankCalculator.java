public class RankCalculator {
    public static void main(String[] args) {

        String level;
        int victory = 21;
        int saldoVitorias = calcularSaldo(21, 11);

        level = classifyLevel(victory);

        System.out.printf("O heroi tem um saldo de %d e esta no nivel %s.", saldoVitorias, level);
    }

    public static int calcularSaldo(int victory, int defeat) {
        return victory - defeat;
    }

    public static String classifyLevel(int victory) {
        if (victory < 10) {
            return "Iron";

        } else if (victory <= 20) {
            return "Bronze";

        } else if (victory <= 50) {
            return "Silver";

        } else if (victory <= 80) {
            return "Gold";

        } else if (victory <= 90) {
            return "Planitum";

        } else if (victory <= 100) {
            return "Lendario";

        } else if (victory >= 101) {
            return "Immortal";
        }
        return classifyLevel(victory);
    }
}