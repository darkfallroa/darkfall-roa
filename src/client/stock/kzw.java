// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kzw
extends kay
implements ndk {
    private final kzx bays;
    private final kyz bayt;
    private Object bayu;
    private lft asin;
    private int bayv;

    public kzw(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kzx kzx2, kyz kyz2) {
        super(kbr2, string, sFPoint, sFSize);
        assert (kyz2 != null);
        this.bayt = kyz2;
        this.bays = kzx2;
    }

    public final void aaa(Object object, int n, boolean bl, boolean bl2) {
        this.bayu = object;
        if (bl) {
            nki nki2;
            SFPoint sFPoint = new SFPoint(n - this.bays.bayy.btyc.W, (this.ovu() - this.bays.bayy.btyc.H) / 2);
            nki nki3 = nki2 = bl2 ? this.bays.bayz : this.bays.bayy;
            if (this.asin == null) {
                this.asin = new lft(this.axfv, null, sFPoint, null, SFControlButton$Mode.Click, this.bays.bayx, nki2);
                this.asin.pti().aaa(true, this);
                this.aal(this.asin);
            } else {
                this.asin.abk(sFPoint);
                this.asin.aaa(nki2);
            }
        } else if (this.asin != null) {
            this.asin.ous();
            this.asin = null;
        }
        if (this.bayv != n) {
            this.bayv = n;
            this.prt();
        }
    }

    public final int prs() {
        return this.bayv;
    }

    protected void prt() {
    }

    @Override
    public final void observeEvent() {
        this.bayt.aaz(this.bayu);
    }
}

