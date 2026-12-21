// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFSize;

class hxs
extends kai {
    final /* synthetic */ hxr apar;

    hxs(hxr hxr2, kpf kpf2, now now2, boolean bl) {
        this.apar = hxr2;
        super(kpf2, now2, bl);
    }

    @Override
    public void mal() {
        super.mal();
        SFSize sFSize = this.apar.amlx.annr.amya;
        sFSize = sFSize.aau(jyh.aah((SFGuiDarkfall)this.apar.amlx).aorp.axdw.axud.piq());
        this.apar.apaq.aak(sFSize);
    }
}

