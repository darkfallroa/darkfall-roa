// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class qel
extends nkm {
    final /* synthetic */ SFComponentTargeting cfqf;

    public qel(SFComponentTargeting sFComponentTargeting, nde nde2) {
        this.cfqf = sFComponentTargeting;
        super(nde2);
    }

    @Override
    protected void pxl() {
        if (this.skn() >= this.cfqf.noy().annr.cedt) {
            boolean bl;
            this.skk();
            hry hry2 = this.cfqf.noz().aogf.onn();
            boolean bl2 = this.cfqf.aas(hry2);
            boolean bl3 = this.cfqf.uvh();
            boolean bl4 = bl = this.cfqf.noz().aogf.onr() && (!bl2 || bl3);
            if (!bl) {
                this.cfqf.aspo.bfc(false);
            }
        }
    }
}

