// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsn
implements ndf {
    static final /* synthetic */ boolean cgzd;
    final /* synthetic */ SFGuiManagerDarkfall cgze;

    public hsn(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.cgze = sFGuiManagerDarkfall;
    }

    public void aaa(eug eug2) {
        if (!cgzd && !SFGuiManagerDarkfall.aam(this.cgze)) {
            throw new AssertionError();
        }
        if (this.cgze.aoit != null) {
            this.cgze.aoit.aaa(eug2.edw, eug2.agbl, eug2.agbm);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eug)object);
    }

    static {
        cgzd = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

