// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentClanCreationForm;

public class kfp
implements ndk {
    final /* synthetic */ SFComponentClanCreationForm axyd;

    public kfp(SFComponentClanCreationForm sFComponentClanCreationForm) {
        this.axyd = sFComponentClanCreationForm;
    }

    @Override
    public void observeEvent() {
        if (this.axyd.clhf) {
            return;
        }
        String string = this.axyd.axxn.barz.mvl();
        if (string == null || string.trim().length() == 0) {
            return;
        }
        Set set2 = this.axyd.axxr != null ? this.axyd.axxr.vmv() : null;
        this.axyd.clhf = true;
        this.axyd.bvj(false);
        this.axyd.pdz();
        this.axyd.anzq.mfz().aofz.aaa(string.trim(), set2);
    }
}

