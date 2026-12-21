// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentClanManagement;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qmw
extends kay {
    private kvo ayux;
    private final List cgbw;
    private final float[] cgbx;
    private final float[] cgby;
    final /* synthetic */ SFComponentClanManagement cgbz;

    public qmw(SFComponentClanManagement sFComponentClanManagement, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cgbz = sFComponentClanManagement;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cgbw = new ArrayList();
        this.cgbx = new float[]{0.0f, 0.35f, 0.6f, 0.8f};
        this.cgby = new float[]{0.35f, 0.25f, 0.2f, 0.2f};
        this.ayux = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.ayux);
        this.ayux.abw(sjj.cwcx);
        this.cdo(nfb.brzz.fjh());
        this.cdo(nfb.brzy.fjh());
        this.cdo(nfb.bsab.fjh());
        this.cdo(nfb.bsaa.fjh());
    }

    private void cdo(String string) {
        int n = this.cgbw.size();
        SFComponentText sFComponentText = new SFComponentText(this.cgbz.anzq, "text", new SFPoint((int)((float)this.ovt() * this.cgbx[n]), 0), new SFSize((int)((float)this.ovt() * this.cgby[n]), this.ovu()), this.cgbz.anzq.annq, string);
        this.aal(sFComponentText);
        this.cgbw.add(sFComponentText);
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
        for (int i = 0; i < this.cgbw.size(); ++i) {
            ((SFComponentText)this.cgbw.get(i)).ddu((int)((float)this.ovt() * this.cgbx[i]));
            ((SFComponentText)this.cgbw.get(i)).ddw((int)((float)this.ovt() * this.cgby[i]));
        }
    }

    public void ejs(int n) {
        this.ddw(n);
        this.moy();
    }
}

