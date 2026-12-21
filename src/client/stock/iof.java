// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iof
extends lay {
    private final ndk argi = new iog(this);
    private final ndk argj = new ioh(this);
    private final ndk argk = new ioi(this);
    private final ndk argl = new ioj(this);
    ndp argm;
    ndp argn;
    ndp argo;
    protected final nky argp = new nky();
    protected final kzo argq;
    protected final htr argr;
    protected SFGuiDarkfall anzq;
    protected lev aqdc;
    protected laz aqdd;
    private boolean args = false;
    private int[] argt;

    public iof(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, htr htr2, boolean bl, int[] nArray, ndp ndp2, ndp ndp3, ndp ndp4, int[] nArray2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.argr = htr2;
        this.args = bl;
        this.argt = nArray;
        this.argm = ndp2;
        this.argn = ndp3;
        this.argo = ndp4;
        SFRectangle sFRectangle = this.getClientRect();
        sFRectangle.setSize(sFRectangle.getSize().aav(new SFSize(26, 90)));
        this.aqdc = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), this.oxx(), sFGuiDarkfall.axad);
        this.aal(this.aqdc);
        this.aqdd = new laz(sFGuiDarkfall, null, new SFPoint(1, 1), SFSize.btwg, sFGuiDarkfall.axac);
        this.aqdc.pvk().ouf().aaa(this.aqdd);
        kzr kzr2 = new kzr(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awuc, sFGuiDarkfall.annr.awhl);
        this.argq = new kzo(sFGuiDarkfall, null, new SFPoint(0, 0), sFRectangle.getSize(), kzr2, this.argp, nArray2);
        this.aqdd.aal(this.argq);
        this.aqdd.ddw(this.oxx().W - 20);
        this.aqdd.ddx(sFRectangle.H);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.mzm();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzw() {
        this.aqdc.aak(this.oxx());
        this.aqdd.ddw(this.oxx().W - 20);
        this.argq.ddw(this.oxx().W);
    }

    @Override
    public boolean cww(int n) {
        if (this.aqdc.own()) {
            int n2 = Math.abs(n) * this.axfv.pac() * 10;
            int n3 = n2 * n;
            this.aqdd.ddv(this.aqdd.ovo() + n3);
        }
        return super.cww(n);
    }

    private void bal(boolean bl) {
        if (this.argm != null) {
            this.argq.prj().aaa(bl, this.argj);
        }
        if (this.argn != null) {
            this.argq.bavg.pbq().aaa(bl, this.argk);
        }
        if (this.argo != null) {
            this.argq.ovb().aaa(bl, this.argl);
        }
        this.anzq.mfz().aofz.aumq.mma().aaa(bl, this.argi);
    }

    protected void mzm() {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        Collection collection = this.argr.mmo();
        this.argp.slr();
        for (hrv hrv2 : collection) {
            if (!(hrv2 instanceof hsc) || !this.args && ((hsc)hrv2).mke() || !SFResourceConstants.bvh(hrv2.aobs.Type)) continue;
            this.aaa(this.argp, (hsc)hrv2, null, this.argt);
        }
        this.argq.nqs();
        this.aqdd.ddx(this.argq.ovu());
    }

    protected int aaa(nky nky2, hsc hsc2, hsc hsc3, int n) {
        if (!SFGamelogicInfo.sby().adz(hsc2.aobs.Type, n)) {
            return 0;
        }
        nky2.aaa((Object)hsc2, (Object)hsc3, null);
        return 1;
    }

    protected int aaa(nky nky2, hsc hsc2, hsc hsc3, int[] nArray) {
        for (int n : nArray) {
            if (!SFGamelogicInfo.sby().adz(hsc2.aobs.Type, n)) continue;
            nky2.aaa((Object)hsc2, (Object)hsc3, null);
            return 1;
        }
        return 0;
    }
}

