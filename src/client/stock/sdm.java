// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sdm {
    private final int curu;
    private final kvo curv;
    private final SFComponentText curw;

    public sdm(iwr iwr2, kay kay2, SFPoint sFPoint, int n, int n2, SFColorRGBA sFColorRGBA) {
        int n3;
        nkh nkh2;
        kvo kvo2 = iwr2.aab(sFPoint, new SFSize(48, 48), iwr2.anzq.annr.amuq);
        kay2.aal(kvo2);
        hry hry2 = hry.cxk(n2);
        nkh nkh3 = nkh2 = hry2 != null ? hry2.fja() : null;
        if (nkh2 != null && nkh2.btxx != null && nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
            n3 = 40;
            float f = Math.min((float)n3 / (float)nkh2.btxx.W, (float)n3 / (float)nkh2.btxx.H);
            int n4 = Math.max(1, Math.round((float)nkh2.btxx.W * f));
            int n5 = Math.max(1, Math.round((float)nkh2.btxx.H * f));
            kvo kvo3 = iwr2.aab(new SFPoint(sFPoint.X + (48 - n4) / 2, sFPoint.Y + (48 - n5) / 2), new SFSize(n4, n5), nkh2);
            kay2.aal(kvo3);
        }
        n3 = sFPoint.X + 48 + 8;
        this.curu = n - 48 - 8;
        SFComponentText sFComponentText = new SFComponentText(iwr2.anzq, null, new SFPoint(n3, sFPoint.Y), new SFSize(this.curu, 20), iwr2.anzq.awvu, SFResourceConstants.brt(n2));
        kay2.aal(sFComponentText);
        SFPoint sFPoint2 = new SFPoint(n3, sFPoint.Y + 48 - 22);
        kvo kvo4 = new kvo((kbr)iwr2.anzq, null, sFPoint2, new SFSize(this.curu, 22), iwr2.anzq.annr.awhl);
        kvo4.abw(sjj.cwcx);
        kay2.aal(kvo4);
        this.curv = new kvo((kbr)iwr2.anzq, null, sFPoint2, new SFSize(0, 22), iwr2.anzq.annr.awhl);
        this.curv.abw(sFColorRGBA);
        kay2.aal(this.curv);
        this.curw = new SFComponentText(iwr2.anzq, null, sFPoint2, new SFSize(this.curu, 22), iwr2.anzq.awwd, "");
        kay2.aal(this.curw);
    }

    public void aan(int n, int n2, String string) {
        float f = n2 > 0 ? Math.min(1.0f, (float)n / (float)n2) : 0.0f;
        this.curv.ddw(Math.round((float)this.curu * f));
        this.curw.bdx(string);
    }
}

