// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class qwd {
    private static final List cjkd = new CopyOnWriteArrayList();

    private qwd() {
    }

    public static void aag(cjc cjc2) {
        if (cjc2 == null) {
            return;
        }
        if (cjkd.contains(cjc2)) {
            return;
        }
        cjkd.add(cjc2);
    }

    public static void aah(cjc cjc2) {
        if (cjc2 == null) {
            return;
        }
        cjkd.remove(cjc2);
    }

    public static boolean isEmpty() {
        return cjkd.isEmpty();
    }

    public static List vtc() {
        return cjkd;
    }

    public static void clear() {
        cjkd.clear();
    }
}

