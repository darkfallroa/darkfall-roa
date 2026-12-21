// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.util.instrument.SFInstrumentType;

public final class roh {
    private static final Map cpbf = new HashMap();

    private roh() {
    }

    public static boolean aab(SFInstrumentType sFInstrumentType) {
        return sFInstrumentType == SFInstrumentType.FLUTE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aaa(SFInstrumentType sFInstrumentType, Object object, roj roj2) {
        roj roj3;
        if (!roh.aab(sFInstrumentType) || object == null || roj2 == null) {
            return;
        }
        Map map2 = cpbf;
        synchronized (map2) {
            roj3 = cpbf.put(object, roj2);
        }
        if (roj3 != null && roj3 != roj2) {
            roj3.xit();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aaa(Object object, roj roj2) {
        if (object == null || roj2 == null) {
            return;
        }
        Map map2 = cpbf;
        synchronized (map2) {
            if (cpbf.get(object) == roj2) {
                cpbf.remove(object);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static int size() {
        Map map2 = cpbf;
        synchronized (map2) {
            return cpbf.size();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void clear() {
        Map map2 = cpbf;
        synchronized (map2) {
            cpbf.clear();
        }
    }
}

