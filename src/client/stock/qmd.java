// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qmd
extends hpd {
    public final qme cfsp;
    private qkv cvzw;

    public qmd(SFGuiDarkfall sFGuiDarkfall, qme qme2) {
        super(sFGuiDarkfall, null, qme2.cfsr, 286, qme2.cfsx);
        this.cfsp = qme2;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        SFSize sFSize = this.cfsp.cfst;
        SFPoint sFPoint = this.amlx.aae(this.cfsp.cfss, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.ceyv, this.amlx.annr.ceyw), new hvc(this.cfsp.cfsu), new kec(new hpi(this)), new hvd(true), new hva(this.cxe(256)));
        qkv qkv2 = new qkv(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.cfsp.cfsv, this.cfsp.cfsw);
        hus2.aaz(qkv2);
        this.cvzw = qkv2;
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (!bl) {
            this.cvzw = null;
        }
    }

    public void xyc() {
        if (this.cvzw != null) {
            this.cvzw.xyc();
        }
    }
}

