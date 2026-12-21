// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qe
extends alc
implements hcz {
    private final cwe Lk;
    private final ani Ll;
    private Object Lm;
    private jat Ln;
    private int Lo;

    public qe(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, cwe cwe2, ani ani2) {
        super(hnf2, string, sFPoint, sFSize);
        assert (ani2 != null);
        this.Ll = ani2;
        this.Lk = cwe2;
    }

    public final void a(Object object, int n2, boolean bl2, boolean bl3) {
        this.Lm = object;
        if (bl2) {
            eig eig2;
            SFPoint sFPoint = new SFPoint(n2 - this.Lk.eeH.ang.W, (this.getHeight() - this.Lk.eeH.ang.H) / 2);
            eig eig3 = eig2 = bl3 ? this.Lk.eeI : this.Lk.eeH;
            if (this.Ln == null) {
                this.Ln = new jat(this.fvt, null, sFPoint, null, SFControlButton$Mode.Click, this.Lk.Tm, eig2);
                this.Ln.eB().a(true, this);
                this.c(this.Ln);
            } else {
                this.Ln.x(sFPoint);
                this.Ln.a(eig2);
            }
        } else if (this.Ln != null) {
            this.Ln.remove();
            this.Ln = null;
        }
        if (this.Lo != n2) {
            this.Lo = n2;
            this.mc();
        }
    }

    public final int mb() {
        return this.Lo;
    }

    protected void mc() {
    }

    @Override
    public final void w() {
        this.Ll.r(this.Lm);
    }
}

