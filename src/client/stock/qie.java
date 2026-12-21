// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class qie
implements ndk {
    final /* synthetic */ SFGuiDarkfall cgys;

    public qie(SFGuiDarkfall sFGuiDarkfall) {
        this.cgys = sFGuiDarkfall;
    }

    @Override
    public void observeEvent() {
        this.cgys.axkj.rym().aaa(false, this.cgys.crir);
        hxi hxi2 = this.cgys.criq;
        this.cgys.criq = null;
        if (hxi2 != null && hxi2 == this.cgys.anwi) {
            hxi2.ovx();
            hxi2.owt();
        }
    }
}

