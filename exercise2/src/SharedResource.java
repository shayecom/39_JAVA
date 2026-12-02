import java.util.concurrent.atomic.AtomicInteger;

public class SharedResource {
    private final AtomicInteger counter;

    public SharedResource() {
        counter = new AtomicInteger(0);
    }

    public void incrementCounter() {
        counter.getAndIncrement();
//        counter.set(counter.get() + 1);
    }

    public int getCounter() {
        return counter.get();
    }
}
