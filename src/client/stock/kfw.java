// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

class kfw
implements ndk {
    final /* synthetic */ kfq axzh;

    kfw(kfq kfq2) {
        this.axzh = kfq2;
    }

    @Override
    public void observeEvent() {
        if (this.axzh.axyh == null || this.axzh.axvx == null) {
            return;
        }
        kup kup2 = (kup)this.axzh.axyh.pcu();
        boolean bl = kup2.poq() == kfq.axyf;
        this.axzh.axyh = null;
        if (bl) {
            this.axzh.deo(SFClanPoliticsTypes.ENEMY.ordinal());
        } else {
            this.axzh.anzq.mfz().aofz.bki(this.axzh.axvx.autk);
        }
    }
}

