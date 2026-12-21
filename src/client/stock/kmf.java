// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanHoldingsTab;
import spenefett.util.SFGUID;

public class kmf
implements ndk {
    final /* synthetic */ SFGUID cgac;
    final /* synthetic */ SFComponentClanHoldingsTab azdh;

    public kmf(SFComponentClanHoldingsTab sFComponentClanHoldingsTab, SFGUID sFGUID) {
        this.azdh = sFComponentClanHoldingsTab;
        this.cgac = sFGUID;
    }

    @Override
    public void observeEvent() {
        this.azdh.bqf(this.cgac);
    }
}

