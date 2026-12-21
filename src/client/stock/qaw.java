// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class qaw {
    final SFGuiManagerDarkfall ccuf;
    private final njj ccug;
    final nfr ccuh = new nfr();
    qae ccui = null;
    private final ndf ccuj = new qax(this);

    public qaw(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.ccuf = sFGuiManagerDarkfall;
        this.ccug = njj2;
        this.ccug.btpz.aab(true, qae.class, this.ccuj);
    }

    public void dispose() {
        this.ccug.btpz.aab(false, qae.class, this.ccuj);
    }

    public qae uml() {
        return this.ccui;
    }

    public nfr umj() {
        return this.ccuh;
    }

    public void bpc(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        qag qag2 = (qag)this.ccug.btqa.atl(34566);
        qag2.aal(this.ccuf.bcan);
        qag2.bfa(net.dgh);
        qag2.lms = sFGUID;
        this.ccug.btqb.aah(qag2);
    }

    public void abr(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return;
        }
        qad qad2 = (qad)this.ccug.btqa.atl(34567);
        qad2.aal(this.ccuf.bcan);
        qad2.bfa(net.dgh);
        qad2.lms = sFGUID;
        qad2.Enabled = bl;
        this.ccug.btqb.aah(qad2);
    }

    public void bxy(SFGUID sFGUID) {
        rsk rsk2 = (rsk)this.ccug.btqa.atl(34570);
        rsk2.aal(this.ccuf.bcan);
        rsk2.bfa(net.dgh);
        rsk2.dbz = null;
        rsk2.esz = null;
        rsk2.lms = sFGUID;
        this.ccug.btqb.aah(rsk2);
    }
}

