// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentClanCreationForm;
import spenefett.util.SFPoint;

public class qzi
implements ndk {
    final /* synthetic */ SFComponentBrowseClans ckhi;

    public qzi(SFComponentBrowseClans sFComponentBrowseClans) {
        this.ckhi = sFComponentBrowseClans;
    }

    @Override
    public void observeEvent() {
        this.ckhi.aal(new SFComponentClanCreationForm(this.ckhi.axwn, null, new SFPoint(0, 0), this.ckhi.pdu().ajy(0, 50)));
    }
}

