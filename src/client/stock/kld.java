// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;

class kld
implements ndk {
    final /* synthetic */ kkw ayzt;

    kld(kkw kkw2) {
        this.ayzt = kkw2;
    }

    @Override
    public void observeEvent() {
        if (this.ayzt.Gender == 0) {
            this.ayzt.bay(nfb.brxy.fjh());
            return;
        }
        this.ayzt.aqet = this.ayzt.amkp.aaa(nfb.brxz.aad(SFDarkfallConstants.aav(this.ayzt.Gender), new nly(this.ayzt.zqq[this.ayzt.aoyf])).fjh(), nfb.brya.fjh(), new kuw[]{kkw.ayze, kkw.ayzf}, null, kkw.ayze, kkw.ayzf, this.ayzt.ayzb);
    }
}

