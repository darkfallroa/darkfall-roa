// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

class kfx
implements ndk {
    final /* synthetic */ kfq axzi;

    kfx(kfq kfq2) {
        this.axzi = kfq2;
    }

    @Override
    public void observeEvent() {
        this.axzi.deo(SFClanPoliticsTypes.PEACE_TREATY_OFFER.ordinal());
    }
}

