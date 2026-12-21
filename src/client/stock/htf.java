// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class htf
implements ndf {
    final /* synthetic */ SFGuiManagerDarkfall crkv;

    public htf(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.crkv = sFGuiManagerDarkfall;
    }

    public void aab(fps fps2) {
        if (this.crkv.aois != null) {
            ((SFGuiDarkfall)this.crkv.aois).aaa(fps2);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fps)object);
    }
}

