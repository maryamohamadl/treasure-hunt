import java.io.Serializable;

public class Entity implements Serializable {
    public final String Tag;
    public final boolean Destroyable;

    public boolean isDestroyable() {
        return Destroyable;
    }

    public Entity(String Tag, boolean Destroyable) {
        this.Tag = Tag;
        this.Destroyable = Destroyable;
    }

    @Override
    public String toString() {
        return Tag;
    }
}
