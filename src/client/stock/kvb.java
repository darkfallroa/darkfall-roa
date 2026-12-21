// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kvb
extends kvo {
    public static final SFSize bait = new SFSize(32, 32);
    private static final String baiu = "gui/clan_window/race_icons.dds";

    private kvb(kbr kbr2, SFPoint sFPoint, SFSize sFSize, nkh nkh2) {
        super(kbr2, null, sFPoint, sFSize, nkh2);
    }

    public static kvb aaa(kbr kbr2, SFPoint sFPoint, SFSize sFSize, int n) {
        nkh nkh2 = new nkh(32 * (n - 1), 0, kvb.bait.W, kvb.bait.H, baiu);
        return new kvb(kbr2, sFPoint, sFSize, nkh2);
    }
}

