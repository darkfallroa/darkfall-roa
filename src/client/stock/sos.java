// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class sos
implements hgd {
    final /* synthetic */ sog cyrv;

    sos(sog sog2) {
        this.cyrv = sog2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        nem nem2 = this.cyrv.aab(sFResponseBase, this.cyrv.cyqp);
        if (nem2 != null) {
            this.cyrv.cyqq = nem2;
            this.cyrv.csf("Anchor " + this.cyrv.byh(this.cyrv.cyqp) + " ready.\n" + sog.aaa("anchor", nem2) + "\nSelect the object to move, then press Snap.");
        }
    }
}

