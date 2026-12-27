package sakura.render;

import java.util.LinkedHashMap;
import java.util.Map;

public class RenderHelper12 extends LinkedHashMap<String, float[]> {
    public final RenderHelper1 field1;

    public RenderHelper12(RenderHelper1 parent, int initialCapacity, float loadFactor, boolean accessOrder) {
        super(initialCapacity, loadFactor, accessOrder);
        this.field1 = parent;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<String, float[]> eldest) {
        return this.size() > 64;
    }
}
