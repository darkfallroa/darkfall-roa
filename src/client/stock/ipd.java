// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;

public class ipd
extends ipi {
    private final hsc arjl;

    public ipd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, hsc hsc2) {
        this(sFGuiDarkfall, string, sFPoint, hsc2, hsc2.aobs.fja());
    }

    private ipd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, hsc hsc2, nkh nkh2) {
        super(sFGuiDarkfall, string, sFPoint, hpj.amrn, hsc2, (hry)hsc2.aobs, true, false, true, true);
        this.arjl = hsc2;
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void cne() {
        super.cne();
    }

    @Override
    public void lyq() {
    }

    @Override
    public boolean agi(int n, int n2) {
        if (n > this.ovl().W || n2 > this.ovl().H || n < 0 || n2 < 0) {
            return false;
        }
        if (this.arip == null) {
            return false;
        }
        if (this.arip.fja() == null) {
            return false;
        }
        if (this.ovl().W == 0 || this.ovl().H == 0) {
            return false;
        }
        return !this.arip.aga(n = (int)((float)n * (float)this.arip.fja().btxx.W / (float)this.ovl().W), n2 = (int)((float)n2 * (float)this.arip.fja().btxx.H / (float)this.ovl().H));
    }

    @Override
    protected void adl(List list) {
        list.add(new kdu(this.nfs().axbn, this.arjl.mia().fjh()));
        super.adl(list);
    }
}

