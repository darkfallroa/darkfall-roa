// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class rxl
extends kay {
    public static final SFSize csxq = new SFSize(440, 430);
    private static final int csxr = 48;
    private static final int csxs = 64;
    private static final int csxt = 26;
    private static final int csxu = 18;
    private static final int csxv = 14;
    private final SFGuiDarkfall csxw;
    private final qkf csxx;
    private final leg csxy;
    private final let csxz;
    private final lez csya;
    private final lez csyb;
    private final lez csyc;
    private final lfp csyd;
    private final lev csye;
    private final laz csyf;
    private final List csyg = new ArrayList();
    private boolean csyh = false;
    boolean cnfx = false;
    private hsc csyi;
    private final qly csyj = new rxm(this);

    public rxl(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, csxq);
        this.csxw = sFGuiDarkfall;
        this.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        int n = rxl.csxq.W;
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(8, 4), new SFSize(n - 16, 20), sFGuiDarkfall.awvu, nfb.cyce.fjh()));
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(8, 26), new SFSize(120, 18), sFGuiDarkfall.awvu, nfb.cycf.fjh()));
        this.csxx = new qkf(sFGuiDarkfall, null, new SFPoint(8, 46), new SFSize(48, 64), new rxn(this));
        this.aal(this.csxx);
        int n2 = 76;
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 50), new SFSize(110, 18), sFGuiDarkfall.awvu, nfb.cycg.fjh()));
        this.csxy = new leg(sFGuiDarkfall, null, new SFPoint(n2 + 114, 46), new SFSize(80, 24), sFGuiDarkfall.axbz, 2.0, 15.0, this.ybg(), 0, 1.0);
        this.aal(this.csxy);
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 80), new SFSize(110, 18), sFGuiDarkfall.awvu, nfb.cych.fjh()));
        this.csxz = new let(sFGuiDarkfall, null, new SFPoint(n2 + 114, 76), new SFSize(n - n2 - 114 - 30, 22), sFGuiDarkfall.axag, 36);
        this.aal(this.csxz);
        this.aaa(new SFPoint(n - 24, 80), nfb.cych, nfb.cyci);
        int n3 = 122;
        this.csya = new lez((kbr)sFGuiDarkfall, null, new SFPoint(8, n3), new SFSize(150, 20), sFGuiDarkfall.awys, nfb.cycj.fjh());
        this.aal(this.csya);
        this.aaa(new SFPoint(158, n3 + 3), nfb.cycj, nfb.cyck);
        this.csyb = new lez((kbr)sFGuiDarkfall, null, new SFPoint(200, n3), new SFSize(170, 20), sFGuiDarkfall.awys, nfb.cycl.fjh());
        this.aal(this.csyb);
        this.aaa(new SFPoint(370, n3 + 3), nfb.cycl, nfb.cycm);
        this.csyc = new lez((kbr)sFGuiDarkfall, null, new SFPoint(8, n3 += 26), new SFSize(220, 20), sFGuiDarkfall.awys, nfb.cycn.fjh());
        this.aal(this.csyc);
        this.aaa(new SFPoint(228, n3 + 3), nfb.cycn, nfb.cyco);
        this.csyd = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(8, n3 += 32), new SFSize(110, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cycp.fjh());
        this.aal(this.csyd);
        int n4 = n3 + 24 + 12;
        int n5 = Math.max(18, rxl.csxq.H - n4 - 8);
        this.csye = new lev((kbr)sFGuiDarkfall, null, new SFPoint(8, n4), new SFSize(n - 16, n5), sFGuiDarkfall.axaf);
        this.aal(this.csye);
        this.csyf = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(Math.max(1, n - 16 - 25), n5), laz.bbdj);
        this.csye.pvk().ouf().aaa(this.csyf);
        this.csya.bgn(true);
        this.imx();
    }

    private void aaa(SFPoint sFPoint, nlg nlg2, nlg nlg3) {
        this.aal(jdj.aaa(this.csxw, sFPoint, new SFSize(14, 14), nlg2.fjh(), new String[]{nlg3.fjh()}));
    }

    private int ybg() {
        int n = this.csxw.mfz().aogl == null ? 0 : this.csxw.mfz().aogl.yml();
        return Math.max(2, Math.min(15, n));
    }

    public void aah(ipi ipi2) {
        if (ipi2 == null || ipi2.ngb() == null) {
            return;
        }
        this.csxx.aaa(ipi2, false);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.csxw.mfz().cezh.aaa(this.csyj);
        this.csya.pti().aaa(true, new rxo(this));
        this.csyb.pti().aaa(true, new rxp(this));
        this.csyc.pti().aaa(true, new rxq(this));
        this.csyd.pti().aaa(true, new rxr(this));
    }

    @Override
    public void cne() {
        this.csxw.mfz().cezh.aab(this.csyj);
        super.cne();
    }

    void bys(boolean bl) {
        this.csyh = bl;
        this.csya.bgn(!bl);
        this.csyb.bgn(bl);
        this.imx();
    }

    void ybh() {
        String string = this.csxx.yeh();
        if (string != null && this.csxz.pvj().mvl().trim().isEmpty()) {
            this.csxz.pvj().bao(qyr.aex(string, ""));
        }
        this.imx();
    }

    void imx() {
        this.csxy.bga(this.csyh || this.cnfx);
        this.csxz.bga(this.csyh || this.cnfx);
        this.csyd.bga(this.cnfx || this.csxx.uzv() == null);
        if (this.cnfx) {
            return;
        }
        if (!this.csyh) {
            this.uzz();
            return;
        }
        qyr qyr2 = this.csxw.mfz().aogl.ymn();
        if (qyr2.isEmpty()) {
            this.acs(new String[]{nfb.cycq.fjh()});
            return;
        }
        qyr2.bmi(this.csyc.ptk());
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : qyr2.wlq()) {
            StringBuilder stringBuilder = new StringBuilder(string).append(": ");
            boolean bl = false;
            for (String string2 : qyr2.wlr()) {
                int n = qyr2.aew(string, string2);
                if (n <= 0) continue;
                stringBuilder.append(bl ? ", " : "").append(string2).append((String)(n > 1 ? " x" + n : ""));
                bl = true;
            }
            arrayList.add(bl ? stringBuilder.toString() : stringBuilder.append("-").toString());
        }
        this.acs(arrayList.toArray(new String[0]));
    }

    void ybi() {
        String[] stringArray;
        SFGUID sFGUID = this.csxx.uzv();
        if (sFGUID == null || this.cnfx) {
            return;
        }
        SFGUID sFGUID2 = this.csxw.mfz().aohg.vcd();
        if (sFGUID2 == null) {
            this.acs(new String[]{nfb.cycr.fjh()});
            return;
        }
        boolean bl = this.csyc.ptk();
        qyr qyr2 = null;
        if (this.csyh) {
            qyr2 = this.csxw.mfz().aogl.ymn();
            if (qyr2.isEmpty()) {
                this.acs(new String[]{nfb.cycq.fjh()});
                return;
            }
            List list = qyr2.wlq();
            stringArray = new String[Math.min(list.size(), 15)];
            for (int i = 0; i < stringArray.length; ++i) {
                stringArray[i] = qyr.aex((String)list.get(i), "Share " + (i + 1));
            }
        } else {
            int n = (int)this.csxy.pvh().oub();
            n = Math.max(2, Math.min(15, n));
            String string = qyr.aex(this.csxz.pvj().mvl(), qyr.aex(this.csxx.yeh(), "Split"));
            stringArray = new String[n];
            for (int i = 0; i < n; ++i) {
                stringArray[i] = string + " " + (i + 1);
            }
        }
        this.csyi = this.csxx.yeg();
        this.cnfx = true;
        this.csxx.aus(true);
        this.uzz();
        this.imx();
        this.csxw.mfz().cezh.aaa(sFGUID2, sFGUID, stringArray, qyr2, bl);
    }

    void aad(qhg qhg2) {
        this.cnfx = false;
        this.csxx.aus(false);
        this.imx();
        if (!qhg2.agf) {
            String string = qhg2.azam == null || qhg2.azam.isEmpty() ? "Split failed." : qhg2.azam;
            this.acs(rxl.adi(string, Math.max(20, this.csyf.ovt() / 7)).toArray(new String[0]));
            return;
        }
        this.acs(qhg2.cewo == null ? new String[]{} : qhg2.cewo);
        if (this.csyi != null && this.csxw.mfz().aofz != null) {
            this.csxw.mfz().aofz.aav(this.csyi);
        }
    }

    private void uzz() {
        for (SFComponentText sFComponentText : this.csyg) {
            sFComponentText.ous();
        }
        this.csyg.clear();
    }

    private void acs(String[] stringArray) {
        this.uzz();
        int n = this.csyf.ovt();
        this.csyf.ahm(n, Math.max(1, stringArray.length) * 18);
        for (int i = 0; i < stringArray.length; ++i) {
            SFComponentText sFComponentText = new SFComponentText(this.csxw, null, new SFPoint(0, i * 18), new SFSize(n, 18), this.csxw.awvu, stringArray[i]);
            this.csyf.aal(sFComponentText);
            this.csyg.add(sFComponentText);
        }
    }

    private static List adi(String string, int n) {
        ArrayList<String> arrayList = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : string.split(" ")) {
            if (stringBuilder.length() > 0 && stringBuilder.length() + 1 + string2.length() > n) {
                arrayList.add(stringBuilder.toString());
                stringBuilder.setLength(0);
            }
            stringBuilder.append(stringBuilder.length() == 0 ? "" : " ").append(string2);
        }
        if (stringBuilder.length() > 0) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }
}

