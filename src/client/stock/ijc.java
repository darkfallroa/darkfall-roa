// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class ijc
implements kag {
    public final SFGuiDarkfall aqml;
    public final lmr aqmm;
    public final lmm aqmn;
    public final nlg aqmo;
    public final ndk aqmp;

    public ijc(SFGuiDarkfall sFGuiDarkfall, lmr lmr2, lmm lmm2, nlg nlg2, ndk ndk2) {
        this.aqml = sFGuiDarkfall;
        this.aqmm = lmr2;
        this.aqmn = lmm2;
        this.aqmo = nlg2;
        this.aqmp = ndk2;
    }

    @Override
    public String mth() {
        return this.aqmo.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        hla hla2 = new hla(this.aqml, null, sFPoint, sFSize, this.aqmm, this.aqmn, this.aqmp);
        return hla2;
    }
}

