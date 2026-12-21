// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ics
extends dck {
    public final boolean iKA;
    private evp iKB = null;
    private evp iKC = null;
    private SFColorRGBA iKD = null;

    public ics(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, evp evp2, String string2, boolean bl2) {
        super(bcs2, string, sFPoint, sFSize, evp2, string2);
        this.iKB = evp2;
        this.iKA = bl2;
        if (this.iKA && evp2 instanceof ilv) {
            this.iKC = new ilv(evp2.axJ, SFColorRGBA.BRIGHT_WHITE, ((ilv)evp2).axM, ((ilv)evp2).axN);
        }
    }

    @Override
    public void di() {
        super.di();
        if (!this.iKA) {
            return;
        }
        this.a(this.iKC);
        this.iKD = this.F();
        this.b(SFColorRGBA.BRIGHT_WHITE);
    }

    @Override
    public void dj() {
        super.dj();
        if (!this.iKA) {
            return;
        }
        this.a(this.iKB);
        if (this.iKD != null) {
            this.b(this.iKD);
        }
    }

    @Override
    public void G() {
        super.G();
        if (!this.iKA) {
            return;
        }
        if (!this.fvt.btn()) {
            ((bcs)this.fvt).bAB.aEE.t(this.getText());
        }
    }
}

