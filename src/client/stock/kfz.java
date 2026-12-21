// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

class kfz
implements ndk {
    final /* synthetic */ kfq axzk;

    kfz(kfq kfq2) {
        this.axzk = kfq2;
    }

    @Override
    public void observeEvent() {
        this.axzk.deo(SFClanPoliticsTypes.PEACE_TREATY_ACCEPT.ordinal());
    }
}

