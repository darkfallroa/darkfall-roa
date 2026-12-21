// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class slr
extends kay {
    public static final int cwxc = 12;
    private static final nkh cwxd = new nkh(64, 4, "gui/divider/rule_line.dds", true, true);

    public slr(kbr kbr2, String string, SFPoint sFPoint, int n) {
        this(kbr2, string, sFPoint, n, true);
    }

    public slr(kbr kbr2, String string, SFPoint sFPoint, int n, boolean bl) {
        super(kbr2, string, sFPoint, new SFSize(n, 12));
        if (!bl) {
            kvo kvo2 = new kvo(kbr2, null, new SFPoint(0, 6), new SFSize(n, 1), new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true));
            kvo2.abi((float)n / 32.0f, 0.03125f);
            SFColorRGBA sFColorRGBA = sjj.cwcf;
            kvo2.abw(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, 0.45f));
            this.aal(kvo2);
            return;
        }
        kvo kvo3 = new kvo(kbr2, null, new SFPoint(0, 4), new SFSize(n, 4), cwxd);
        kvo3.abi((float)n / 64.0f, 1.0f);
        this.aal(kvo3);
    }
}

