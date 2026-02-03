public class Main {
    public static void main(String[] args) {
        int coffeeAmount = 2330;
        int milkAmount = 3210;
        int skimmedMilkAmount = 1290;
        int lowLactoseMilk = 1000;

        boolean isBlocked = true;

        int cappucinoMilkRequire = 60;
        int cappucinoCoffeRequire = 15;

        boolean milkEnough = skimmedMilkAmount >= cappucinoMilkRequire ||
                milkAmount >= cappucinoMilkRequire;

        boolean coffeeIsEnough = coffeeAmount >= cappucinoCoffeRequire;

        if (isBlocked) {
            System.out.println("Кофемашина заблокирована");
        } else {
            if (!isBlocked && coffeeIsEnough && milkEnough) {
                System.out.println("Готовим кофе");
            } else {

                if (!coffeeIsEnough) {
                    System.out.println("Кофе недостаточно");
                }

                if (!milkEnough) {
                    System.out.println("Молока недостаточно");
                }
            }
        }

    }
}
