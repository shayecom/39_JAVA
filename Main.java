public class Main {

    public static void main(String[] args) {
        try {
//            Thread currentThread = Thread.currentThread();
//            MyThread thread1 = new MyThread();
//            MyThread thread2 = new MyThread();
//            MyThread thread3 = new MyThread();
//            thread1.start();
//            thread2.start();
//            thread3.start();
//            System.out.println("Current thread: " + currentThread.getName());
            // Lambda implementation
//            Runnable task = () -> {
//                System.out.println("Starting " + Thread.currentThread().getName());
//            };
//            Thread thread = new Thread(task);
//            thread.start();
//            new Thread(() -> {
//                System.out.println("Starting " + Thread.currentThread().getName());
//            }).start();
//            new Thread(() -> {
//                System.out.println("Starting " + Thread.currentThread().getName());
//            }).start();
//            new Thread(() -> {
//                System.out.println("Starting " + Thread.currentThread().getName());
//            }).start();
            Runnable email1 = new EmailTask("example@gmail.com");
            Runnable email2 = new EmailTask("example99@gmail.com");
            Runnable email3 = new EmailTask("Exmaple@gmail.com");
            Thread thread1 = new Thread(email1);
            Thread thread2 = new Thread(email2);
            Thread thread3 = new Thread(email3);

            thread1.start();
            thread1.join();

            thread2.start();
            thread2.join();

            thread3.start();
            thread3.join();

            System.out.println("All threads finished");
//            thread1.isAlive();

        } catch (Exception error) {
            System.out.println("Error: " + error);
        }
    }
}
