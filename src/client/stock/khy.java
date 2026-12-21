// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class khy
extends kgd {
    final SFGuiDarkfall ayix;
    final kip ayiy;
    private final SFComponentText ayiz;
    private final SFComponentText ayja;
    private final SFComponentText ayjb;
    final let ayjc;
    final lfp ayjd;
    private final SFComponentText ayje;
    private final lfp ayjf;
    private final lfp ayjg;
    private final SFComponentText ayjh;
    private final SFComponentText ayji;
    private final SFComponentText ayjj;
    private final SFComponentText ayjk;
    private final SFComponentText ayjl;
    private final SFComponentText ayjm;
    private final lfp ayjn;
    private final lfp ayjo;
    private final lfp ayjp;
    private kvo ayjq;
    private nkh ayjr = null;
    private static final int ayjs = 48;
    private int ayjt = 0;
    private final lfp ayju;
    private final lfp ayjv;
    private final lfp ayjw;
    private final lfp ayjx;
    private final lfp ayjy;
    private final lfp ayjz;
    final let ayka;
    private final lfp aykb;
    final lfp aykc;
    boolean aykd = true;
    private final lev ayke;
    private final laz aykf;
    private int clqb = 0;
    private final SFComponentText aykg;
    private final List aykh = new ArrayList();
    private static final int ayki = 0;
    private static final int aykj = 1;
    private static final int aykk = 2;
    private static final int aykl = 3;
    private static final int aykm = 4;
    private static final int aykn = 5;
    int ayko = 5;
    private static final int aykp = 16;
    private static final int aykq = 8;
    private static final int aykr = 34;
    private static final int ayks = 22;
    private static final int aykt = 30;
    private static final int ayku = 18;
    private static final int aykv = 28;
    private static final int aykw = 28;
    private static final int aykx = 28;
    private static final int ayky = 6;
    private static final int aykz = 220;
    private static final int ayla = 100;
    private static final int aylb = 200;
    private static final int aylc = 7;
    private static final int ayld = 50;
    private static final int ayle = 240;
    private static final int aylf = 90;
    private static final int aylg = 64;
    private static final int aylh = 110;
    private static final int ayli = 280;
    private static final int aylj = 140;
    private static final int aylk = 140;
    private static final int ayll = 720;
    boolean aylm = false;
    int ayln = 0;
    private static final int aylo = 0;
    private static final int aylp = 1;
    private static final int aylq = 2;
    int aylr = 0;
    private int ayls = -1;
    private String aylt = "";
    private nkh aylu = null;
    private static final double aylv = 15.0;
    nkj aylw = null;
    private boolean aylx = false;
    cim ayly = null;
    final List aylz = new ArrayList();
    private final kwy ayma = new kwz(new kbp("Arial", 10, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy aymb = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy aymc = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final ndk aymd = new kid(this);
    private final ndk ayme = new kie(this);
    private final ndk aymf = new kif(this);
    private final ndk aymg = new kig(this);
    private final ndk aymh = new kih(this);
    private final ndk aymi = new kii(this);
    private final ndk aymj = new kij(this);
    private final ndk aymk = new kik(this);
    private final ndk ayml = new kia(this);
    private final ndk aymm = new kib(this);
    private static final int aymn = 51;
    private static nkh aymo;
    private static nkh aymp;
    private static nkh aymq;
    private static nkh aymr;
    private static nkh ayms;
    private static nkh aymt;
    private final kio aymu = new kic(this);

    public khy(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        int n;
        this.ayix = sFGuiDarkfall;
        this.ayiy = new kip();
        int n2 = Math.max(0, this.ovt() - 32);
        int n3 = 8;
        this.ayiz = new SFComponentText(sFGuiDarkfall, "Meditation header", new SFPoint(16, n3), new SFSize(n2, 34), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.bstq.fjh());
        this.aal(this.ayiz);
        int n4 = 536;
        int n5 = 16 + Math.max(0, n2 - 536);
        int n6 = n3 += 34;
        this.ayja = new SFComponentText(sFGuiDarkfall, "Meditation stats", new SFPoint(n5, n6), new SFSize(536, 22), this.ayma, "");
        this.aal(this.ayja);
        this.ayjb = new SFComponentText(sFGuiDarkfall, "Buy meditation points label", new SFPoint(n5, (n6 += 22) + 4), new SFSize(220, 22), this.ayma, nfb.bstu.fjh());
        this.aal(this.ayjb);
        int n7 = n5 + 220 + 8;
        this.ayjc = new let(sFGuiDarkfall, "Buy meditation points edit", new SFPoint(n7, n6 + 2), new SFSize(100, 26), sFGuiDarkfall.axag, 7);
        this.aal(this.ayjc);
        int n8 = n7 + 100 + 8;
        this.ayjd = new lfp((kbr)sFGuiDarkfall, "Buy meditation points button", new SFPoint(n8, n6 + 2), new SFSize(200, 26), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bstv.fjh());
        this.aal(this.ayjd);
        this.ayje = new SFComponentText(sFGuiDarkfall, "Buy meditation points status", new SFPoint(n5, n6 += 30), new SFSize(536, 18), this.aymb, "");
        this.aal(this.ayje);
        n6 += 18;
        this.ayjf = new lfp((kbr)sFGuiDarkfall, "Meditation enable toggle", new SFPoint(16, n3 + 2), new SFSize(280, 24), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyx, "");
        this.aal(this.ayjf);
        this.ayjg = new lfp((kbr)sFGuiDarkfall, "Meditation continue toggle", new SFPoint(16, (n3 += 28) + 2), new SFSize(280, 24), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyx, "");
        this.aal(this.ayjg);
        n3 += 28;
        this.ayjt = n3 = Math.max(n3, n6) + 6;
        int n9 = 72;
        int n10 = 280;
        this.ayjh = new SFComponentText(sFGuiDarkfall, "Active meditation header", new SFPoint(72, n3), new SFSize(280, 22), this.ayma, "");
        this.aal(this.ayjh);
        int n11 = n = 360;
        int n12 = n;
        int n13 = n12 + 140 + 8;
        this.ayjn = new lfp((kbr)sFGuiDarkfall, "Stop active meditation button", new SFPoint(n11, n3), new SFSize(140, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsus.fjh());
        this.aal(this.ayjn);
        this.ayjo = new lfp((kbr)sFGuiDarkfall, "Confirm staged meditation button", new SFPoint(n12, n3), new SFSize(140, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsut.fjh());
        this.aal(this.ayjo);
        this.ayjp = new lfp((kbr)sFGuiDarkfall, "Cancel staged meditation button", new SFPoint(n13, n3), new SFSize(140, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsuu.fjh());
        this.aal(this.ayjp);
        int n14 = Math.max(0, n2 - 56);
        int n15 = 180;
        int n16 = 260;
        this.ayji = new SFComponentText(sFGuiDarkfall, "Active meditation level", new SFPoint(72, n3 += 22), new SFSize(n14, 18), this.aymb, "");
        this.aal(this.ayji);
        this.ayjj = new SFComponentText(sFGuiDarkfall, null, new SFPoint(72, n3 += 18), new SFSize(180, 16), this.aymb, "");
        this.aal(this.ayjj);
        this.ayjk = new SFComponentText(sFGuiDarkfall, null, new SFPoint(260, n3), new SFSize(180, 16), this.aymb, "");
        this.aal(this.ayjk);
        this.ayjl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(72, n3 += 16), new SFSize(180, 16), this.aymb, "");
        this.aal(this.ayjl);
        this.ayjm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(260, n3), new SFSize(180, 16), this.aymb, "");
        this.aal(this.ayjm);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, "Search label", new SFPoint(16, (n3 += 22) + 4), new SFSize(50, 20), this.ayma, nfb.bsvd.fjh());
        this.aal(sFComponentText);
        int n17 = 74;
        this.ayka = new let(sFGuiDarkfall, "Meditation search edit", new SFPoint(n17, n3 + 2), new SFSize(240, 24), sFGuiDarkfall.axag, 64);
        this.aal(this.ayka);
        int n18 = n17 + 240 + 8;
        this.aykb = new lfp((kbr)sFGuiDarkfall, "Meditation search clear button", new SFPoint(n18, n3 + 2), new SFSize(90, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsvf.fjh());
        this.aal(this.aykb);
        int n19 = n18 + 90 + 8;
        this.aykc = new lfp((kbr)sFGuiDarkfall, "Meditation hide-locked toggle", new SFPoint(n19, n3 + 2), new SFSize(140, 24), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyx, "");
        this.aal(this.aykc);
        int n20 = (n3 += 28) + 24;
        int n21 = n20 - 24 + 1;
        this.ayju = this.aaa("Sub-tab All", 16, n21, nfb.bsux.fjh());
        this.ayjv = this.aaa("Sub-tab Attributes", 134, n21, nfb.bsuy.fjh());
        this.ayjw = this.aaa("Sub-tab Weapons", 252, n21, nfb.bsuz.fjh());
        this.ayjx = this.aaa("Sub-tab Primary", 370, n21, nfb.bsva.fjh());
        this.ayjy = this.aaa("Sub-tab Elemental", 488, n21, nfb.bsvb.fjh());
        this.ayjz = this.aaa("Sub-tab Specialty", 606, n21, nfb.bsvc.fjh());
        int n22 = Math.max(0, this.ovu() - n20);
        SFSize sFSize2 = new SFSize(this.ovt(), n22);
        this.ayke = new lev(sFGuiDarkfall, null, new SFPoint(0, n20), sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.ayke.aaa(sFGuiDarkfall.awyn);
        this.clqb = n20;
        this.aal(this.ayke);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.aykf = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.ayke.pvk().ouf().aaa(this.aykf);
        int n23 = Math.max(0, sFSize3.W - 32);
        this.aykg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 6), new SFSize(n23, 32), this.aymc, nfb.bstr.fjh());
        this.aykg.bew(true);
        this.aykf.aal(this.aykg);
        this.ayjd.pti().aaa(true, this.aymd);
        this.ayjf.pti().aaa(true, this.ayme);
        this.ayjg.pti().aaa(true, this.aymf);
        this.ayjn.pti().aaa(true, this.aymg);
        this.ayjo.pti().aaa(true, this.aymi);
        this.ayjp.pti().aaa(true, this.aymj);
        this.ayka.pvj().mvk().aaa(true, this.aymk);
        this.aykb.pti().aaa(true, this.aymm);
        this.aykc.pti().aaa(true, this.ayml);
        this.ayju.pti().aaa(true, this.dey(5));
        this.ayjv.pti().aaa(true, this.dey(0));
        this.ayjw.pti().aaa(true, this.dey(1));
        this.ayjx.pti().aaa(true, this.dey(2));
        this.ayjy.pti().aaa(true, this.dey(3));
        this.ayjz.pti().aaa(true, this.dey(4));
        this.ayiy.aaa(this);
        this.aax(false, false);
        this.pfn();
        if (this.aykc != null) {
            this.aykc.bgn(this.aykd);
        }
        this.pfv();
        this.bfr(false);
        this.pfy();
    }

    private lfp aaa(String string, int n, int n2, String string2) {
        lfp lfp2 = new lfp((kbr)this.ayix, string, new SFPoint(n, n2), new SFSize(110, 24), SFControlButton$Mode.Toggle, this.ayix.axal, string2);
        this.aal(lfp2);
        return lfp2;
    }

    void pfn() {
        if (this.ayju != null) {
            this.ayju.bgn(this.ayko == 5);
        }
        if (this.ayjv != null) {
            this.ayjv.bgn(this.ayko == 0);
        }
        if (this.ayjw != null) {
            this.ayjw.bgn(this.ayko == 1);
        }
        if (this.ayjx != null) {
            this.ayjx.bgn(this.ayko == 2);
        }
        if (this.ayjy != null) {
            this.ayjy.bgn(this.ayko == 3);
        }
        if (this.ayjz != null) {
            this.ayjz.bgn(this.ayko == 4);
        }
    }

    private ndk dey(int n) {
        return new khz(this, n);
    }

    public void aaa(cim cim2) {
        long l;
        this.ayly = cim2;
        this.pfp();
        long l2 = cim2 == null ? 0L : cim2.pip;
        long l3 = l = cim2 == null ? 0L : cim2.piq;
        if (this.ayja != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(nfb.bsts.fjh()).append(": ").append(l2).append("  /  ").append(nfb.bstt.fjh()).append(": ").append(l);
            this.ayja.bdx(stringBuilder.toString());
        }
        boolean bl = cim2 != null && cim2.pir;
        boolean bl2 = cim2 != null && cim2.pis;
        this.aax(bl, bl2);
        this.aab(cim2);
        if (this.aylr != 0) {
            this.pfr();
        } else {
            this.pft();
        }
        this.pfy();
    }

    public void ahw(int n, int n2) {
        this.bdf(khy.dfe(n2));
    }

    int pfo() {
        if (this.ayjc == null) {
            return 0;
        }
        String string = this.ayjc.pvj().mvl();
        if (string == null) {
            return 0;
        }
        if ((string = string.trim()).length() == 0) {
            return 0;
        }
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c >= '0' && c <= '9') continue;
            return 0;
        }
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    void pfp() {
        if (this.aylm) {
            this.aylm = false;
            this.ayln = 0;
            if (this.ayjd != null) {
                this.ayjd.setText(nfb.bstv.fjh());
            }
        }
    }

    String aad(int n, long l) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(nfb.bstw.fjh()).append(" ").append(n).append(" / ").append(l).append("g");
        return stringBuilder.toString();
    }

    void bdf(String string) {
        if (this.ayje != null) {
            this.ayje.bdx(string == null ? "" : string);
        }
    }

    private void aax(boolean bl, boolean bl2) {
        if (this.ayjf != null) {
            this.ayjf.setText(bl ? nfb.bsui.fjh() : nfb.bsuh.fjh());
            this.ayjf.bgn(bl);
        }
        if (this.ayjg != null) {
            this.ayjg.setText(bl2 ? nfb.bsuk.fjh() : nfb.bsuj.fjh());
            this.ayjg.bgn(bl2);
        }
    }

    void aaa(int n, String string, nkh nkh2) {
        this.aylr = 1;
        this.ayls = n;
        this.aylt = string == null ? "" : string;
        this.aylu = nkh2;
        this.pfu();
    }

    void pfq() {
        if (this.ayly == null) {
            return;
        }
        kil kil2 = this.pfx();
        if (kil2 == null) {
            return;
        }
        this.aylr = 2;
        this.ayls = -1;
        this.aylt = kil2.DisplayName == null ? "" : kil2.DisplayName;
        this.aylu = kil2.ayni;
        this.pfu();
    }

    void pfr() {
        if (this.aylr == 0) {
            return;
        }
        this.aylr = 0;
        this.ayls = -1;
        this.aylt = "";
        this.aylu = null;
        this.pft();
    }

    void pfs() {
        int n = this.aylr;
        int n2 = this.ayls;
        this.pfr();
        if (n == 1) {
            boolean bl = this.ayly != null && this.ayly.pir;
            boolean bl2 = this.ayly != null && this.ayly.pis;
            this.ayiy.aad(n2, bl, bl2);
        } else if (n == 2) {
            this.ayiy.pgd();
        }
    }

    private void pft() {
        kil kil2 = this.pfx();
        if (kil2 == null) {
            this.bfr(false);
            this.aae((nkh)null);
            return;
        }
        this.bfr(true);
        this.ayjh.bdx(nfb.bsul.fjh() + ": " + kil2.DisplayName);
        this.ayji.bdx(nfb.bsun.fjh() + ": " + khy.atr(kil2.aoex));
        long[] lArray = this.ayly == null ? null : this.ayly.piu;
        this.ayjj.bdx(this.aaa(nfb.bsuo.fjh(), lArray, 0, true));
        this.ayjk.bdx(this.aaa(nfb.bsup.fjh(), lArray, 1, true));
        this.ayjl.bdx(this.aaa(nfb.bsuq.fjh(), lArray, 2, true));
        this.ayjm.bdx(this.aaa(nfb.bsur.fjh(), lArray, 3, true));
        this.aae(kil2.ayni);
    }

    private void pfu() {
        if (this.aylr == 0) {
            return;
        }
        this.bfr(true);
        String string = this.aylr == 1 ? nfb.bsuv.fjh() : nfb.bsuw.fjh();
        this.ayjh.bdx(string + " " + this.aylt);
        this.ayji.bdx("");
        this.ayjj.bdx("");
        this.ayjk.bdx("");
        this.ayjl.bdx("");
        this.ayjm.bdx("");
        this.aae(this.aylu);
        if (this.ayjn != null) {
            this.ayjn.bew(true);
        }
        if (this.ayjo != null) {
            this.ayjo.bew(false);
        }
        if (this.ayjp != null) {
            this.ayjp.bew(false);
        }
    }

    private void aae(nkh nkh2) {
        if (nkh2 == null) {
            this.ayjr = null;
            if (this.ayjq != null) {
                this.ayjq.bew(true);
            }
            return;
        }
        if (this.ayjq == null) {
            this.ayjq = new kvo((kbr)this.ayix, "Active meditation icon", new SFPoint(16, this.ayjt), new SFSize(48, 48), nkh2);
            this.aal(this.ayjq);
            this.ayjr = nkh2;
        } else if (nkh2 != this.ayjr) {
            this.ayjq.aag(nkh2);
            this.ayjr = nkh2;
        }
        this.ayjq.bew(false);
    }

    private void bfr(boolean bl) {
        if (this.ayjn != null) {
            this.ayjn.bew(!bl);
        }
        if (this.ayjo != null) {
            this.ayjo.bew(true);
        }
        if (this.ayjp != null) {
            this.ayjp.bew(true);
        }
        if (!bl) {
            if (this.ayjh != null) {
                this.ayjh.bdx(nfb.bsum.fjh());
            }
            if (this.ayji != null) {
                this.ayji.bdx("");
            }
            if (this.ayjj != null) {
                this.ayjj.bdx("");
            }
            if (this.ayjk != null) {
                this.ayjk.bdx("");
            }
            if (this.ayjl != null) {
                this.ayjl.bdx("");
            }
            if (this.ayjm != null) {
                this.ayjm.bdx("");
            }
        }
    }

    private String aaa(String string, long[] lArray, int n, boolean bl) {
        if (!bl || lArray == null || n < 0 || n >= lArray.length) {
            return "";
        }
        long l = lArray[n];
        if (l <= 0L) {
            return string + ": -";
        }
        return string + ": " + khy.abu(l);
    }

    void pfv() {
        if (this.aykc == null) {
            return;
        }
        this.aykc.setText(this.aykd ? nfb.bsvl.fjh() : nfb.bsvk.fjh());
    }

    private String pfw() {
        if (this.ayka == null) {
            return "";
        }
        String string = this.ayka.pvj().mvl();
        if (string == null) {
            return "";
        }
        return string.trim().toLowerCase();
    }

    private void aab(cim cim2) {
        this.aylz.clear();
        if (cim2 == null || cim2.pil == null) {
            return;
        }
        int[] nArray = cim2.pil;
        float[] fArray = cim2.pim;
        boolean[] blArray = cim2.pin;
        long[] lArray = cim2.pio;
        for (int i = 0; i < nArray.length; ++i) {
            kil kil2 = new kil();
            kil2.ResourceType = nArray[i];
            kil2.aoex = fArray != null && i < fArray.length ? fArray[i] : 0.0f;
            kil2.atox = blArray != null && i < blArray.length && blArray[i];
            kil2.aynl = lArray != null && i < lArray.length ? lArray[i] : 0L;
            kil2.aynj = kil2.aoex < 0.0f;
            String string = kil2.aynm = kil2.aynj ? this.dfa(kil2.ResourceType) : "";
            if (!this.aaa(kil2)) continue;
            this.aylz.add(kil2);
        }
    }

    private boolean aaa(kil kil2) {
        int n = kil2.ResourceType;
        String string = SFGamelogicInfo.sbz().dww(n);
        if (string != null) {
            kil2.DisplayName = SFSkillConstants.bwo(n);
            if (kil2.DisplayName == null) {
                kil2.DisplayName = "";
            }
            kil2.ayni = this.dfc(n);
            kil2.zhi = this.dfd(n);
            return true;
        }
        String string2 = SFAttributeTypes.adx(n);
        if (string2 != null) {
            kil2.DisplayName = string2;
            kil2.ayni = khy.dez(n);
            kil2.zhi = 0;
            kil2.aynk = true;
            return true;
        }
        return false;
    }

    private static nkh bdg(String string) {
        return new nkh(new SFSize(51, 51), string, true);
    }

    private static nkh dez(int n) {
        switch (n) {
            case 208: {
                if (aymo == null) {
                    aymo = khy.bdg("gui/effects/ef_strength_bonus.dds");
                }
                return aymo;
            }
            case 192: {
                if (aymp == null) {
                    aymp = khy.bdg("gui/effects/ef_quickness_bonus.dds");
                }
                return aymp;
            }
            case 160: {
                if (aymq == null) {
                    aymq = khy.bdg("gui/effects/ef_dexterity_bonus.dds");
                }
                return aymq;
            }
            case 176: {
                if (aymr == null) {
                    aymr = khy.bdg("gui/effects/ef_intelligence_bonus.dds");
                }
                return aymr;
            }
            case 240: {
                if (ayms == null) {
                    ayms = khy.bdg("gui/effects/ef_wisdom_bonus.dds");
                }
                return ayms;
            }
            case 224: {
                if (aymt == null) {
                    aymt = khy.bdg("gui/effects/ef_vitality_bonus.dds");
                }
                return aymt;
            }
        }
        return null;
    }

    private String dfa(int n) {
        SFTrainingRule sFTrainingRule = dho.byx(n);
        if (sFTrainingRule == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (sFTrainingRule.Requirements != null) {
            for (del del2 : sFTrainingRule.Requirements) {
                String string;
                String string2;
                del del3;
                if (del2 instanceof SFRequirementForSkill) {
                    int n2;
                    del3 = (SFRequirementForSkill)del2;
                    string2 = ((SFRequirementForSkill)del3).getSkillName();
                    if (string2 == null || this.dfb(n2 = SFSkillConstants.aqr(string2)) >= ((SFRequirementForSkill)del3).SkillLevel) continue;
                    if (stringBuilder.length() > 0) {
                        stringBuilder.append(", ");
                    }
                    stringBuilder.append(string2.replace("s_", "")).append(" level ").append((int)((SFRequirementForSkill)del3).SkillLevel);
                    continue;
                }
                if (!(del2 instanceof SFRequirementForAttribute) || (string2 = ((SFRequirementForAttribute)(del3 = (SFRequirementForAttribute)del2)).getAttributeName()) == null || this.bdh(string = string2.replace("s_", "")) >= ((SFRequirementForAttribute)del3).AttributeValue) continue;
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(string).append(" level ").append((int)((SFRequirementForAttribute)del3).AttributeValue);
            }
        }
        if (stringBuilder.length() > 0) {
            return stringBuilder.toString();
        }
        if (sFTrainingRule.TrainingCost > 0.0f) {
            return "Buy from trainer (" + (int)sFTrainingRule.TrainingCost + "g)";
        }
        return "Buy from trainer";
    }

    private float dfb(int n) {
        hsf hsf2 = this.ayix.mfz().aofz.aag(hsa.cxo(n));
        return hsf2 == null ? 0.0f : hsf2.mkp();
    }

    private float bdh(String string) {
        now now2 = this.ayix.mfz().aofz.auoo.btz(string);
        return now2 instanceof nqs ? ((nqs)now2).sta() : 0.0f;
    }

    private nkh dfc(int n) {
        njq njq2 = (njq)SFGamelogicInfo.sbz().dxj(n);
        if (njq2 == null) {
            return null;
        }
        nkh nkh2 = njq2.fja();
        if (nkh2 == null || nkh2.btxv == null) {
            return null;
        }
        return new nkh(nkh2.btxx, nkh2.btxv, true);
    }

    private int dfd(int n) {
        if (n == SFSkillConstants.wbg || n == SFSkillConstants.wbf || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbn) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbo)) {
            return 2;
        }
        if (n == SFSkillConstants.wba || n == SFSkillConstants.wbd || n == SFSkillConstants.wbe || n == SFSkillConstants.wbk || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbv) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbt) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbu) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbw)) {
            return 3;
        }
        if (n == SFSkillConstants.wbj || n == SFSkillConstants.wbm || n == SFSkillConstants.wbh || n == SFSkillConstants.wbb || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbp) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbq) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbr) || SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wbs)) {
            return 4;
        }
        return 1;
    }

    private kil pfx() {
        for (int i = 0; i < this.aylz.size(); ++i) {
            kil kil2 = (kil)this.aylz.get(i);
            if (kil2 == null || !kil2.atox) continue;
            return kil2;
        }
        return null;
    }

    void pfy() {
        Object object;
        int n;
        if (this.aykf == null) {
            return;
        }
        String string = this.pfw();
        ArrayList<kil> arrayList = new ArrayList<kil>();
        for (n = 0; n < this.aylz.size(); ++n) {
            kil kil2 = (kil)this.aylz.get(n);
            if (kil2 == null || this.ayko != 5 && kil2.zhi != this.ayko || this.aykd && kil2.aynj) continue;
            if (string.length() > 0) {
                Object object2 = object = kil2.DisplayName == null ? "" : kil2.DisplayName.toLowerCase();
                if (((String)object).indexOf(string) < 0) continue;
            }
            arrayList.add(kil2);
        }
        khy.aek(arrayList);
        this.dev(arrayList.size());
        for (n = 0; n < this.aykh.size(); ++n) {
            ((kim)this.aykh.get(n)).pex();
        }
        n = 6;
        if (arrayList.isEmpty()) {
            if (this.aykg != null) {
                this.aykg.ddv(n);
                this.aykg.bew(false);
            }
            n += 32;
        } else {
            if (this.aykg != null) {
                this.aykg.bew(true);
            }
            for (int i = 0; i < arrayList.size(); ++i) {
                object = (kim)this.aykh.get(i);
                if (object == null) continue;
                kil kil3 = (kil)arrayList.get(i);
                ((kim)object).aaa(kil3.ResourceType, kil3.DisplayName, kil3.ayni, kil3.aoex, kil3.atox, kil3.aynk, kil3.aynl, kil3.aynm);
                ((SFComponent)object).ddv(n);
                n += 32;
            }
        }
        if (this.ayke != null) {
            int n2 = Math.max(this.ayke.ovu() - 25, n + 6);
            this.aykf.aak(new SFSize(this.aykf.ovt(), n2));
        }
    }

    private static void aek(List list) {
        for (int i = 1; i < list.size(); ++i) {
            kil kil2;
            int n;
            kil kil3 = (kil)list.get(i);
            for (n = i - 1; n >= 0 && (kil2 = (kil)list.get(n)) != null && kil3 != null; --n) {
                String string;
                String string2 = kil2.DisplayName == null ? "" : kil2.DisplayName;
                String string3 = string = kil3.DisplayName == null ? "" : kil3.DisplayName;
                if (string2.compareTo(string) <= 0) break;
                list.set(n + 1, kil2);
            }
            list.set(n + 1, kil3);
        }
    }

    private void dev(int n) {
        if (this.aykf == null) {
            return;
        }
        int n2 = Math.min(720, Math.max(0, this.aykf.ovt() - 32));
        while (this.aykh.size() < n) {
            kim kim2 = new kim(this.ayix, new SFPoint(16, 0), new SFSize(n2, 32), this.aymu);
            this.aykf.aal(kim2);
            this.aykh.add(kim2);
        }
    }

    private static String atr(float f) {
        int n;
        int n2;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 100.0f) {
            f = 100.0f;
        }
        if ((n2 = (int)((f - (float)(n = (int)f)) * 10.0f)) < 0) {
            n2 = 0;
        }
        if (n2 > 9) {
            n2 = 9;
        }
        return n + "." + n2 + " / 100";
    }

    private static String abu(long l) {
        if (l < 0L) {
            l = 0L;
        }
        long l2 = l / 86400L;
        long l3 = (l -= l2 * 86400L) / 3600L;
        long l4 = (l -= l3 * 3600L) / 60L;
        l -= l4 * 60L;
        StringBuilder stringBuilder = new StringBuilder();
        if (l2 > 0L) {
            stringBuilder.append(l2).append("d ");
        }
        if (l3 > 0L || l2 > 0L) {
            stringBuilder.append(l3).append("h ");
        }
        stringBuilder.append(l4).append("m");
        if (stringBuilder.length() == 2 && stringBuilder.charAt(0) == '0') {
            return "<1m";
        }
        return stringBuilder.toString();
    }

    private static String dfe(int n) {
        switch (n) {
            case 13: {
                return nfb.bsvm.fjh();
            }
            case 10: {
                return nfb.bsty.fjh();
            }
            case 9: {
                return nfb.bstz.fjh();
            }
            case 6: {
                return nfb.bsvo.fjh();
            }
            case 5: {
                return nfb.bsvp.fjh();
            }
            case 16: {
                return nfb.bsvq.fjh();
            }
            case 15: {
                return nfb.bsvr.fjh();
            }
            case 11: 
            case 17: {
                return nfb.bsvs.fjh();
            }
            case 12: 
            case 18: {
                return nfb.bsvt.fjh();
            }
            case 0: 
            case 14: {
                return nfb.bsvu.fjh();
            }
        }
        return nfb.bsvn.fjh();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.wgd();
    }

    private void wgd() {
        int n;
        if (this.ayke == null || this.aykf == null) {
            return;
        }
        int n2 = Math.max(0, this.ovu() - this.clqb);
        this.ayke.aak(new SFSize(this.ovt(), n2));
        int n3 = Math.max(0, this.ovt() - 25);
        this.aykf.aak(new SFSize(n3, Math.max(this.aykf.ovu(), n2 - 25)));
        int n4 = Math.min(720, Math.max(0, n3 - 32));
        for (n = 0; n < this.aykh.size(); ++n) {
            kim kim2 = (kim)this.aykh.get(n);
            if (kim2 == null) continue;
            kim2.aak(new SFSize(n4, 32));
        }
        if (this.aykg != null) {
            this.aykg.ddw(n4);
        }
        n = Math.max(0, this.ovt() - 32);
        int n5 = 536;
        int n6 = 16 + Math.max(0, n - 536);
        this.ayja.ddu(n6);
        this.ayjb.ddu(n6);
        this.ayjc.ddu(n6 + 220 + 8);
        this.ayjd.ddu(n6 + 220 + 8 + 100 + 8);
        this.ayje.ddu(n6);
        this.pfy();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.wgd();
        this.ayiy.initialize();
        if (this.ayix != null && this.ayix.axkj != null) {
            this.aylw = new nkj(this.ayix.axkj.ryj(), 15.0);
            this.ayix.axkj.rym().aaa(true, this.aymh);
            this.aylx = true;
        }
    }

    @Override
    public void cne() {
        super.cne();
        if (this.ayjd != null) {
            this.ayjd.pti().aaa(false, this.aymd);
        }
        if (this.ayjf != null) {
            this.ayjf.pti().aaa(false, this.ayme);
        }
        if (this.ayjg != null) {
            this.ayjg.pti().aaa(false, this.aymf);
        }
        if (this.ayjn != null) {
            this.ayjn.pti().aaa(false, this.aymg);
        }
        if (this.ayjo != null) {
            this.ayjo.pti().aaa(false, this.aymi);
        }
        if (this.ayjp != null) {
            this.ayjp.pti().aaa(false, this.aymj);
        }
        if (this.ayka != null) {
            this.ayka.pvj().mvk().aaa(false, this.aymk);
        }
        if (this.aykb != null) {
            this.aykb.pti().aaa(false, this.aymm);
        }
        if (this.aykc != null) {
            this.aykc.pti().aaa(false, this.ayml);
        }
        if (this.aylx && this.ayix != null && this.ayix.axkj != null) {
            this.ayix.axkj.rym().aaa(false, this.aymh);
            this.aylx = false;
        }
        this.ayiy.abg();
    }
}

