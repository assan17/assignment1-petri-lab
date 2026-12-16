public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Home", 49);
        dish.add(new Microbe("Assanali", "People", 90, 1.0));
        dish.add(new Microbe("Yerkebulan", "People", 70, 1.5));
        dish.add(new Microbe("Sun", "Planet", 60, 3.0));
        dish.add(new Microbe("Venus", "Planet", 85, 2.0));
        dish.add(new Microbe("Five", "Number", 40, 6.0));

        Microbe bad = new Microbe("", "Number", 500, -3);
        System.out.println("Invalid input -> " + bad);

        for (int t = 1; t <= 8; t++) {
            if (t <= 3) dish.feedAll(20);
            int born = dish.tick();
            System.out.println("Tick " + t + ": born " + born);
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Removed dead: " + removed);
        }

        System.out.println("Final: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}