// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class jyv
implements ndk {
    final /* synthetic */ kdw[] cftk;
    final /* synthetic */ int cftl;
    final /* synthetic */ SFGUID cftm;
    final /* synthetic */ jyt awgp;

    jyv(jyt jyt2, kdw[] kdwArray, int n, SFGUID sFGUID) {
        this.awgp = jyt2;
        this.cftk = kdwArray;
        this.cftl = n;
        this.cftm = sFGUID;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.cftk[0].pcu();
        if (kup2.poq() != jyt.cfth) {
            return;
        }
        this.awgp.abf(this.cftl, this.cftm);
    }
}

