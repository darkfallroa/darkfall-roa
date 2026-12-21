// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ftf
extends fsn {
    public lnd aieb;
    public lms aiec;

    public ftf() {
        super(2837);
    }

    public static ftf aaa(ndj ndj2, SFGUID sFGUID, lnd lnd2, lms lms2) {
        assert (sFGUID != null);
        assert (lnd2 != null);
        ftf ftf2 = (ftf)ndj2.atl(2837);
        ftf2.ssa = sFGUID;
        ftf2.aieb = lnd2;
        ftf2.aiec = lms2;
        return ftf2;
    }
}

