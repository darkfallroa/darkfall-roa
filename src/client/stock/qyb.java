// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qyb
implements ndk {
    final /* synthetic */ qjr cstu;
    final /* synthetic */ qjl cstv;
    final /* synthetic */ kvo cstw;
    final /* synthetic */ int cstx;
    final /* synthetic */ int csty;
    final /* synthetic */ SFComponentAbilitiesListPanel cjzw;

    public qyb(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel, qjr qjr2, qjl qjl2, kvo kvo2, int n, int n2) {
        this.cjzw = sFComponentAbilitiesListPanel;
        this.cstu = qjr2;
        this.cstv = qjl2;
        this.cstw = kvo2;
        this.cstx = n;
        this.csty = n2;
    }

    @Override
    public final void observeEvent() {
        boolean bl;
        boolean bl2 = bl = this.cstu.cfin == this.cjzw.cfer;
        if (this.cstv.own() && !bl) {
            this.cjzw.aab(this.cstw, SFComponentAbilitiesListPanel.cfdq);
        } else {
            this.cjzw.akz(this.cstx, this.csty);
        }
    }
}

