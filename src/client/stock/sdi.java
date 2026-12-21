// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sdi
extends kay {
    private final SFGuiDarkfall cuqv;
    private final SFColorRGBA cuqw;
    private final int bopy;
    private SFSize cuqx;

    public sdi(SFGuiDarkfall sFGuiDarkfall, String string, SFColorRGBA sFColorRGBA, int n) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, new SFSize(1, 1));
        this.cuqv = sFGuiDarkfall;
        this.cuqw = sFColorRGBA;
        this.bopy = n;
    }

    public final void abn(int n, int n2, int n3, int n4) {
        this.ahl(n, n2);
        SFSize sFSize = new SFSize(Math.max(1, n3), Math.max(1, n4));
        if (this.cuqx != null && sFSize.aaw(this.cuqx)) {
            return;
        }
        this.aak(sFSize);
        this.cuqx = sFSize;
        this.arl(sFSize.W, sFSize.H);
    }

    private void arl(int n, int n2) {
        for (SFComponent sFComponent : new ArrayList(this.oxp())) {
            sFComponent.ous();
        }
        int n3 = Math.max(0, Math.min(this.bopy, Math.min(n, n2) / 2));
        if (n2 - 2 * n3 > 0) {
            this.aaa(0, n3, n, n2 - 2 * n3, 1.0f);
        }
        for (int i = 0; i < n3; ++i) {
            double d = (double)(n3 - i) - 0.5;
            double d2 = (double)n3 - Math.sqrt(Math.max(0.0, (double)n3 * (double)n3 - d * d));
            int n4 = (int)Math.ceil(d2);
            float f = (float)((double)n4 - d2);
            int n5 = i;
            int n6 = n2 - 1 - i;
            for (int n7 : new int[]{n5, n6}) {
                if (n - 2 * n4 > 0) {
                    this.aaa(n4, n7, n - 2 * n4, 1, 1.0f);
                }
                if (n4 <= 0 || !(f > 0.02f)) continue;
                this.aaa(n4 - 1, n7, 1, 1, f);
                this.aaa(n - n4, n7, 1, 1, f);
            }
        }
    }

    private void aaa(int n, int n2, int n3, int n4, float f) {
        kvo kvo2 = new kvo((kbr)this.cuqv, null, new SFPoint(n, n2), new SFSize(n3, n4), this.cuqv.awtk.awhl);
        kvo2.abw(new SFColorRGBA(this.cuqw.r, this.cuqw.g, this.cuqw.b, this.cuqw.a * f));
        this.aal(kvo2);
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }
}

