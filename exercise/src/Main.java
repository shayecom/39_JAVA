public class Main {

    public static void main(String[] args) {
        Safe safe = new Safe();

        Thread thief1 = new Thread(new Thief(safe, "Nahum", true));
        Thread thief2 = new Thread(new Thief(safe, "David", false));

        Thread police = new Thread(new Officer());

        thief1.start();
        thief2.start();
        police.start();

    }

}
