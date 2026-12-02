import java.util.Random;

public class Safe {
    private final int code;

    public Safe() {
        this.code = new Random().nextInt(100) + 1;
    }

    public boolean isCorrectCode(int guess) {
        return this.code == guess;
    }

}
