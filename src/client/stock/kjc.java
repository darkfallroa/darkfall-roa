// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjc {
    private static kjc ayqq;
    private static final String ayqr = "gui/quest_tab/questtab_icon_";
    private static final SFSize ayqs;
    private static final String ayqt = "gui/quest_tab/questtab_heading_";
    public final kwy ayqu = new kxa(new kbp("Arial", 12, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);

    private kjc() {
    }

    public static kjc pgr() {
        if (ayqq == null) {
            ayqq = new kjc();
        }
        return ayqq;
    }

    public kvo aaa(int n, kbr kbr2, SFPoint sFPoint, SFSize sFSize) {
        nkh nkh2 = this.dfi(n);
        return new kvo(kbr2, null, sFPoint, sFSize, nkh2);
    }

    public nkh dfi(int n) {
        String string = this.dfj(n);
        return new nkh(ayqs, ayqr + string, true);
    }

    private String dfj(int n) {
        njb njb2 = this.dfl(n);
        return lqq.bfj(njb2.fja().btxv) + ".dds";
    }

    public String dfk(int n) {
        njb njb2 = this.dfl(n);
        return njb2.getNameUtterance().fjh();
    }

    private njb dfl(int n) {
        return (njb)SFGamelogicInfo.sby().dxj(n);
    }

    static {
        ayqs = new SFSize(64, 64);
    }
}

