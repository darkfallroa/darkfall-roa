// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class lcj {
    private lcj() {
    }

    public static boolean aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5) {
        if (sFGUID == null || sFGUID2 == null) {
            return false;
        }
        if (sFGUID3 == null || sFGUID4 == null || sFGUID5 == null) {
            return false;
        }
        return sFGUID.equals(sFGUID3) && sFGUID2.equals(sFGUID4);
    }
}

