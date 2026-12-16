public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // normal
        Microbe a = new Microbe("A", "X", 50, 1.0);
        a.eat(20);
        check("eat adds energy", a.getEnergy() == 70);

        Microbe b = new Microbe("B", "X", 50, 1.0);
        b.live();
        check("live burns 3 energy", b.getEnergy() == 47);

        Microbe c = new Microbe("Bob", "X", 90, 1.0);
        Microbe d = c.divide();
        check("divide gives half to daughter", c.getEnergy() == 45 && d.getEnergy() == 45);
        check("daughter name and generation", d.getName().equals("Bob-g2") && d.getGeneration() == 2);

        // boundary
        Microbe e = new Microbe("E", "X", 95, 1.0);
        e.eat(10);
        check("energy is capped at 100", e.getEnergy() == 100);

        Microbe f = new Microbe("F", "X", 80, 1.0);
        check("can divide at 80", f.canDivide());

        Microbe g = new Microbe("G", "X", 0, 1.0);
        g.live();
        check("dies at 0 energy", !g.isAlive());

        // invalid
        Microbe h = new Microbe("", "X", 500, -3);
        check("invalid constructor values replaced",
                h.getName().equals("microbe") && h.getEnergy() == 50 && h.getSize() == 1.0);

        Microbe i = new Microbe("I", "X");
        check("setSize rejects NaN", !i.setSize(Double.NaN));
        check("eat rejects negative food", !i.eat(-5));

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}