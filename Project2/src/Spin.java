import java.util.Random;
import java.util.Date;

public class Spin extends Entity {
    int x;
    int y;
    Random random = new Random(new Date().getTime());

    public Spin(int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }

    public void reSpawn(Object[][] Gametiles) {
        while (true) {
            int randomx = random.nextInt(10);
            int randomy = random.nextInt(10);
            if (Gametiles[randomx][randomy] == null) {
                Gametiles[randomx][randomy] = this;
                this.x = randomx;
                this.y = randomy;
                break;
            }
        }
    }
}