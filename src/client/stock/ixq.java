// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class ixq
implements ndk {
    final /* synthetic */ SFComponentTargeting asqb;

    public ixq(SFComponentTargeting sFComponentTargeting) {
        this.asqb = sFComponentTargeting;
    }

    @Override
    public void observeEvent() {
        this.asqb.buh(this.asqb.cjpt != null && this.asqb.cjpu != null && SFClientStateInfo.kaj().aeh(this.asqb.cjpt, this.asqb.cjpu));
    }
}

