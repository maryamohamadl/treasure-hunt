import java.awt.*;
import java.util.Random;
import java.util.Date;

public class Portal extends Entity {
    int x;
    int y;

    public Portal(int x, int y, String Tag, boolean Destroyable) {
        super(Tag, Destroyable);
        this.x = x;
        this.y = y;
    }
}
