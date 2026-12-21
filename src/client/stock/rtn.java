// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFTutorialTopics;

class rtn
implements nds {
    final /* synthetic */ SFGuiDarkfall crdv;
    final /* synthetic */ SFTutorialTopics crdw;

    rtn(hmb hmb2, SFGuiDarkfall sFGuiDarkfall, SFTutorialTopics sFTutorialTopics) {
        this.crdv = sFGuiDarkfall;
        this.crdw = sFTutorialTopics;
    }

    @Override
    public void cwl(int n) {
        this.crdv.aab(this.crdw);
    }
}

