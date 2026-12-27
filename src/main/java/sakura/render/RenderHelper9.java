package sakura.render;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_2960;

public class RenderHelper9 extends LinkedHashMap<class_2960, float[]> {
    public final RenderHelper1 field1;

    public RenderHelper9(RenderHelper1 parent, int initialCapacity, float loadFactor, boolean accessOrder) {
        super(initialCapacity, loadFactor, accessOrder);
        this.field1 = parent;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<class_2960, float[]> eldest) {
        return this.size() > 64;
    }
}
