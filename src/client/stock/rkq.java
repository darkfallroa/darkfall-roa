// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class rkq
implements Runnable {
    final /* synthetic */ SFGUID cnlu;
    final /* synthetic */ SFGUID cnlv;
    final /* synthetic */ SFGUID cnlw;
    final /* synthetic */ int cnlx;
    final /* synthetic */ cho cnly;

    rkq(cho cho2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n) {
        this.cnly = cho2;
        this.cnlu = sFGUID;
        this.cnlv = sFGUID2;
        this.cnlw = sFGUID3;
        this.cnlx = n;
    }

    @Override
    public void run() {
        this.cnly.aaa(this.cnlu, this.cnlv, this.cnlw, this.cnlx);
    }
}

