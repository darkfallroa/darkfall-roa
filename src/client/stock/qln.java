// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class qln
extends nkm {
    final /* synthetic */ SFComponentTargeting cjqa;

    public qln(SFComponentTargeting sFComponentTargeting, nde nde2) {
        this.cjqa = sFComponentTargeting;
        super(nde2);
    }

    @Override
    protected void pxl() {
        double d;
        if (!this.cjqa.Initialized) {
            return;
        }
        if (!this.cjqa.ceee.isEmpty()) {
            this.cjqa.uvk();
        }
        if ((d = this.cjqa.noy().axkj.ryj()) - this.cjqa.ceef >= 0.5) {
            this.cjqa.ceef = d;
            this.cjqa.noz().aogf.uvq();
        }
    }
}

