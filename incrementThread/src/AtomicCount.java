import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCount {
    private final AtomicInteger count = new AtomicInteger(0);

    public void increase() {
        count.getAndAdd(1);
    }

    public void increment()  {
        count.incrementAndGet();
    }

    public int getCount() {

        return count.get();
    }

}
