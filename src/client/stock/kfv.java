// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

class kfv
implements ndk {
    final /* synthetic */ kfq axzg;

    kfv(kfq kfq2) {
        this.axzg = kfq2;
    }

    @Override
    public void observeEvent() {
        if (this.axzg.axvx == null || this.axzg.axyv == null) {
            return;
        }
        if (this.axzg.axyx != null && this.axzg.axyx.pjr()) {
            return;
        }
        int n = this.axzg.axyv.bbks.pca();
        if (n == SFClanPoliticsTypes.ENEMY.ordinal()) {
            this.axzg.axyh = this.axzg.anzq.aaa(nfb.bshc.fjh(), nfb.bshd.aad(new nly(this.axzg.axvx.amo), new nly(Integer.toString(25000))).fjh(), new kuw[]{kfq.axyf, kfq.axyg}, null, kfq.axyf, kfq.axyg, this.axzg.axyl);
        } else {
            this.axzg.deo(n);
        }
    }
}

