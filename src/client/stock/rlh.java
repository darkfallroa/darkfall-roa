// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public final class rlh {
    private rlh() {
    }

    public static boolean ann(int n, int n2) {
        return n2 > 0 && n >= n2;
    }

    public static SFGUID aaa(List list, SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID2 != null && !sFGUID2.equals(sFGUID)) {
            return sFGUID2;
        }
        return list.isEmpty() ? null : (SFGUID)list.get(0);
    }

    public static boolean adt(SFGUID sFGUID, SFGUID sFGUID2) {
        return sFGUID2 != null && sFGUID2.equals(sFGUID);
    }

    public static boolean adu(SFGUID sFGUID, SFGUID sFGUID2) {
        return rlh.adv(sFGUID, sFGUID2);
    }

    public static boolean adv(SFGUID sFGUID, SFGUID sFGUID2) {
        return sFGUID != null && sFGUID2 != null && sFGUID.getObjectSpaceGUID() == sFGUID2.getObjectSpaceGUID();
    }
}

