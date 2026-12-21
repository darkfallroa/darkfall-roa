// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class sok
implements Runnable {
    final /* synthetic */ SFResponseBase cyrh;
    final /* synthetic */ Object cyri;
    final /* synthetic */ soj cyrj;

    sok(soj soj2, SFResponseBase sFResponseBase, Object object) {
        this.cyrj = soj2;
        this.cyrh = sFResponseBase;
        this.cyri = object;
    }

    @Override
    public void run() {
        this.cyrj.cyrg.aaa(this.cyrh, this.cyri);
    }
}

