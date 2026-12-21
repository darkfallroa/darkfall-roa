// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class qmr
extends kay {
    private kvo ayux;
    private final List cfyl;
    private final float[] cfym;
    private final float[] cfyn;
    final /* synthetic */ klo cfyo;

    qmr(klo klo2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cfyo = klo2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cfyl = new ArrayList();
        this.cfym = new float[]{0.0f, 0.5f};
        this.cfyn = new float[]{0.5f, 0.5f};
        this.ayux = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.ayux);
        this.ayux.abw(sjj.cwcx);
        this.cdo(nfb.bsfj.fjh());
        this.cdo(nfb.bsfk.fjh());
    }

    private void cdo(String string) {
        int n = this.cfyl.size();
        SFComponentText sFComponentText = new SFComponentText(this.cfyo.azao, "text", new SFPoint((int)((float)this.ovt() * this.cfym[n]), 0), new SFSize((int)((float)this.ovt() * this.cfyn[n]), this.ovu()), this.cfyo.azao.annq, string);
        this.aal(sFComponentText);
        this.cfyl.add(sFComponentText);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.moy();
    }

    void moy() {
        if (this.ayux != null) {
            this.ayux.aak(this.ovl());
        }
        for (int i = 0; i < this.cfyl.size(); ++i) {
            ((SFComponentText)this.cfyl.get(i)).ddu((int)((float)this.ovt() * this.cfym[i]));
            ((SFComponentText)this.cfyl.get(i)).ddw((int)((float)this.ovt() * this.cfyn[i]));
        }
    }

    void ejs(int n) {
        this.ddw(n);
        this.moy();
    }
}

