// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qau {
    final SFGuiManagerDarkfall cctz;
    private final njj ccua;
    final nfr ccub = new nfr();
    qah ccuc = null;
    private final ndf ccud = new qav(this);
    private final ndk cvjr = new sga(this);

    public qau(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.cctz = sFGuiManagerDarkfall;
        this.ccua = njj2;
        this.ccua.btpz.aab(true, qah.class, this.ccud);
        if (this.cctz.aofz != null) {
            this.cctz.aofz.oef().aaa(true, this.cvjr);
        }
    }

    public void dispose() {
        this.ccua.btpz.aab(false, qah.class, this.ccud);
        if (this.cctz.aofz != null) {
            this.cctz.aofz.oef().aaa(false, this.cvjr);
        }
    }

    public qah umk() {
        return this.ccuc;
    }

    public nfr umj() {
        return this.ccub;
    }
}

