import java.util.Date;
import java.util.Random;

public class Wall extends Entity {
    int x;
    int y;
    Random random = new Random(new Date().getTime());

    public Wall(int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }
}