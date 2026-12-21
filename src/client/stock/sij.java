// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sij
extends hpd {
    private static final SFSize cvxt = new SFSize(340, 100);
    private static final SFPoint cvxu = new SFPoint(300, 400);
    private SFComponentText avxr;
    hla avxx;
    private final ndk cvxv = new sik(this);
    private final ndk cvxw = new sil(this);

    public sij(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "AUTO_EAT_OPTIONS", 4, null);
    }

    @Override
    protected hus mfr() {
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.amlx.anoz, new hvc(nfb.cxuq), new kec(this.cvxv), new hvd(true), new hva(this.cxe(256)));
        kay kay2 = new kay(this.amlx, null, SFPoint.ZERO, cvxt);
        kay2.aal(new kvo((kbr)this.amlx, null, SFPoint.ZERO, cvxt, new nkh(sij.cvxt.W, sij.cvxt.H, "gui/background/background.dds", true, true)));
        SFComponentText sFComponentText = new SFComponentText(this.amlx, null, new SFPoint(12, 8), new SFSize(sij.cvxt.W - 24, 40), this.amlx.awwb, nfb.cxus.fjh());
        kay2.aal(sFComponentText);
        lfr lfr2 = new lfr((kbr)this.amlx, null, new SFPoint(12, 56), new SFSize(75, 32), SFControlButton$Mode.Click, this.amlx.awyx, nfb.brtx.fjh());
        lfr2.pti().aaa(true, this.cvxw);
        kay2.aal(lfr2);
        this.avxr = new SFComponentText(this.amlx, null, new SFPoint(95, 56), new SFSize(sij.cvxt.W - 107, 32), this.amlx.awwb, "");
        kay2.aal(this.avxr);
        this.avxx = new hla(this.amlx, null, SFPoint.ZERO, cvxt, SFGuiDarkfall.anuk, lll.bdbl, this.cvxv);
        SFSize sFSize = cvxt.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(kay2);
        hus2.abk(this.amlx.aae(cvxu, sFSize));
        this.orr();
        return hus2;
    }

    public void orr() {
        if (this.avxr == null) {
            return;
        }
        lmn lmn2 = SFGuiDarkfall.anuk.aaj(lll.cxdo);
        if (lmn2 != null) {
            this.avxr.bdx(nfb.brtz.aad(lmn2.qgx()).fjh());
        } else {
            this.avxr.bdx(nfb.brty.fjh());
        }
    }
}

