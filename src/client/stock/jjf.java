// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jjf
extends jgg {
    SFGuiDarkfall amkp;
    private List augq;
    private kyo augr;
    private lev augs;
    private laz augt;
    private int atok = 50;
    private int atpl = -1;
    private int alma = this.atok + this.atpl;
    private int atpm;
    int atpo;
    int atpp;
    private List atog = ner.rzj();

    public jjf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.atpm = sFSize.W - 20;
        jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(0, 47), new SFSize(this.ovt() - 35, this.ovu() - 115), nfb.brmk.fjh());
        this.aal(jeo2);
        this.augs = new lev((kbr)this.amkp, null, new SFPoint(5, 5), new SFSize(jeo2.ovt() - 10, jeo2.ovu() - 6), this.amkp.axaf);
        jeo2.aal(this.augs);
        lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.augt = new laz(this.amkp, null, SFPoint.ZERO, new SFSize(this.ovt() - 45, 0), lbb2);
        this.augs.pvk().ouf().aaa(this.augt);
        kyp kyp2 = new kyp(this.amkp.awtk.awja, jze.awlg, jze.awkw.newShiftedBy(this.amkp.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true, this.amkp.awtk.awnk);
        this.augr = new kyo(this.amkp, null, new SFPoint(0, 120), sFSize, kyp2, nfb.brnt.fjh());
        this.aal(this.augr);
        this.augr.bew(true);
        this.amkp.mfz().aoft.olt().aaa(true, new jjg(this));
        this.nxv();
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    public void nyd() {
        this.augq = this.amkp.mfz().aoft.omh();
        for (Object object : this.atog) {
            ((SFComponent)object).ous();
        }
        this.atog.clear();
        if (this.augq.isEmpty()) {
            this.augr.bew(false);
            return;
        }
        int n = this.atpm;
        if (this.augq.size() > 12) {
            n = this.atpm - this.augs.pvk().aac(SFDimension.VERTICAL).ovt();
        }
        for (azv azv2 : this.augq) {
            jjd jjd2 = new jjd(this.amkp, null, new SFPoint(0, this.atog.size() * this.alma), new SFSize(n, this.atok), azv2);
            this.augt.aal(jjd2);
            this.atog.add(jjd2);
            this.augt.ddx(this.atog.size() * this.atok);
        }
        this.augr.bew(true);
    }

    @Override
    public boolean cww(int n) {
        if (this.own()) {
            int n2 = Math.abs(n) * this.amkp.pac() * (this.atok / 2);
            int n3 = n2 * n;
            this.augt.ddv(this.augt.ovo() + n3);
        }
        return true;
    }

    private void nxv() {
        jeo jeo2 = new jeo(this.amkp, null, new SFPoint(0, this.ovu() - 63), new SFSize(this.ovt() - 35, 50), null);
        this.aal(jeo2);
        int n = 5;
        int n2 = 2;
        int n3 = 120;
        int n4 = 2 + (this.ovt() - (n3 + n) * n2) / 2;
        lfr lfr2 = new lfr((kbr)this.amkp, null, new SFPoint(n4, 10), new SFSize(n3, 32), SFControlButton$Mode.Click, this.amkp.awyx, nfb.brnu.fjh());
        jeo2.aal(lfr2);
        n4 = n + n3 + lfr2.ovn();
        lfr2 = new lfr((kbr)this.amkp, null, new SFPoint(n4, 10), new SFSize(n3, 32), SFControlButton$Mode.Click, this.amkp.awyx, nfb.bqli.fjh());
        jeo2.aal(lfr2);
        lfr2.pti().aaa(true, new jjh(this));
    }

    @Override
    protected void nur() {
        super.nur();
        this.nyd();
    }

    static /* synthetic */ SFGuiDarkfall aaa(jjf jjf2) {
        return jjf2.nvk();
    }
}

