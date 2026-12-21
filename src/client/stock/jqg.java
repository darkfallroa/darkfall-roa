// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jqg {
    private final njj avmk;
    private final SFGuiManagerDarkfall avml;
    private List assw = ner.rzj();
    private SFGUID afs;
    private final ndf avmm = new jqh(this);
    private final ndf avmn = new jqi(this);

    public jqg(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.avml = sFGuiManagerDarkfall;
        this.avmk = njj2;
        this.avmk.btpz.aab(true, fqb.class, this.avmn);
        this.avmk.btpz.aab(true, fqe.class, this.avmm);
    }

    public void dispose() {
        if (!this.assw.isEmpty()) {
            this.dda(-1);
        }
        this.avmk.btpz.aab(false, fqb.class, this.avmn);
        this.avmk.btpz.aab(false, fqe.class, this.avmm);
    }

    void aaa(fqe fqe2) {
        if (this.avml.mkz() == null || this.avml.mkz().antp.mfm() || !this.assw.isEmpty()) {
            return;
        }
        for (int i = 0; i < fqe2.ahye.length; ++i) {
            hul hul2 = new hul(fqe2, i);
            this.assw.add(hul2);
        }
        this.afs = fqe2.aej();
        this.avml.mkz().antp.mfo();
    }

    void aaa(fqb fqb2) {
        if (this.avml.mkz() == null || this.avml.mkz().antp.mfm() || !this.assw.isEmpty()) {
            fqc fqc2 = (fqc)this.avmk.btqa.atl(2578);
            fqc2.aal(fqb2.ess());
            fqc2.bfa(fqb2.aej());
            fqc2.yuo = null;
            this.avmk.btqb.aah(fqc2);
            return;
        }
        for (int i = 0; i < fqb2.aghe.length; ++i) {
            hul hul2 = new hul(fqb2, i);
            this.assw.add(hul2);
        }
        this.afs = fqb2.aej();
        this.avml.mkz().antp.mfo();
    }

    public int ooa() {
        return this.assw.size();
    }

    public hul dcz(int n) {
        return (hul)this.assw.get(n);
    }

    public void dda(int n) {
        if (this.afs == null) {
            nhv.aav(5, "SFManagerForTeleportationChamber", "citySelected(): No current request");
            return;
        }
        fqc fqc2 = (fqc)this.avmk.btqa.atl(2578);
        fqc2.aal(net.bpct);
        fqc2.bfa(this.afs);
        fqc2.yuo = n < 0 || n >= this.ooa() ? null : this.dcz((int)n).lms;
        this.avmk.btqb.aah(fqc2);
        this.assw.clear();
        this.afs = null;
    }
}

