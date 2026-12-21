// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFSize;

class hxv
extends kai {
    final /* synthetic */ hxu apav;

    hxv(hxu hxu2, kpf kpf2, now now2, boolean bl) {
        this.apav = hxu2;
        super(kpf2, now2, bl);
    }

    @Override
    public void mal() {
        super.mal();
        SFSize sFSize = this.apav.amlx.annr.amya;
        sFSize = sFSize.aau(jyh.aah((SFGuiDarkfall)this.apav.amlx).aorp.axdw.axud.piq());
        this.apav.apau.aak(sFSize);
    }
}

