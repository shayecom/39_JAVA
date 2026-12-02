public class EmailTask implements Runnable {

    private final String email;

    public EmailTask(String email) {
        this.email = email;
    }

    @Override
    public void run() {
        System.out.println("Sending email to: " + email);
        System.out.println("Running from " + Thread.currentThread().getName());
    }
}
