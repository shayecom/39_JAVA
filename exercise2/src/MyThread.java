public class MyThread extends Thread {

    private final SharedResource sharedResource;

    public MyThread(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            sharedResource.incrementCounter();
        }
        System.out.println(Thread.currentThread().getName() + " " + sharedResource.getCounter());
    }
}
