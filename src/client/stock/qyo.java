// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qyo
extends qye {
    private final SFComponentText ckdh;
    private final qyq ckdi;
    private long cuie = 0L;
    private final ndk ckdj = new qyp(this);

    public qyo(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string);
        kxa kxa2 = new kxa(sFGuiDarkfall.awtk.awil, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.ckdh = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, 27), new SFSize(38, 12), kxa2, "");
        this.aal(this.ckdh);
        this.ckdi = new qyq(sFGuiDarkfall, null);
        this.ckdi.bew(true);
        this.vxm();
        this.vyq();
        this.vxo();
    }

    @Override
    protected qxr vxh() {
        return this.ckat.cjxi;
    }

    @Override
    protected qyi vxi() {
        return this.ckdi;
    }

    @Override
    protected int vxk() {
        return this.foc(2);
    }

    @Override
    protected int wbx() {
        return this.yde();
    }

    @Override
    protected nkh vxj() {
        return qxs.cjxw.vwp() ? this.ckat.annr.ckgo : this.ckat.annr.ckgn;
    }

    @Override
    protected void aaa(ljb ljb2) {
        ljb2.aaa(nfb.cydo.fjh(), new scf(this));
    }

    @Override
    protected void vxl() {
        qxs.cjxw.vwq();
    }

    @Override
    public void cnd() {
        super.cnd();
        qxs.cjxw.vwm().aaa(true, this.ckdj);
    }

    @Override
    public void cne() {
        qxs.cjxw.vwm().aaa(false, this.ckdj);
        this.vxt();
        super.cne();
    }

    void vyq() {
        int n = qxs.cjxw.vwo();
        this.ckdh.bdx(n > 0 ? (n > 99 ? "99+" : String.valueOf(n)) : "");
        this.ckdh.abw(this.vxh().adi(SFColorRGBA.BRIGHT_WHITE));
    }

    @Override
    protected boolean cpt(String string) {
        return !qys.cqg(string);
    }
}

