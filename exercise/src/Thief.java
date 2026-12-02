public class Thief implements Runnable {

    private final Safe safe;
    private final String name;
    private final boolean ascending;

    public Thief(Safe safe, String name, boolean ascending) {
        this.safe = safe;
        this.name = name;
        this.ascending = ascending;
    }

    @Override
    public void run() {
        int count = 101;
        for (int i = 1; i <= 100; i++) {
            int guess = ascending ? i : count--;
            System.out.println(this.name + " searching for code " + guess);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
            if (safe.isCorrectCode(guess)) {
                System.out.println(this.name + " found the code " + guess);
                System.exit(0);
            }
        }

    }
}
