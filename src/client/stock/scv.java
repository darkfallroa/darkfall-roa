// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class scv
extends kay {
    private SFPoint cumo;
    private boolean cump;
    final /* synthetic */ scr cumq;

    scv(scr scr2) {
        this.cumq = scr2;
        super(scr2.culm, null, new SFPoint(10, 0), new SFSize(170, 18));
        this.aal(new SFComponentText(scr2.culm, null, SFPoint.ZERO, new SFSize(170, 18), scr2.culm.awvz, nfb.cxmi.fjh()));
    }

    @Override
    public void cne() {
        if (this.cumq.culm.ozq() == this) {
            this.cumq.culm.aat(this);
        }
        super.cne();
    }

    @Override
    public void lyq() {
        super.lyq();
        SFPoint sFPoint = this.cumq.culm.anux.ovk();
        SFPoint sFPoint2 = this.cumq.ovm();
        this.cumo = new SFPoint(sFPoint.X - sFPoint2.X, sFPoint.Y - sFPoint2.Y);
        this.cumq.culm.aau(this);
    }

    @Override
    public void lxy() {
        super.lxy();
        if (this.cumo == null) {
            return;
        }
        SFPoint sFPoint = this.cumq.culm.anux.ovk();
        this.cump = true;
        this.cumq.culm.cgyh.crpz = Math.max(0, sFPoint.X - this.cumo.X);
        this.cumq.culm.cgyh.crqa = Math.max(0, sFPoint.Y - this.cumo.Y);
        this.cumq.yab();
        if (this.cumq.culq != null) {
            this.cumq.yhu();
        }
    }

    @Override
    public void lxz() {
        super.lxz();
        boolean bl = this.cumo != null && this.cump;
        this.cump = false;
        this.cumo = null;
        if (this.cumq.culm.ozq() == this) {
            this.cumq.culm.aat(this);
        }
        if (bl) {
            this.cumq.culm.aad(SFPersistentStore$Direction.OUTPUT);
        }
    }
}

