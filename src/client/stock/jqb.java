// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class jqb {
    public static final nhw avlm = hhq.akxy;
    private final njj avln;
    final nfo avlo = new nfo();
    private final nfo avlp = new nfo();
    private final nfo ceeo = new nfo();
    private final ndf avlq = new jqc(this);
    boolean avlr;
    afm[] avls;
    hry avlt;
    float avlu;
    boolean avlv;
    ngt ahyc;
    SFGUID acji;
    bab[] ceeq = new bab[0];
    float azgj;
    long cfse;
    private boolean avlw = false;
    private nkj pdn;
    private double pdk = 0.0;
    private double jjk = 0.0;

    public final boolean aac(fjg fjg2) {
        SFGUID sFGUID = fjg2.aej();
        if (this.acji == null || sFGUID == null || !this.acji.equals(sFGUID)) {
            return false;
        }
        this.ceeq = fjg2.ahna != null ? fjg2.ahna : new bab[]{};
        this.ceeo.say();
        return true;
    }

    public jqb(njj njj2) {
        this.avln = njj2;
        this.bal(true);
    }

    public void doTick(SFGameTime sFGameTime) {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return;
        }
        if (this.pdk > 0.0 && this.jjk > 0.0) {
            SFGuiManagerDarkfall.aoff.mkz().mgw().nau().acq(sFGameTime);
        }
    }

    public void beo(boolean bl) {
        this.avlw = bl;
        this.avlp.say();
    }

    public boolean oni() {
        return this.avlw;
    }

    public void setStartTime(double d) {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return;
        }
        this.jjk = d;
        SFGuiManagerDarkfall.aoff.mkz().mgw().nau().setStartTime(this.jjk);
    }

    public void ady(double d) {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return;
        }
        this.pdk = d;
        SFGuiManagerDarkfall.aoff.mkz().mgw().nau().ahe(d);
    }

    public double jak() {
        return this.pdk;
    }

    public nkj onj() {
        return this.pdn;
    }

    public void dispose() {
        this.bal(false);
        assert (this.avlo.saz());
        assert (this.ceeo.saz());
    }

    public final ndi onk() {
        return this.avlo;
    }

    public nfo onl() {
        return this.avlp;
    }

    public final afm[] onm() {
        return this.avls;
    }

    public final hry onn() {
        return this.avlt;
    }

    public final boolean ono() {
        return this.avlv;
    }

    public ngt onp() {
        return this.ahyc;
    }

    public final float vce() {
        if (this.azgj <= 0.0f) {
            return 0.0f;
        }
        float f = (float)(System.currentTimeMillis() - this.cfse) / 1000.0f;
        float f2 = this.azgj - f;
        return f2 > 0.0f ? f2 : 0.0f;
    }

    public final float onq() {
        return this.avlu;
    }

    public final boolean onr() {
        return this.avlr;
    }

    public final ndi uvm() {
        return this.ceeo;
    }

    public final bab[] uvn() {
        return this.ceeq;
    }

    public final boolean uvo() {
        return this.acji != null;
    }

    public final SFGUID uvp() {
        return this.acji;
    }

    public final void uvq() {
        if (this.acji == null) {
            return;
        }
        avlm.brn("[MIL-REQUEST] sending to TargetGUID=" + String.valueOf(this.acji));
        this.avln.btqb.aah(fjf.aae(this.avln.btqa, this.acji));
    }

    private void bal(boolean bl) {
        this.avln.btpz.aab(bl, fqa.class, this.avlq);
    }
}

