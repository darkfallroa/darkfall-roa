// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwp
extends kay {
    public static final int ceve = 6;
    private static final int cevf = 7;
    private static final float civx = 0.73311895f;
    private static final int civy = 316;
    private static final int civz = 46;
    private static final int ciwa = 85;
    private static final int ciwb = 90;
    private static final int ciwc = 463;
    private static final int ciwd = 128;
    private static final int ciwe = 58;
    private static final int ciwf = 44;
    private static final int ciwg = 42;
    private static final String[] ciwh = new String[]{"gui/journal/taskbook_icon_beginner.dds", "gui/journal/taskbook_icon_gathering.dds", "gui/journal/taskbook_icon_titles.dds", "gui/journal/taskbook_icon_slayer.dds", "gui/journal/taskbook_icon_daily.dds", "gui/journal/taskbook_icon_weekly.dds", "gui/journal/taskbook_icon_clan.dds"};
    private final kwy ciwi = new kwz(new kbp("Arial", 11, 800, false), new SFColorRGBA(new Color(212, 152, 50)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final ndk bape = new kwq(this);
    private final ndk bapf = new kwr(this);
    private kwt asrf = new kws(this);
    private kay cevg;
    private kay bapg;
    private iyk bapi;
    private lbc bapj;
    private ixx bapk;
    private qbe cevh;
    private nkj axwm;
    private int assh = 4;
    private int ciwj = -1;
    private final kvo[] ciwk = new kvo[7];
    private final nkh[] ciwl = new nkh[7];
    private final nkh[] ciwm = new nkh[7];
    private kvo ciwn;
    private SFComponentText ciwo;
    private SFSize erd;
    SFGuiDarkfall amkp;

    public kwp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.erd = sFSize;
        this.amkp = sFGuiDarkfall;
        kwp.aaa(sFGuiDarkfall, this, 316, nfb.ciwp.fjh());
        this.cevg = new kay(sFGuiDarkfall, null, sFPoint, sFSize.sjr());
        this.aal(this.cevg);
        this.bapi = new iyk(sFGuiDarkfall, null, new SFPoint(84, 224), new SFSize(464, 420), this.asrf);
        this.cevg.aal(this.bapi);
        this.bapj = new lbc(sFGuiDarkfall, null, new SFPoint(64, 614), new SFSize(260, 42));
        this.cevg.aal(this.bapj);
        SFPoint sFPoint2 = new SFPoint(sFSize.W / 2, 0);
        this.bapg = new kay(sFGuiDarkfall, null, sFPoint2, sFSize.sjr());
        this.aal(this.bapg);
        this.bapk = new ixx(sFGuiDarkfall, "string", SFPoint.ZERO, sFSize.sjr());
        this.bapk.bew(true);
        this.bapg.aal(this.bapk);
        this.cevh = new qbe(sFGuiDarkfall, null, SFPoint.ZERO, sFSize);
        this.cevh.bew(true);
        this.aal(this.cevh);
        this.orb();
        this.pdw();
    }

    public static void aaa(SFGuiDarkfall sFGuiDarkfall, kay kay2, int n, String string) {
        kwz kwz2 = new kwz(new kbp("Arial", 12, 800, false), new SFColorRGBA(new Color(58, 42, 26)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n - 132, 46), new SFSize(264, 28), kwz2, string.toUpperCase());
        kay2.aal(sFComponentText);
        nkh nkh2 = new nkh(0, 0, 79, 23, "gui/journal/taskbook_decor_left.dds", false, false);
        nkh nkh3 = new nkh(0, 0, 79, 23, "gui/journal/taskbook_decor_right.dds", false, false);
        kay2.aal(new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n - 132 - 84, 48), new SFSize(79, 23), nkh2));
        kay2.aal(new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n + 132 + 5, 48), new SFSize(79, 23), nkh3));
    }

    private int eno(int n) {
        return 85 + (int)(19.794212f + (float)(n * 83) * 0.73311895f);
    }

    private void orb() {
        nkh nkh2 = new nkh(0, 0, 463, 128, "gui/journal/taskbook_bar.dds", false, false);
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(85, 90), new SFSize(463, 128), nkh2);
        this.aal(kvo2);
        nkh nkh3 = new nkh(0, 0, 58, 73, "gui/journal/taskbook_tab.dds", false, false);
        this.ciwn = new kvo((kbr)this.amkp, null, new SFPoint(this.eno(this.assh), 87), new SFSize(58, 73), nkh3);
        this.aal(this.ciwn);
        for (int i = 0; i < 7; ++i) {
            int n = i;
            this.ciwl[i] = new nkh(0, 0, 44, 42, ciwh[i], false, false);
            this.ciwm[i] = new nkh(0, 0, 44, 42, ciwh[i].substring(0, ciwh[i].length() - 4) + "_sel.dds", false, false);
            kvo kvo3 = new kvo((kbr)this.amkp, null, new SFPoint(this.eno(i) + 7, 108), new SFSize(44, 42), this.ciwl[i]);
            this.aal(kvo3);
            kvo3.ova().aaa(true, new qhb(this, n));
            this.ciwk[i] = kvo3;
        }
        this.ciwo = new SFComponentText(this.amkp, null, new SFPoint(85, 162), new SFSize(463, 48), this.ciwi, "");
        this.aal(this.ciwo);
    }

    private String enp(int n) {
        switch (n) {
            case 0: {
                return nfb.ciwq.fjh();
            }
            case 1: {
                return nfb.ciwr.fjh();
            }
            case 2: {
                return nfb.ciws.fjh();
            }
            case 3: {
                return nfb.ciwt.fjh();
            }
            case 4: {
                return nfb.ciwu.fjh();
            }
            case 5: {
                return nfb.ciwv.fjh();
            }
        }
        return nfb.ciww.fjh();
    }

    public void dai(int n) {
        int n2;
        if (n < 0 || n >= 7) {
            return;
        }
        this.assh = n;
        for (n2 = 0; n2 < 7; n2 += 1) {
            if (this.ciwk[n2] == null) continue;
            this.ciwk[n2].aag(n2 == n ? this.ciwm[n2] : this.ciwl[n2]);
        }
        if (this.ciwn != null) {
            this.ciwn.ahl(this.eno(n), 87);
        }
        if (this.ciwo != null) {
            this.ciwo.bdx(this.enp(n).toUpperCase());
        }
        n2 = n == 6 ? 1 : 0;
        this.cevg.bew(n2 != 0);
        this.bapg.bew(n2 != 0);
        this.cevh.bew(n2 == 0);
        if (n2 == 0) {
            this.bapi.setMode(n);
            int n3 = this.bapi.npn();
            if (n3 >= 0) {
                this.bapi.dag(n3);
                this.dhp(n3);
            } else {
                this.ciwj = -1;
                this.umn();
            }
        }
    }

    public int uro() {
        return this.assh;
    }

    public void eit(int n) {
        cce cce2 = (cce)this.amkp.mfz().aogo.ons().get(n);
        int n2 = cce2 != null ? jrw.aae(cce2) : 4;
        this.dai(n2);
        this.dhp(n);
        this.dhq(n);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bfl(true);
        this.dai(this.assh);
    }

    @Override
    public void cne() {
        this.bfl(false);
        super.cne();
    }

    @Override
    public void lyq() {
        super.lyq();
    }

    public void dhp(int n) {
        this.ciwj = n;
        if (this.bapk != null) {
            this.bapk.dag(n);
        }
        this.umn();
    }

    private void umn() {
        if (this.bapk != null) {
            this.bapk.bew(this.ciwj < 0);
        }
    }

    void nuh() {
        this.pdw();
        this.pjf();
    }

    private void pdw() {
        if (this.axwm == null) {
            this.axwm = new nkj(this.amkp.axkj.ryj(), 0.5);
        } else {
            this.axwm.aiq(this.amkp.axkj.ryj());
        }
    }

    private void pjf() {
        if (!this.bapj.getText().isEmpty()) {
            this.bapi.bbm(this.bapj.getText());
        } else {
            this.bapi.bde(false);
        }
    }

    public void dhq(int n) {
        this.bapi.dag(n);
    }

    private void bfl(boolean bl) {
        this.amkp.axkj.rym().aaa(bl, this.bape);
        this.bapj.psp().aaa(bl, this.bapf);
    }

    void bgf() {
        double d;
        if (this.axwm != null && this.axwm.aip(d = this.amkp.axkj.ryj())) {
            this.pjf();
            this.axwm = null;
        }
    }
}

