// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentClanHoldingsTab;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qmt
extends kay {
    private kvo ayux;
    private final List cgal;
    private final float[] cgam;
    private final float[] cgan;
    final /* synthetic */ SFComponentClanHoldingsTab cgao;

    public qmt(SFComponentClanHoldingsTab sFComponentClanHoldingsTab, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cgao = sFComponentClanHoldingsTab;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cgal = new ArrayList();
        this.cgam = new float[]{0.0f, 0.22f, 0.34f, 0.52f, 0.68f, 0.86f};
        this.cgan = new float[]{0.22f, 0.12f, 0.18f, 0.16f, 0.18f, 0.14f};
        this.ayux = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.ayux);
        this.ayux.abw(sjj.cwcx);
        this.cdo(nfb.cgrj.fjh());
        this.cdo(nfb.cgrk.fjh());
        this.cdo(nfb.cgrl.fjh());
        this.cdo(nfb.cgrm.fjh());
        this.cdo(nfb.cgrn.fjh());
        this.cdo(nfb.cgro.fjh());
    }

    private void cdo(String string) {
        int n = this.cgal.size();
        SFComponentText sFComponentText = new SFComponentText(this.cgao.anzq, "text", new SFPoint((int)((float)this.ovt() * this.cgam[n]), 0), new SFSize((int)((float)this.ovt() * this.cgan[n]), this.ovu()), this.cgao.anzq.annq, string);
        this.aal(sFComponentText);
        this.cgal.add(sFComponentText);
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
        for (int i = 0; i < this.cgal.size(); ++i) {
            ((SFComponentText)this.cgal.get(i)).ddu((int)((float)this.ovt() * this.cgam[i]));
            ((SFComponentText)this.cgal.get(i)).ddw((int)((float)this.ovt() * this.cgan[i]));
        }
    }

    public void ejs(int n) {
        this.ddw(n);
        this.moy();
    }
}

