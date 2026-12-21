package dfhost.proxy;

import java.lang.reflect.Array;
import java.util.IdentityHashMap;


public final class Roa64InventoryGuard {
    private Roa64InventoryGuard() { }

    public static boolean references(ProxyTable schema, Object value, long[] roots) throws Exception {
        return references(schema, value, roots, new IdentityHashMap<Object, Boolean>(), 0, new int[]{4096});
    }

    private static boolean references(ProxyTable schema, Object value, long[] roots,
            IdentityHashMap<Object, Boolean> visited, int depth, int[] budget) throws Exception {
        if (value == null || visited.put(value, Boolean.TRUE) != null) return false;
        if (--budget[0] < 0 || depth > 16) return true;
        if (value.getClass().isArray()) {
            for (int i = 0; i < Array.getLength(value); i++)
                if (references(schema, Array.get(value, i), roots, visited, depth + 1, budget)) return true;
            return false;
        }
        ProxyTable.ProxyClass proxy = schema.byClass(value.getClass());
        if (proxy == null) return false;
        if (proxy.id == 240) {
            long guid = schema.guidValue(value) & 0x0000ffffffffffffL;
            for (long root : roots) if ((root & 0x0000ffffffffffffL) == guid) return true;
            return false;
        }
        for (ProxyTable.WireField field : proxy.header())
            if (references(schema, field.field().get(value), roots, visited, depth + 1, budget)) return true;
        for (ProxyTable.WireField field : proxy.payload())
            if (references(schema, field.field().get(value), roots, visited, depth + 1, budget)) return true;
        return false;
    }
}
