public class Officer implements Runnable {

    @Override
    public void run() {

        for (int i = 3; i > 0; i--) {
            System.out.println("Police coming in: " + i + " seconds");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return;
            }
        }
        System.out.println("Police caught the thieves");
        System.exit(0);
    }
}
