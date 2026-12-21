// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Locale;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class rwg
extends lay {
    static final String csjd = "mastery_path_lesson";
    static final int csje = 720;
    static final int csjf = 14;
    static final int csjg = 64;
    static final int csjh = 200;
    static final int csji = 692;
    static final int csjj = 74;
    static final int csjk = 52;
    static final int csjl = 16;
    static final int csjm = 104;
    static final int csjn = 112;
    static final int csjo = 160;
    static final int csjp = 18;
    static final int csjq = 178;
    static final int csjr = 16;
    static final int csjs = 30;
    static final int csjt = 204;
    static final int csju = 172;
    static final int csjv = 660;
    static final int csjw = 52;
    static final int csjx = 240;
    static final int csjy = 120;
    static final int csjz = 34;
    static final int cska = 120;
    static final int cskb = 278;
    static final int cskc = 326;
    static final double cskd = 0.0;
    static final int cske = 0;
    static final String cskf = "Masteries";
    static final String cskg = "Before you head out.";
    static final String[] cskh = new String[]{"Your path: {mastery}", "How masteries work"};
    static final String[] cski = new String[]{"{first} is yours already. Keep killing and {mastery} unlocks the rest as it levels.", "Your kills level whichever mastery is active. Open Mastery on the main menu to check your progress or switch."};
    static final String cskj = "Next";
    static final String cskk = "I understand";
    static final String cskl = "Back";
    static final String cskm = "Level ";
    private final SFGuiDarkfall cskn;
    private final rvh csko;
    private final rvh cskp;
    private final lfp cskq;
    private final lfp cskr;
    private final String[] csks;
    private final String[] cskt;
    private final String[] csku;
    private final String[] cskv;
    private final int[] cskw;
    private final int cskx;
    private final String[] csky;
    private int atqs;
    private int csiw = -1;
    private double csix;
    private int csiy = Integer.MIN_VALUE;
    private boolean Finished;
    private final ndk cskz = new rwh(this);
    private final ndk csla = new rwi(this);

    public rwg(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        super(sFGuiDarkfall, null, sFGuiDarkfall.axln.ovw().getPointToCenter(new SFSize(720, 326)), new SFSize(720, 326));
        String[] stringArray;
        this.cskn = sFGuiDarkfall;
        this.csko = new rvh(sFGuiDarkfall, this);
        this.cskp = new rvh(sFGuiDarkfall, this);
        this.cskx = n2;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !qsz.elf(n)) {
            throw new IllegalStateException("no mastery config or no mastery " + n);
        }
        int[] nArray = rwg.fnd(n);
        boolean bl = qsz.elt(n);
        int n3 = bl ? rwg.aar(nArray, 2) : -1;
        int n4 = nArray.length + (bl ? 1 : 0);
        String[] stringArray2 = new String[n4];
        String[] stringArray3 = new String[n4];
        int[] nArray2 = new int[n4];
        int n5 = 0;
        for (int i = 0; i <= nArray.length; ++i) {
            if (i == n3) {
                stringArray2[n5] = rwt.fnk(n);
                stringArray3[n5] = qsz.els(n);
                nArray2[n5++] = 2;
            }
            if (i == nArray.length) break;
            qsx qsx2 = rwg.aaa(sFPveMasteryConfig.getAlterations(n), nArray[i]);
            if (qsx2 == null) continue;
            stringArray2[n5] = rwg.aaa(qsx2, n);
            stringArray3[n5] = rwg.afy(qsx2.vvb(), qsx2.getName());
            nArray2[n5++] = nArray[i];
        }
        if (n5 == 0) {
            throw new IllegalStateException("mastery " + n + " has no ladder");
        }
        this.csku = Arrays.copyOf(stringArray2, n5);
        this.cskv = Arrays.copyOf(stringArray3, n5);
        this.cskw = Arrays.copyOf(nArray2, n5);
        if (bl) {
            String[] stringArray4 = new String[2];
            stringArray4[0] = rwg.flu(n);
            stringArray = stringArray4;
            stringArray4[1] = rwt.fnk(n);
        } else {
            String[] stringArray5 = new String[1];
            stringArray = stringArray5;
            stringArray5[0] = rwg.flu(n);
        }
        this.csky = stringArray;
        String string = rwg.afy(qsz.elj(n), qsz.eli(n));
        this.csks = new String[cskh.length];
        this.cskt = new String[cski.length];
        for (int i = 0; i < cski.length; ++i) {
            this.csks[i] = rwg.aan(cskh[i], string, this.cskv[0]);
            this.cskt[i] = rwg.aan(cski[i], string, this.cskv[0]);
        }
        this.csko.aql(720, 326);
        this.csko.aaa(cskf, 14, 12, 692, 24, sFGuiDarkfall.awtk.awip, rvh.csak, SFComponentText$ALIGNMENT_X.CENTER);
        this.csko.aaa(cskg, 14, 36, 692, 18, sFGuiDarkfall.awtk.awim, rvh.csam, SFComponentText$ALIGNMENT_X.CENTER);
        this.csko.aab(14, 64, 692, 200, rvh.csaj);
        this.csko.aaa(14, 64, 692, 200, 1, rvh.csah);
        this.cskr = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(14, 278), new SFSize(120, 34), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, cskl);
        this.cskr.pti().aaa(true, this.csla);
        this.aal(this.cskr);
        this.cskq = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(240, 278), new SFSize(240, 34), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, cskj);
        this.cskq.pti().aaa(true, this.cskz);
        this.aal(this.cskq);
        this.aap(0, sFGuiDarkfall.axkj.ryj());
    }

    static boolean aar(SFGuiDarkfall sFGuiDarkfall) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        return sFPveMasteryConfig != null && sFPveMasteryConfig.isSystemEnabled() && !sFGuiDarkfall.anvb.ayx(csjd);
    }

    boolean cyn() {
        return this.Finished;
    }

    void aej(double d) {
        if (this.Finished) {
            return;
        }
        int n = rwd.aab(0.0, this.csix, d, this.atqs <= this.csiw);
        if (n == 0) {
            this.csiw = Math.max(this.csiw, this.atqs);
        }
        if (n == this.csiy) {
            return;
        }
        this.csiy = n;
        String string = rwd.aqq(this.atqs, cskh.length) < 0 ? cskk : cskj;
        this.cskq.setText((String)(n > 0 ? string + " (" + n + ")" : string));
        this.cskq.bga(n > 0);
    }

    static boolean abl(int n, int n2, int n3, int n4) {
        return n == n3 && n2 > n3 && n2 < n4;
    }

    static boolean aaa(boolean bl, boolean bl2, int n, int n2, int n3) {
        return bl && !bl2 && n > 0 && n2 == n && n3 >= 1;
    }

    static int aar(int[] nArray, int n) {
        int n2 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] > n) continue;
            ++n2;
        }
        return n2;
    }

    private void aap(int n, double d) {
        int n2;
        this.atqs = n;
        if (n > this.csiw) {
            this.csix = d;
        }
        this.cskp.clear();
        this.cskp.aab(this.csks[n], 14, 74, 692, this.cskn.awtk.awip);
        if (n == 0) {
            this.xze();
            n2 = 204;
        } else {
            this.acr(this.csky);
            n2 = 172;
        }
        this.cskp.aaa(this.cskt[n], 30, n2, 660, 52, this.cskn.awtk.awin, rvh.csal);
        this.cskp.aaa(n + 1 + " of " + cskh.length, 586, 278, 120, 34, this.cskn.awtk.awim, rvh.csam, SFComponentText$ALIGNMENT_X.RIGHT);
        this.cskr.bga(n == 0);
        this.csiy = Integer.MIN_VALUE;
        this.aej(d);
    }

    private void xze() {
        int n = 14 + (692 - this.cskw.length * 112) / 2;
        for (int i = 0; i < this.cskw.length; ++i) {
            int n2 = n + i * 112;
            boolean bl = this.cskw[i] <= this.cskx;
            kvo kvo2 = this.cskp.aae(this.csku[i], n2 + 30, 104, 52);
            if (!bl) {
                kvo2.abw(rvh.csaq);
            }
            this.cskp.aaa(this.cskv[i], n2, 160, 112, 18, this.cskn.awtk.awin, bl ? rvh.csal : rvh.csap, SFComponentText$ALIGNMENT_X.CENTER);
            this.cskp.aaa(cskm + this.cskw[i], n2, 178, 112, 16, this.cskn.awtk.awim, bl ? rvh.csan : rvh.csam, SFComponentText$ALIGNMENT_X.CENTER);
        }
    }

    private void acr(String[] stringArray) {
        int n = 14 + (692 - (stringArray.length * 52 + (stringArray.length - 1) * 16)) / 2;
        for (int i = 0; i < stringArray.length; ++i) {
            this.cskp.aae(stringArray[i], n + i * 68, 104, 52);
        }
    }

    void cyp() {
        double d = this.cskn.axkj.ryj();
        if (this.Finished || rwd.aab(0.0, this.csix, d, this.atqs <= this.csiw) > 0) {
            return;
        }
        this.csiw = Math.max(this.csiw, this.atqs);
        int n = rwd.aqq(this.atqs, cskh.length);
        if (n >= 0) {
            this.aap(n, d);
            return;
        }
        this.Finished = true;
        this.cskq.setText("...");
        this.cskq.bga(true);
        this.cskr.bga(true);
        try {
            this.cskn.anvb.ayy(csjd);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFWindowMasteryPathLesson", "could not mark the path lesson seen: " + String.valueOf(runtimeException));
        }
    }

    void xzc() {
        if (this.Finished || this.atqs == 0) {
            return;
        }
        this.aap(this.atqs - 1, this.cskn.axkj.ryj());
    }

    void aad(String string, RuntimeException runtimeException) {
        this.Finished = true;
        nhv.aav(5, "SFWindowMasteryPathLesson", string + "() failed, the path lesson is skipped: " + String.valueOf(runtimeException));
    }

    static String aan(String string, String string2, String string3) {
        return string.replace("{mastery}", string2).replace("{first}", string3);
    }

    private static int[] fnd(int n) {
        int n2 = qsz.elc(n);
        int n3 = 0;
        int[] nArray = new int[5];
        for (int i = 0; i < nArray.length; ++i) {
            int n4 = qsz.ali(n, i);
            if (n4 <= 0 || n4 > n2) continue;
            nArray[n3++] = n4;
        }
        return Arrays.copyOf(nArray, n3);
    }

    private static qsx aaa(qsx[] qsxArray, int n) {
        for (int i = 0; i < qsxArray.length; ++i) {
            if (qsxArray[i] == null || qsxArray[i].vja() != n) continue;
            return qsxArray[i];
        }
        return null;
    }

    private static String aaa(qsx qsx2, int n) {
        String string = qsx2.vjb();
        if (string == null || string.length() == 0) {
            return rwg.flu(n);
        }
        while (string.indexOf("//") >= 0) {
            string = string.replace("//", "/");
        }
        return string;
    }

    private static String flu(int n) {
        return "gui/resources/mastery_emblem_" + qsz.eli(n).toLowerCase(Locale.ENGLISH) + ".dds";
    }

    private static String afy(String string, String string2) {
        if (string == null || string.length() == 0) {
            return string2 == null ? "" : string2;
        }
        String string3 = hhp.akxx.ayf(string);
        return string3 == null || string3.length() == 0 || string.equals(string3) ? (string2 == null ? "" : string2) : string3;
    }
}

