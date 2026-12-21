// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class sot
implements hgd {
    final /* synthetic */ sog cyrw;

    sot(sog sog2) {
        this.cyrw = sog2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        nem nem2 = this.cyrw.aab(sFResponseBase, this.cyrw.cyqr);
        if (nem2 != null) {
            this.cyrw.cyqs = nem2;
            this.cyrw.csf("Anchor B " + this.cyrw.byh(this.cyrw.cyqr) + " ready. " + sog.aaa("B", nem2) + " -- now select the object to place and press Centre between A and B.");
        }
    }
}

