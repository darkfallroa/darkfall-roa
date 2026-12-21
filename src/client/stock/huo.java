// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

class huo
implements nds {
    final /* synthetic */ SFGuiDarkfall csfd;
    final /* synthetic */ hun csfe;

    huo(hun hun2, SFGuiDarkfall sFGuiDarkfall) {
        this.csfe = hun2;
        this.csfd = sFGuiDarkfall;
    }

    @Override
    public void cwl(int n) {
        ipi.aab(this.csfd, !ipi.ngq());
        if (this.csfe.aopz != null && this.csfe.aopz.ppu() != null) {
            this.csfe.aopz.ppu().bdx(this.csfe.mpa());
        }
    }
}

