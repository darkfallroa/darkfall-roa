// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFClanCapitalHeader;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qbe
extends kay {
    private static final int ccwt = 7;
    private static final int[] cjpr = new int[]{0, 1, 2, 5, 3, 4, 6};
    private static final int assa = 84;
    private static final int asse = 464;
    private static final int ccwz = 60;
    private static final int ccwy = 224;
    private static final int avsq = 108;
    private static final int avsr = 384;
    private static final int avsu = 822;
    private static final Color baph = new Color(58, 42, 26);
    private static final Color ccwu = new Color(92, 70, 45);
    private static final Color ccxc = new Color(46, 110, 46);
    private final kwy ccxd = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(baph), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy ccxe = new kwz(new kbp("Arial", 8, 500, false), new SFColorRGBA(ccwu), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy ccwv = new kwz(new kbp("Arial", 8, 700, false), new SFColorRGBA(baph), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy ccww = new kwz(new kbp("Arial", 8, 700, false), new SFColorRGBA(ccwu), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy ccxg = new kwz(new kbp("Arial", 8, 700, false), new SFColorRGBA(ccxc), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy ccwx = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ccwu), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy ccxb = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(baph), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy ccxf = new kwz(new kbp("Arial", 8, 700, false), new SFColorRGBA(ccwu), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy ccxl = new kwz(new kbp("Arial", 8, 500, false), new SFColorRGBA(ccwu), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy ccxp = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ccwu), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final SFGuiDarkfall ccxa;
    private final kyv[] cszl = new kyv[7];
    private final SFComponentText[] ccxj = new SFComponentText[7];
    private final SFComponentText[] ccxk = new SFComponentText[7];
    private final SFComponentText[] ccxx = new SFComponentText[7];
    private final SFComponentText[] ccxh = new SFComponentText[7];
    private final SFComponentText[] ccxm = new SFComponentText[7];
    private final kvo[] ccxy = new kvo[7];
    private kvo ccxz;
    private SFComponentText ccxv;
    private SFComponentText ccxn;
    private SFComponentText ccxo;
    private SFComponentText cszm;
    private SFComponentText ccxq;
    private qah ccxr;
    private nkj ccxs;
    private final ndk apve = new qgw(this);
    private final ndq ccxt = new qgx(this);

    public qbe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.ccxa = sFGuiDarkfall;
        nkh nkh2 = new nkh(0, 0, 440, 12, "gui/journal/taskbook_divider2.dds", false, false);
        for (int i = 0; i < 7; ++i) {
            int n = 224 + i * 60;
            this.cszl[i] = new kyv(sFGuiDarkfall, null, new SFPoint(108, n + 5), new SFSize(268, 16), this.ccxd, "", (String)null, sFGuiDarkfall.axba);
            this.aal(this.cszl[i]);
            this.ccxj[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(108, n + 22), new SFSize(268, 14), this.ccxe, "");
            this.aal(this.ccxj[i]);
            this.ccxk[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(108, n + 37), new SFSize(268, 14), this.ccww, "");
            this.aal(this.ccxk[i]);
            this.ccxx[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(384, n + 7), new SFSize(64, 14), this.ccwv, "");
            this.aal(this.ccxx[i]);
            this.ccxh[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(448, n + 7), new SFSize(100, 14), qha.efo(0), "");
            this.aal(this.ccxh[i]);
            this.ccxm[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(384, n + 22), new SFSize(164, 14), this.ccww, "");
            this.aal(this.ccxm[i]);
            this.ccxy[i] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(96, n + 60 - 12), new SFSize(440, 12), nkh2);
            this.aal(this.ccxy[i]);
        }
        this.ccxq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(84, 236), new SFSize(464, 60), this.ccxp, nfb.cevu.fjh());
        this.aal(this.ccxq);
        this.btk(false);
        kwp.aaa(sFGuiDarkfall, this, 822, nfb.cdcl.fjh());
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(631, 90), new SFSize(382, 60), this.ccwx, nfb.cdcm.fjh());
        this.aal(sFComponentText);
        nkh nkh3 = new nkh(0, 0, 322, 101, "gui/journal/taskbook_target_long.dds", false, false);
        this.ccxz = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(661, 164), new SFSize(322, 101), nkh3);
        this.ccxz.bew(true);
        this.aal(this.ccxz);
        this.ccxv = new SFComponentText(sFGuiDarkfall, null, new SFPoint(677, 180), new SFSize(290, 70), this.ccxb, "");
        this.ccxv.bew(true);
        this.aal(this.ccxv);
        this.ccxn = new SFComponentText(sFGuiDarkfall, null, new SFPoint(631, 284), new SFSize(382, 14), this.ccxf, "");
        this.ccxn.bew(true);
        this.aal(this.ccxn);
        this.ccxo = new SFComponentText(sFGuiDarkfall, null, new SFPoint(631, 302), new SFSize(382, 14), this.ccxf, "");
        this.ccxo.bew(true);
        this.aal(this.ccxo);
        this.cszm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(602, 317), new SFSize(440, 14), this.ccxf, "");
        this.cszm.bew(true);
        this.aal(this.cszm);
        nkh nkh4 = new nkh(0, 0, 462, 30, "gui/journal/taskbook_divider1.dds", false, false);
        this.aal(new kvo((kbr)sFGuiDarkfall, null, new SFPoint(591, 332), new SFSize(462, 30), nkh4));
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(612, 376), new SFSize(420, 160), this.ccxl, nfb.cddb.fjh()));
    }

    private static boolean esy(int n) {
        return n == 0 || n == 1 || n == 2 || n == 5;
    }

    private void btk(boolean bl) {
        for (int i = 0; i < 7; ++i) {
            this.cszl[i].bew(!bl);
            this.ccxj[i].bew(!bl);
            this.ccxk[i].bew(!bl);
            this.ccxx[i].bew(!bl);
            this.ccxh[i].bew(!bl);
            this.ccxm[i].bew(!bl);
            this.ccxy[i].bew(!bl);
        }
        if (this.ccxz != null) {
            this.ccxz.bew(!bl);
        }
        if (this.ccxv != null) {
            this.ccxv.bew(!bl);
        }
        if (this.ccxn != null) {
            this.ccxn.bew(!bl);
        }
        if (this.ccxo != null) {
            this.ccxo.bew(!bl);
        }
        if (this.cszm != null && !bl) {
            this.cszm.bew(true);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ccxa.mfz().cctq.umj().aaa(true, this.ccxt);
        this.ccxa.axkj.rym().aaa(true, this.apve);
        this.ccxs = new nkj(this.ccxa.axkj.ryj(), 1.0);
        qah qah2 = this.ccxa.mfz().cctq.umk();
        if (qah2 != null) {
            this.aac(qah2);
        } else {
            this.ulw();
        }
    }

    @Override
    public void cne() {
        this.ccxa.mfz().cctq.umj().aaa(false, this.ccxt);
        this.ccxa.axkj.rym().aaa(false, this.apve);
        super.cne();
    }

    void bgf() {
        double d = this.ccxa.axkj.ryj();
        if (this.ccxs != null && this.ccxs.aip(d)) {
            this.ccxs.aiq(d);
            this.ulw();
        }
    }

    void ybp() {
        this.ccxr = null;
        this.ccxq.bew(false);
        if (this.ccxv != null) {
            this.ccxv.bew(true);
        }
        this.btk(false);
    }

    void aac(qah qah2) {
        this.ccxr = qah2;
        this.ccxq.bew(true);
        this.btk(true);
        this.ccxv.bdx(nfb.cdcn.aad(new nls((int)qah2.ccra)).fjh());
        this.aae(qah2);
        for (int i = 0; i < 7; ++i) {
            int n;
            int n2 = cjpr[i];
            int n3 = qah2.ccrr != null && n2 < qah2.ccrr.length ? qah2.ccrr[n2] : -1;
            String string = qah2.ccrt != null && n2 < qah2.ccrt.length ? qah2.ccrt[n2] : null;
            int n4 = qah2.ofp != null && n2 < qah2.ofp.length ? qah2.ofp[n2] : 0;
            int n5 = qah2.ccru != null && n2 < qah2.ccru.length ? qah2.ccru[n2] : 0;
            boolean bl = qah2.ccrv != null && n2 < qah2.ccrv.length && qah2.ccrv[n2];
            int n6 = qah2.cclj != null && n2 < qah2.cclj.length ? qah2.cclj[n2] : 0;
            int n7 = n = qah2.cclk != null && n2 < qah2.cclk.length ? qah2.cclk[n2] : 0;
            if (string == null || string.isEmpty()) {
                this.cszl[i].bdx(nfb.cdcw.fjh());
                this.cszl[i].bdq(null);
                this.ccxj[i].bdx("");
                this.ccxk[i].bdx("");
                this.ccxx[i].bdx("");
                this.ccxh[i].bdx("");
                this.ccxm[i].bdx("");
                continue;
            }
            boolean bl2 = pzm.epc(n3);
            String string2 = rhx.cjs(string);
            List list = rhx.cjt(string);
            this.cszl[i].bdx(string2.toUpperCase());
            if (list.isEmpty()) {
                this.cszl[i].bdq(null);
            } else {
                String[] stringArray = new String[list.size() + 1];
                stringArray[0] = nfb.cxwh.fjh();
                for (int j = 0; j < list.size(); ++j) {
                    stringArray[j + 1] = (String)list.get(j);
                }
                this.cszl[i].abq(stringArray);
            }
            this.ccxj[i].bdx((bl2 ? nfb.cjqg : nfb.cdct).aad(new nls(n4), new nly(string2)).fjh());
            this.ccxk[i].bdx(nfb.cdcx.aad(new nls(n6)).fjh() + "  " + nfb.cdcy.aad(new nls(n)).fjh());
            this.ccxx[i].bdx(qbe.esy(n3) ? nfb.ciwu.fjh() : nfb.ciwv.fjh());
            this.ccxh[i].aab(qha.efo(n3));
            this.ccxh[i].bdx(qha.eis(n3));
            if (bl) {
                this.ccxm[i].aab(this.ccxg);
                this.ccxm[i].bdx(nfb.cdcv.fjh());
                continue;
            }
            this.ccxm[i].aab(this.ccww);
            this.ccxm[i].bdx(nfb.cdcu.aad(new nls(n5), new nls(n4)).fjh());
        }
        this.ulw();
    }

    private void aae(qah qah2) {
        if (this.cszm == null) {
            return;
        }
        String string = qah2.cqrm != null ? qah2.cqrm : "";
        switch (SFClanCapitalHeader.abp(string, qah2.cqrn)) {
            case NEAR: {
                this.cszm.bdx(nfb.cxwi.aad(new nly(string)).fjh());
                this.cszm.bew(false);
                break;
            }
            case PENDING: {
                this.cszm.bdx(nfb.cxwj.aad(new nly(string)).fjh());
                this.cszm.bew(false);
                break;
            }
            case CLEARED: {
                this.cszm.bdx(nfb.cxwk.fjh());
                this.cszm.bew(false);
                break;
            }
            default: {
                this.cszm.bdx("");
                this.cszm.bew(true);
            }
        }
    }

    private void ulw() {
        if (this.ccxn == null) {
            return;
        }
        long l = this.ccxr != null ? this.ccxr.ccrw : 0L;
        long l2 = this.ccxr != null ? this.ccxr.ccrx : 0L;
        long l3 = System.currentTimeMillis();
        this.ccxn.bdx(nfb.cdcz.aad(new nly(qbe.acw(l - l3))).fjh());
        this.ccxo.bdx(nfb.cdda.aad(new nly(qbe.acw(l2 - l3))).fjh());
    }

    private static String acw(long l) {
        if (l < 0L) {
            l = 0L;
        }
        long l2 = l / 1000L;
        long l3 = l2 / 3600L;
        long l4 = l2 % 3600L / 60L;
        long l5 = l2 % 60L;
        StringBuilder stringBuilder = new StringBuilder(8);
        if (l3 > 0L) {
            stringBuilder.append(l3).append('h').append(' ');
        }
        stringBuilder.append(l4).append('m').append(' ').append(l5).append('s');
        return stringBuilder.toString();
    }
}

