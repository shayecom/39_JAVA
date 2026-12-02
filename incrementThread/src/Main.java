public class Main {
    public static void main(String[] args) {
        Counter count = new Counter();
        AtomicCount atomicCount = new AtomicCount();

        Runnable task = () -> {
            for (int i = 0; i < 10; i++) {
                atomicCount.increase();
                System.out.println(atomicCount.getCount());
            }
        };

        Thread first = new Thread(task);
        Thread second = new Thread(task);
        Thread third = new Thread(task);
        Thread fourth = new Thread(task);
        first.start();
        second.start();
        third.start();
        fourth.start();
    }
}
