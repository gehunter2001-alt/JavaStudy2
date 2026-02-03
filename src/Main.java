public class Main {
    public static void main(String[] args) {
        int coffeeAmount = 2330;
        int milkAmount = 3210;
        int skimmedMilkAmount = 1290;

        boolean isBlocked = true;

        int cappucinoMilkRequire = 60;
        int cappucinoCoffeRequire = 15;

        if (!isBlocked && milkAmount >= cappucinoMilkRequire && coffeeAmount >= cappucinoCoffeRequire) {
            System.out.println("Готовим кофе");
        } else {
            System.out.println("Что-то пошло не так");
        }

    }
}
