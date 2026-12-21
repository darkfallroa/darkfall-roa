// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jus
extends jup {
    private iia avxq;
    public hus amme;
    private boolean crni;

    public jus(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, 128);
    }

    @Override
    protected hus mfr() {
        this.crni = this.amlx.crii.xuw();
        hvf hvf2 = this.crni ? this.amlx.crht : this.amlx.anps;
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new kea[0]);
        kay kay2 = new kay(this.amlx, null, SFPoint.ZERO, SFSize.btwg);
        hus2.aaz(kay2);
        this.amme = hus2;
        return hus2;
    }

    public void aaf(SFPoint sFPoint, int n) {
        if (!this.mfm()) {
            this.mfo();
        }
        if (this.crni) {
            this.aag(sFPoint, n);
            return;
        }
        if (sFPoint != null) {
            this.amme.abk(sFPoint);
        }
        this.amme.ahm(32 * (n + 1) + 21, 48);
    }

    private void aag(SFPoint sFPoint, int n) {
        kkv kkv2 = this.amme.pcz().axud;
        SFSize sFSize = sex.aab(true, 32 * (n + 1) + 21, 48);
        if (sFPoint != null) {
            int n2 = sFPoint.X;
            int n3 = sFPoint.Y + this.amlx.anps.aorp.axdw.axud.pin();
            this.amme.ahl(n2 - kkv2.pim(), n3 - (sFSize.H - kkv2.pip() - ihr.aqhq.H));
        } else {
            this.amme.ahl(this.amme.ovm().X, this.amme.ovm().Y + this.amme.ovu() - sFSize.H);
        }
        this.amme.aak(sFSize);
        this.yoe();
    }

    private void yoe() {
        if (!this.crni || this.avxq == null || !this.avxq.ouu()) {
            return;
        }
        kkv kkv2 = this.amme.pcz().axud;
        int n = this.amme.ovu() - kkv2.pin() - kkv2.pip();
        this.avxq.ahl(-ihr.aqhp.H, n + ihr.aqhp.W - this.avxq.ovu());
    }

    @Override
    public void aad(HotbarEntry hotbarEntry) {
        if (hotbarEntry == null) {
            return;
        }
        kay kay2 = (kay)this.mfl().pcu();
        if (this.avxq != null && this.avxq.ouu()) {
            this.avxq.ous();
        }
        this.avxq = this.aae(hotbarEntry);
        kay2.aal(this.avxq);
        this.yoe();
        this.yof();
    }

    @Override
    iia aae(HotbarEntry hotbarEntry) {
        return new iia(this.amlx, null, new SFPoint(0, 0), hotbarEntry, this, 2, false, this.crni);
    }

    @Override
    public void aaf(HotbarEntry hotbarEntry) {
        if (this.avxq != null && this.avxq.ouu()) {
            this.avxq.ous();
        }
        this.avxq = this.aae(hotbarEntry);
        kay kay2 = (kay)this.mfl().pcu();
        kay2.aal(this.avxq);
        this.aaf(null, hotbarEntry.nyn().size());
        this.yof();
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        this.yof();
    }

    public void ycs() {
        if (this.mfm() && this.avxq != null && this.avxq.ouu()) {
            this.avxq.ycs();
        }
    }

    private void yof() {
        this.amlx.anse.fnb(this.amlx.xuh());
    }

    public iia ors() {
        return this.avxq;
    }
}

