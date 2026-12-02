public class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Running from " + Thread.currentThread().getName());
    }
}
