public class Counter {
    private int count = 0;

    public Counter() {
    }

    public Counter(int count) {
        this.count = count;
    }

    public void increase() {
        synchronized (this) {
            count++;
        }
    }


    public int getCount() {
        synchronized (this) {
            // Read shared data
            // Validate conditions
            // Update multiple fields
            return count;
        }
    }

}
