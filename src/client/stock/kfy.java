// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

class kfy
implements ndk {
    final /* synthetic */ kfq axzj;

    kfy(kfq kfq2) {
        this.axzj = kfq2;
    }

    @Override
    public void observeEvent() {
        this.axzj.deo(SFClanPoliticsTypes.PEACE_TREATY_CANCEL.ordinal());
    }
}

