// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qnz
extends kay {
    private kvo ayux;
    private final List cghd;
    private final float[] cghe;
    private final float[] cghf;
    private final List clib;
    final /* synthetic */ SFComponentClanRoster cghg;

    public qnz(SFComponentClanRoster sFComponentClanRoster, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cghg = sFComponentClanRoster;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cghd = new ArrayList();
        this.cghe = new float[]{0.0f, 0.3f, 0.48f, 0.7f, 0.83f};
        this.cghf = new float[]{0.3f, 0.18f, 0.22f, 0.13f, 0.17f};
        this.clib = new ArrayList();
        this.ayux = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.ayux);
        this.ayux.abw(sjj.cwcx);
        this.cdo(nfb.cgoj.fjh());
        this.cdo(nfb.cgok.fjh());
        this.cdo(nfb.cgol.fjh());
        this.cdo(nfb.cgom.fjh());
        this.cdo(nfb.cgon.fjh());
    }

    @Override
    public void lyq() {
        SFPoint sFPoint = this.ovk();
        for (int i = 0; i < this.cghd.size(); ++i) {
            int n = (int)((float)this.ovt() * this.cghe[i]);
            int n2 = (int)((float)this.ovt() * this.cghf[i]);
            if (sFPoint.X < n || sFPoint.X >= n + n2) continue;
            this.cghg.esp(i);
            return;
        }
        super.lyq();
    }

    public void ach(int n, boolean bl) {
        for (int i = 0; i < this.cghd.size() && i < this.clib.size(); ++i) {
            Object object = (String)this.clib.get(i);
            if (i == n) {
                object = (String)object + (bl ? " v" : " ^");
            }
            ((SFComponentText)this.cghd.get(i)).bdx((String)object);
        }
    }

    private void cdo(String string) {
        int n = this.cghd.size();
        this.clib.add(string);
        SFComponentText sFComponentText = new SFComponentText(this.cghg.cgdq, "text", new SFPoint((int)((float)this.ovt() * this.cghe[n]), 0), new SFSize((int)((float)this.ovt() * this.cghf[n]), this.ovu()), this.cghg.cgdq.annq, string);
        this.aal(sFComponentText);
        this.cghd.add(sFComponentText);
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
        for (int i = 0; i < this.cghd.size(); ++i) {
            ((SFComponentText)this.cghd.get(i)).ddu((int)((float)this.ovt() * this.cghe[i]));
            ((SFComponentText)this.cghd.get(i)).ddw((int)((float)this.ovt() * this.cghf[i]));
        }
    }

    public void ejs(int n) {
        this.ddw(n);
        this.moy();
    }
}

