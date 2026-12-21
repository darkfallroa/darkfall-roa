// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanHoldingsTab;
import spenefett.util.SFGUID;

public class kme
implements ndk {
    final /* synthetic */ SFGUID cgab;
    final /* synthetic */ SFComponentClanHoldingsTab azdg;

    public kme(SFComponentClanHoldingsTab sFComponentClanHoldingsTab, SFGUID sFGUID) {
        this.azdg = sFComponentClanHoldingsTab;
        this.cgab = sFGUID;
    }

    @Override
    public void observeEvent() {
        this.azdg.bqe(this.cgab);
    }
}

