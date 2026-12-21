// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class rdh {
    public static final int clmq = 3210321;

    private rdh() {
    }

    public static eon aaa(eon eon2, String string, SFGUID sFGUID, String string2) {
        eon2.blt(3210321);
        eon2.avm(true);
        eon2.aev(string);
        eon2.ahp(sFGUID);
        eon2.akb(sFGUID == null ? null : string2);
        return eon2;
    }

    public static boolean aah(eon eon2) {
        return eon2 != null && eon2.hqo() == 3210321;
    }
}

