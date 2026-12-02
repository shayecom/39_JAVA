public class Main {

    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();

        MyThread thread1 = new MyThread(sharedResource);
        MyThread thread2 = new MyThread(sharedResource);
        MyThread thread3 = new MyThread(sharedResource);
        thread1.start();
        thread2.start();
        thread3.start();
//        try {
//            thread1.join();
//            thread2.join();
//            thread3.join();
//        } catch (InterruptedException error) {
//            System.out.println("Error: " + error.getMessage());
//        }
        System.out.println("Final counter value: " + sharedResource.getCounter());
    }

}
