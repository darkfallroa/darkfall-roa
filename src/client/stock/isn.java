// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class isn
extends kay {
    private now aruz;
    private final ndk arva = new iso(this);
    private int arvb = 0;
    private BigDecimal clpy = null;
    private String arvc = "0";
    private nkh[] arvd = new nkh[]{new nkh(64, 64, "gui/background/coins_empty.dds", true, true), new nkh(64, 64, "gui/background/coins_small.dds", true, true), new nkh(64, 64, "gui/background/coins.dds", true, true), new nkh(64, 64, "gui/background/purse.dds", true, true)};
    private String[] arve = new String[]{"Deposit gold from your bank to begin your climb to riches!", "Keep working on that fortune!", "Nice pile of riches you got there!", "Look at you, %s Moneybags!"};
    private static final int ckcw = 8;
    private static final int ckcx = 60;
    private static final int ckcy = 8;
    private static final int cugi = 18;
    private static final int cugj = 4;
    private static final nki cugk = new nki(16, 16, "gui/icons/chevron_left.dds", "gui/icons/chevron_left.dds");
    private static final nki cugl = new nki(16, 16, "gui/icons/chevron_right.dds", "gui/icons/chevron_right.dds");
    private lft cugm;
    ndk cugn;
    private static final int cugo = 26;
    private static final int cugp = 14;
    private kvo cugq;
    private kvo cugr;
    private SFComponentText cugs;
    private int cugt = 0;
    private static final String ckcz = "Shift: split/spread    Alt: gather    Ctrl: tooltip";
    private static final String[] clpz = new String[]{"Shift-drag a stack  -  split it", "Shift-drag singles  -  move them, spread out", "Alt-drag singles  -  move them, gathered into one pile", "Ctrl (hover)  -  advanced tooltip"};
    private static final int ckda = 16;
    private int ckdb;
    private lfr ckdc;
    ndk ckdd;
    private final ndk ckde = new qyn(this);
    private kvo arvf;
    SFGuiDarkfall amkp;
    kvo arvg;
    SFComponentText arvh;
    SFComponentText cfmk;

    isn(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.arvf = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 1), null, new nkh(4, 32, "gui/border/money_bar.dds", true, true));
        this.aal(this.arvf);
        this.arvg = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(28, 28), this.arvd[0]);
        this.aal(this.arvg);
        kwz kwz2 = new kwz(this.amkp.awtk.awir, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.aruz = this.amkp.mfz().aofz.auoo.btz("Currency");
        this.arvh = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, 2), new SFSize(200, sFSize.H), kwz2, "");
        this.nla();
        this.aal(this.arvh);
        kxa kxa2 = new kxa(this.amkp.awtk.awil, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.ckdb = sFGuiDarkfall.aaa((kbp)this.amkp.awtk.awil, (String)ckcz).W;
        this.cfmk = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.vyo(), 2), new SFSize(this.epw(sFSize.W), sFSize.H), kxa2, ckcz);
        this.aal(this.cfmk);
        this.epv(sFSize.W);
        this.ckdc = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(8, 4), new SFSize(60, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ckji.fjh());
        this.aal(this.ckdc);
        this.ckdc.bew(true);
    }

    @Override
    public void lzu() {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        if (this.cugm != null && (this.cugm.own() || this.cugt > 0 && this.cugq.ovz())) {
            linkedList.add(new kdu(this.amkp.axbn, nfb.cyhh.fjh()));
            linkedList.add(new kdu(this.amkp.axba, nfb.cyhk.aad(new nly(String.valueOf(this.cugt))).fjh()));
            linkedList.add(new kdu(this.amkp.cfun, nfb.cyhj.fjh()));
            this.amkp.aaa(null, linkedList);
            return;
        }
        if (this.arvg.ovz()) {
            linkedList.add(new kdu(this.amkp.axbn, "Global Wallet"));
            linkedList.add(new kdu(this.amkp.axba, this.arvc + " Gold"));
            linkedList.add(new kdu(this.amkp.axba, "Account-wide - reachable from any bank."));
            String string = this.arve[this.arvb];
            if (string.contains("%s")) {
                String string2 = SFResourceConstants.bsl(SFClientStateInfo.kaj().axs());
                String[] stringArray = string2 != null ? string2.split(" ") : null;
                String string3 = "Mr.";
                if (stringArray != null && stringArray[1].toLowerCase().contains("female")) {
                    string3 = "Miss";
                }
                string = string.replace("%s", string3);
            }
            linkedList.add(new kdu(this.amkp.axbq, string));
            this.amkp.aaa(this.arvg.pph(), linkedList);
        } else if (this.cfmk != null && this.cfmk.ovr() && this.aaa(this.ovk(), SFComponent.class) == null) {
            linkedList.add(new kdu(this.amkp.axbn, "Drag shortcuts"));
            for (int i = 0; i < clpz.length; ++i) {
                linkedList.add(new kdu(this.amkp.axba, clpz[i]));
            }
            this.amkp.aaa(null, linkedList);
        } else {
            super.lzu();
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    public void aaa(SFSize sFSize, SFPoint sFPoint) {
        this.ahl(sFPoint.X, sFPoint.Y + sFSize.H);
        this.ddw(sFSize.W);
        this.arvf.ddw(sFSize.W);
        this.arvg.ahl(this.ovt() - this.arvg.ovt(), 5);
        this.arvh.ddu(sFSize.W - 232);
        this.cfmk.ddu(this.vyo());
        this.cfmk.ddw(this.epw(sFSize.W));
        this.epv(sFSize.W);
    }

    void czn(int n) {
        this.amkp.aac(this.arvg, n);
    }

    void nla() {
        BigDecimal bigDecimal;
        this.arvc = this.amkp.mfz().aofz.obp();
        this.arvh.bdx(this.arvc);
        if (this.cfmk != null) {
            this.cfmk.ddw(this.epw(this.ovt()));
            this.epv(this.ovt());
        }
        try {
            bigDecimal = new BigDecimal(this.amkp.mfz().aofz.obh());
        }
        catch (NumberFormatException numberFormatException) {
            axfu.bro("Number format exception: " + String.valueOf(numberFormatException));
            bigDecimal = new BigDecimal("0");
        }
        this.arvb = bigDecimal.doubleValue() >= 500000.0 ? 3 : (bigDecimal.doubleValue() >= 100000.0 ? 2 : (bigDecimal.doubleValue() > 0.0 ? 1 : 0));
        this.arvg.aag(this.arvd[this.arvb]);
        if (this.clpy != null && this.clpy.compareTo(bigDecimal) != 0) {
            this.czn(3);
        }
        this.clpy = bigDecimal;
    }

    public final void aap(ndk ndk2) {
        this.cugn = ndk2;
        if (this.cugm == null) {
            this.cugm = new lft((kbr)this.amkp, null, new SFPoint(8, (this.ovu() - 16) / 2), null, SFControlButton$Mode.Click, this.amkp.awyr, cugk);
            this.aal(this.cugm);
            this.cugm.pti().aaa(true, new sby(this));
            int n = 26;
            int n2 = (this.ovu() - 14) / 2;
            this.cugq = new kvo((kbr)this.amkp, null, new SFPoint(n, n2), new SFSize(26, 14), this.amkp.annr.awhl);
            this.cugq.abw(sjj.cwbt);
            this.aal(this.cugq);
            this.cugr = new kvo((kbr)this.amkp, null, new SFPoint(n + 1, n2 + 1), new SFSize(24, 12), this.amkp.annr.awhl);
            this.cugr.abw(sjj.cwbv);
            this.aal(this.cugr);
            this.cugs = new SFComponentText(this.amkp, null, new SFPoint(n, n2), new SFSize(26, 14), new kxa(this.amkp.awtk.awim, sjj.cwby, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), "");
            this.aal(this.cugs);
        }
        this.cugm.bew(ndk2 == null);
        this.foo(this.cugt);
        if (this.ckdc != null) {
            this.ckdc.ddu(this.yhg());
        }
        this.cfmk.ddu(this.vyo());
        this.cfmk.ddw(this.epw(this.ovt()));
        this.epv(this.ovt());
    }

    public final void bzo(boolean bl) {
        if (this.cugm != null) {
            this.cugm.aaa(bl ? cugl : cugk);
        }
    }

    public final void foo(int n) {
        this.cugt = Math.max(0, n);
        if (this.cugm == null) {
            return;
        }
        boolean bl = this.cugn != null && this.cugt > 0;
        String string = this.cugt > 999 ? "999+" : String.valueOf(this.cugt);
        int n2 = Math.min(26, Math.max(14, this.amkp.aaa((kbp)this.amkp.awtk.awim, (String)string).W + 6));
        this.cugq.ddw(n2);
        this.cugr.ddw(n2 - 2);
        this.cugs.ddw(n2);
        this.cugs.bdx(bl ? string : "");
        this.cugq.bew(!bl);
        this.cugr.bew(!bl);
        this.cugs.bew(!bl);
    }

    private int yhg() {
        return this.cugn == null ? 8 : 56;
    }

    public final void aak(ndk ndk2) {
        this.ckdd = ndk2;
        if (this.ckdc == null) {
            return;
        }
        this.ckdc.bew(ndk2 == null);
        this.cfmk.ddu(this.vyo());
        this.cfmk.ddw(this.epw(this.ovt()));
        this.epv(this.ovt());
    }

    protected final void vyn() {
        this.cfmk.ddw(this.epw(this.ovt()));
        this.epv(this.ovt());
    }

    private void epv(int n) {
        this.cfmk.bew(this.epw(n) < this.ckdb);
    }

    private int vyo() {
        return this.ckdd == null ? this.yhg() : this.yhg() + 60 + 8;
    }

    private int epw(int n) {
        return this.epu(n) - 16 - this.vyo();
    }

    protected int epu(int n) {
        return n - this.arvg.ovt() - 4 - this.vyp();
    }

    private int vyp() {
        return this.amkp.aaa((kbp)this.amkp.awtk.awir, (String)this.arvc).W;
    }

    private void bal(boolean bl) {
        this.aruz.sqw().aaa(bl, this.arva);
        if (this.ckdc != null) {
            this.ckdc.pti().aaa(bl, this.ckde);
        }
    }
}

