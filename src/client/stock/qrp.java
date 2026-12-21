// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qrp
extends kuh {
    private static final int cvvx = 18;
    private static final int cvvy = 52;
    private static final int cvvz = 26;
    private static final int cvwa = 130;
    private static final int cvwb = 16;
    private static final int cvwc = 121;
    private final SFComponentText cvwd;
    private final SFComponentText cvwe;
    private final kvo cvwf;
    private final qrf[] chic = new qrf[15];
    private final kvo cvwg;
    private final sia cvwh;
    final lez cvwi;
    private final lfp chie;
    private final SFComponentText cvwj;
    private final SFComponentText cvwk;
    private int cvvr;
    private int cvwl;
    private boolean Initialized;
    private final ndk chif = new qrq(this);
    private final ndk chig = new qrr(this);
    private final ndk cvwm = new qrs(this);

    public qrp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvwd = sie.aaa(sFGuiDarkfall, this, sie.aax(sFGuiDarkfall), "");
        this.cvwe = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), "");
        this.cvwf = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        for (int i = 0; i < this.chic.length; ++i) {
            this.chic[i] = new qrf(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(Math.max(1, sFSize.W - 16), 24));
            this.aal(this.chic[i]);
            this.chic[i].bew(true);
        }
        this.cvwg = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        this.cvwh = new sia(sFGuiDarkfall, null, new SFSize(Math.max(1, sFSize.W - 16), 24), lll.bdfe, nfb.cxvl);
        this.aal(this.cvwh);
        this.cvwi = new lez((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(Math.max(1, sFSize.W - 24 - 130), 24), sFGuiDarkfall.awys, nfb.cxys.fjh());
        this.aal(this.cvwi);
        this.cvwi.pti().aaa(true, this.cvwm);
        this.chie = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(130, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxzn.fjh());
        this.aal(this.chie);
        this.chie.pti().aaa(true, this.chig);
        this.cvwj = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cxzb.fjh());
        this.cvwk = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cxzc.fjh());
        this.mrg();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.lyt().mfz().aogl.omt().aaa(true, this.chif);
        this.vhq();
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        this.lyt().mfz().aogl.omt().aaa(false, this.chif);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    @Override
    public boolean cww(int n) {
        this.fqp(this.cvvr - n);
        return true;
    }

    void vhq() {
        jpo jpo2 = this.lyt().mfz().aogl;
        SFGUID sFGUID = jpo2.vgr();
        SFGUID sFGUID2 = jpo2.wbl();
        SFGUID sFGUID3 = jpo2.vgs();
        boolean bl = jpo2.yme();
        List list = jpo2.vgq();
        String string = null;
        int n = 0;
        for (hue hue2 : list) {
            boolean bl2;
            if (n >= this.chic.length) break;
            boolean bl3 = sFGUID != null && sFGUID.equals(hue2.moa());
            boolean bl4 = bl2 = sFGUID3 != null && sFGUID3.equals(hue2.moa());
            if (bl3 && hue2.aooe != null) {
                string = hue2.aooe.fjh();
            }
            this.chic[n].aaa(hue2, bl2);
            this.chic[n].btq(bl3);
            this.chic[n].bux(sFGUID2 != null && sFGUID2.equals(hue2.moa()));
            this.chic[n].cdx(qrp.aaa(jpo2, bl3));
            this.chic[n].fqn(hue2.xwk());
            this.chic[n].fqo(hue2.xwl());
            this.chic[n].btt(bl && !bl3);
            this.chic[n].btu(bl && !bl3);
            ++n;
        }
        for (int i = n; i < this.chic.length; ++i) {
            this.chic[i].clear();
        }
        this.cvwl = n;
        this.cvwd.bdx(nfb.cxzd.fjh().replace("%1", String.valueOf(this.cvwl)).replace("%2", String.valueOf(15)));
        if (bl) {
            this.cvwe.bdx(nfb.cxze.fjh());
        } else if (string != null) {
            this.cvwe.bdx(nfb.cxzf.fjh().replace("%1", string));
        } else {
            this.cvwe.bdx("");
        }
        this.cvwi.bga(!bl);
        this.cvwi.bgn(jpo2.ymo());
        this.fqp(this.cvvr);
    }

    private static String aaa(jpo jpo2, boolean bl) {
        if (!bl) {
            return "";
        }
        if (jpo2.vgz()) {
            return nfb.cxzi.fjh();
        }
        if (jpo2.vha()) {
            return nfb.cxzj.fjh();
        }
        return nfb.cxzh.fjh();
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = Math.max(1, n - 16);
        this.cvwd.aaj(8, 8, n3, 18);
        this.cvwe.aaj(8, 26, n3, 18);
        sie.aaa(this.cvwf, 8, 51, n3, 1);
        int n4 = Math.max(52, n2 - 121);
        int n5 = n4 + 8;
        sie.aaa(this.cvwg, 8, n5, n3, 1);
        this.cvwh.aaj(8, n5 += 9, n3, 24);
        this.chie.ahl(n - 8 - 130, n5 += 32);
        this.cvwi.aaj(8, n5, Math.max(1, n - 24 - 130), 24);
        this.cvwj.aaj(8, n5 += 32, n3, 16);
        this.cvwk.aaj(8, n5 + 16, n3, 16);
        for (qrf qrf2 : this.chic) {
            qrf2.ahm(n3, 24);
        }
        this.fqp(this.cvvr);
    }

    private int ynn() {
        int n = 60;
        int n2 = Math.max(n, this.ovu() - 121);
        return Math.max(1, (n2 - n) / 26);
    }

    private void fqp(int n) {
        int n2 = this.ynn();
        this.cvvr = Math.max(0, Math.min(n, this.cvwl - n2));
        int n3 = 60;
        for (int i = 0; i < this.chic.length; ++i) {
            int n4 = i - this.cvvr;
            boolean bl = i < this.cvwl && n4 >= 0 && n4 < n2;
            this.chic[i].bew(!bl);
            if (!bl) continue;
            this.chic[i].ahl(8, n3 + n4 * 26);
        }
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

