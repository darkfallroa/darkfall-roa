// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class kyy
extends kay {
    private List bauw = ner.rzj();
    private kvo baux;
    private kvo bauy;
    private SFVector3 awfa;
    private final SFGuiDarkfall bauz;
    private static final float bava = 1.0f;
    private static SFColorRGBA bavb = new SFColorRGBA(1.0f, 0.6901961f, 0.06666667f, 1.0f);
    private static SFColorRGBA bavc = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);

    public kyy(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint) {
        super(sFGuiDarkfall, null, sFPoint, sFGuiDarkfall.annr.amut);
        this.bauz = sFGuiDarkfall;
    }

    public final void ahz(SFVector3 sFVector3) {
        for (kvo kvo2 : this.bauw) {
            kvo2.ous();
        }
        this.bauw.clear();
        if (this.baux != null) {
            this.baux.ous();
        }
        if (this.bauy != null) {
            this.bauy.ous();
        }
        int n = ((nkh)this.bauz.annr.anlg.ajm((int)1, (int)1)).btxx.W;
        int n2 = ((nkh)this.bauz.annr.anlg.ajm((int)1, (int)1)).btxx.H;
        this.awfa = new SFVector3(sFVector3);
        float f = SFDarkfallConfig.bpkg.x / ((float)n * 1.0f);
        float f2 = SFDarkfallConfig.bpkg.z / ((float)n2 * 1.0f);
        float f3 = (float)this.ovl().W * f;
        float f4 = (float)this.ovl().H * f2;
        SFVector3 sFVector32 = new SFVector3(this.awfa.x - f3 / 2.0f, 0.0f, this.awfa.z + f4 / 2.0f);
        SFVector3 sFVector33 = new SFVector3(this.awfa.x + f3 / 2.0f, 0.0f, this.awfa.z - f4 / 2.0f);
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector32);
        ngk ngk3 = SFDarkfallConfig.ajg(sFVector33);
        for (int i = ngk2.qdc(); i <= ngk3.qdc(); ++i) {
            for (int j = ngk2.qdd(); j <= ngk3.qdd(); ++j) {
                ngk ngk4 = new ngk(i, j);
                nkh nkh2 = kyy.aab(this.bauz, ngk4.qdc(), ngk4.qdd());
                SFVector3 sFVector34 = SFDarkfallConfig.aae(ngk4);
                int n3 = (int)((float)(this.ovl().W / 2) - (this.awfa.x - sFVector34.x) / f);
                int n4 = (int)((float)(this.ovl().H / 2) + (this.awfa.z - sFVector34.z) / f);
                SFSize sFSize = new SFSize((int)((float)nkh2.btxx.W * 1.0f), (int)((float)nkh2.btxx.H * 1.0f));
                kvo kvo3 = new kvo((kbr)this.bauz, null, new SFPoint(n3, n4), sFSize, nkh2);
                kvo3.abi(1.0f, 1.0f);
                kvo3.abw(bavb);
                this.aal(kvo3);
                this.bauw.add(kvo3);
            }
        }
        if (this.bauy == null) {
            this.bauy = new kvo((kbr)this.bauz, null, SFPoint.ZERO, this.ovl(), this.bauz.annr.amuv);
            this.bauy.abw(bavc);
        }
        this.aal(this.bauy);
        if (this.baux == null) {
            SFSize sFSize = this.bauz.annr.amuu.btxx;
            SFPoint sFPoint = new SFPoint((this.ovl().W - sFSize.W) / 2, (this.ovl().H - sFSize.H) / 2);
            this.baux = new kvo((kbr)this.bauz, null, sFPoint, sFSize, this.bauz.annr.amuu);
        }
        this.aal(this.baux);
    }

    private static nkh aab(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        if (n < 0) {
            if (n2 < 0) {
                return sFGuiDarkfall.annr.amvp;
            }
            if (n2 >= SFDarkfallConfig.bpkf.H) {
                return sFGuiDarkfall.annr.amvk;
            }
            return sFGuiDarkfall.annr.amvm;
        }
        if (n >= SFDarkfallConfig.bpkf.W) {
            if (n2 < 0) {
                return sFGuiDarkfall.annr.amvn;
            }
            if (n2 >= SFDarkfallConfig.bpkf.H) {
                return sFGuiDarkfall.annr.amvi;
            }
            return sFGuiDarkfall.annr.amvl;
        }
        if (n2 < 0) {
            return sFGuiDarkfall.annr.amvo;
        }
        if (n2 >= SFDarkfallConfig.bpkf.H) {
            return sFGuiDarkfall.annr.amvj;
        }
        return (nkh)sFGuiDarkfall.annr.anlg.ajm(n2, n);
    }
}

