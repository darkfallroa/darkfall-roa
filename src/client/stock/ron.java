// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.util.SFGUID;

public final class ron {
    private static final Map cpgk = new ConcurrentHashMap();

    private ron() {
    }

    public static void aab(SFGUID sFGUID, int n, String string, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return;
        }
        cpgk.put(sFGUID, new roo(n, string, sFGUID2));
    }

    public static void bwr(SFGUID sFGUID) {
        if (sFGUID != null) {
            cpgk.remove(sFGUID);
        }
    }

    public static roo bws(SFGUID sFGUID) {
        return sFGUID == null ? null : (roo)cpgk.get(sFGUID);
    }

    public static int bwt(SFGUID sFGUID) {
        roo roo2 = ron.bws(sFGUID);
        return roo2 == null ? 0 : roo2.cpgl;
    }
}

