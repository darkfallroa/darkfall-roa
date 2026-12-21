// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

class sou
implements hgd {
    final /* synthetic */ sog cyrx;

    sou(sog sog2) {
        this.cyrx = sog2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        nem nem2 = this.cyrx.aab(sFResponseBase, this.cyrx.cyqt);
        if (nem2 == null) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        for (int i = 0; i < 3; ++i) {
            float f = 0.5f * (sog.aae(this.cyrx.cyqq.bopt, i) + sog.aae(this.cyrx.cyqq.bopu, i));
            float f2 = 0.5f * (sog.aae(this.cyrx.cyqs.bopt, i) + sog.aae(this.cyrx.cyqs.bopu, i));
            float f3 = 0.5f * (f + f2);
            float f4 = 0.5f * (sog.aae(nem2.bopt, i) + sog.aae(nem2.bopu, i));
            sog.aaa(sFVector3, i, f3 - f4);
        }
        this.cyrx.aag(sFVector3, "Centred " + this.cyrx.byh(this.cyrx.cyqt) + " between " + this.cyrx.byh(this.cyrx.cyqp) + " and " + this.cyrx.byh(this.cyrx.cyqr) + ".");
    }
}

