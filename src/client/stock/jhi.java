// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jhi
extends kay {
    private jhb atwz;
    private ndk atxa;
    private SFGuiDarkfall amkp;

    public jhi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atxa = ndk2;
        this.amkp = sFGuiDarkfall;
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void cne() {
        super.cne();
    }

    public void aaa(int n, ipi ipi2) {
        jhb jhb2 = n == 1 ? new jgy(this.amkp, null, SFPoint.ZERO, this.ovl(), this.atxa) : new jhj(this.amkp, null, SFPoint.ZERO, this.ovl(), this.atxa);
        this.aal(jhb2);
        this.atwz = jhb2;
        if (ipi2 != null) {
            jhb2.aaa(ipi2, false);
        } else {
            jhb2.nwb();
        }
    }

    public void aae(gap gap2) {
        this.atwz.aae(gap2);
    }

    public void aah(SFSize sFSize) {
        this.aak(sFSize);
        this.atwz.aah(sFSize);
    }
}

