// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class rwd
extends lay {
    static final String cshm = "mastery_lesson";
    static final int cshn = 720;
    static final int csho = 14;
    static final int cshp = 64;
    static final int cshq = 196;
    static final int cshr = 692;
    static final int cshs = 74;
    static final int csht = 52;
    static final int cshu = 16;
    static final int cshv = 104;
    static final int cshw = 30;
    static final int cshx = 172;
    static final int cshy = 660;
    static final int cshz = 52;
    static final int csia = 240;
    static final int csib = 120;
    static final int csic = 34;
    static final int csid = 120;
    static final int csie = 274;
    static final int csif = 322;
    static final double csig = 0.0;
    static final String bhex = "Masteries";
    static final String csih = "A quick word before you pick your path.";
    static final String[] csii = new String[]{"Your path is a mastery", "Abilities and aura", "Steal souls"};
    static final String[] csij = new String[]{"Your first mastery is free. Every monster you kill makes it stronger.", "Your mastery unlocks new abilities as it levels, and an aura at level {auraLevel}. The aura runs on souls, and you set how strong it is in the Mastery Track.", "Once you have a mastery, the monsters you kill give up their souls as essence. Stronger monsters' souls grant more essence."};
    static final String csik = "Next";
    static final String csil = "I understand";
    static final String csim = "Back";
    static final String csin = "gui/resources/slayer_soul_rising.dds";
    static final String csio = "gui/resources/mastery_essence.dds";
    private final SFGuiDarkfall csip;
    private final rvh csiq;
    private final rvh csir;
    private final lfp csis;
    private final lfp csit;
    private final String[] csiu;
    private final String[][] csiv;
    private int atqs;
    private int csiw = -1;
    private double csix;
    private int csiy = Integer.MIN_VALUE;
    private boolean Finished;
    private final ndk csiz = new rwe(this);
    private final ndk csja = new rwf(this);

    public rwd(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, sFGuiDarkfall.axln.ovw().getPointToCenter(new SFSize(720, 322)), new SFSize(720, 322));
        this.csip = sFGuiDarkfall;
        this.csiq = new rvh(sFGuiDarkfall, this);
        this.csir = new rvh(sFGuiDarkfall, this);
        this.csiu = new String[csij.length];
        for (int i = 0; i < csij.length; ++i) {
            this.csiu[i] = rwd.coy(csij[i]);
        }
        this.csiv = rwd.xzd();
        this.csiq.aql(720, 322);
        this.csiq.aaa(bhex, 14, 12, 692, 24, sFGuiDarkfall.awtk.awip, rvh.csak, SFComponentText$ALIGNMENT_X.CENTER);
        this.csiq.aaa(csih, 14, 36, 692, 18, sFGuiDarkfall.awtk.awim, rvh.csam, SFComponentText$ALIGNMENT_X.CENTER);
        this.csiq.aab(14, 64, 692, 196, rvh.csaj);
        this.csiq.aaa(14, 64, 692, 196, 1, rvh.csah);
        this.csit = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(14, 274), new SFSize(120, 34), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, csim);
        this.csit.pti().aaa(true, this.csja);
        this.aal(this.csit);
        this.csis = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(240, 274), new SFSize(240, 34), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, csik);
        this.csis.pti().aaa(true, this.csiz);
        this.aal(this.csis);
        this.aap(0, sFGuiDarkfall.axkj.ryj());
    }

    static boolean aar(SFGuiDarkfall sFGuiDarkfall) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        return sFPveMasteryConfig != null && sFPveMasteryConfig.isSystemEnabled() && !sFGuiDarkfall.anvb.ayx(cshm);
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
        String string = rwd.aqq(this.atqs, csii.length) < 0 ? csil : csik;
        this.csis.setText((String)(n > 0 ? string + " (" + n + ")" : string));
        this.csis.bga(n > 0);
    }

    static int aab(double d, double d2, double d3, boolean bl) {
        if (bl) {
            return 0;
        }
        int n = (int)Math.ceil(d);
        return Math.max(0, Math.min(n, (int)Math.ceil(d - (d3 - d2))));
    }

    static int aqq(int n, int n2) {
        return n + 1 < n2 ? n + 1 : -1;
    }

    private void aap(int n, double d) {
        this.atqs = n;
        if (n > this.csiw) {
            this.csix = d;
        }
        this.csir.clear();
        this.csir.aab(csii[n], 14, 74, 692, this.csip.awtk.awip);
        String[] stringArray = this.csiv[n];
        int n2 = 14 + (692 - (stringArray.length * 52 + (stringArray.length - 1) * 16)) / 2;
        for (int i = 0; i < stringArray.length; ++i) {
            this.csir.aae(stringArray[i], n2 + i * 68, 104, 52);
        }
        this.csir.aaa(this.csiu[n], 30, 172, 660, 52, this.csip.awtk.awin, rvh.csal);
        this.csir.aaa(n + 1 + " of " + csii.length, 586, 274, 120, 34, this.csip.awtk.awim, rvh.csam, SFComponentText$ALIGNMENT_X.RIGHT);
        this.csit.bga(n == 0);
        this.csiy = Integer.MIN_VALUE;
        this.aej(d);
    }

    void cyp() {
        double d = this.csip.axkj.ryj();
        if (this.Finished || rwd.aab(0.0, this.csix, d, this.atqs <= this.csiw) > 0) {
            return;
        }
        this.csiw = Math.max(this.csiw, this.atqs);
        int n = rwd.aqq(this.atqs, csii.length);
        if (n >= 0) {
            this.aap(n, d);
            return;
        }
        this.Finished = true;
        this.csis.setText("...");
        this.csis.bga(true);
        this.csit.bga(true);
        try {
            this.csip.anvb.ayy(cshm);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFWindowMasteryLesson", "could not mark the lesson seen: " + String.valueOf(runtimeException));
        }
    }

    void xzc() {
        if (this.Finished || this.atqs == 0) {
            return;
        }
        this.aap(this.atqs - 1, this.csip.axkj.ryj());
    }

    void aad(String string, RuntimeException runtimeException) {
        this.Finished = true;
        nhv.aav(5, "SFWindowMasteryLesson", string + "() failed, the lesson is skipped: " + String.valueOf(runtimeException));
    }

    static String coy(String string) {
        return string.replace("{auraLevel}", String.valueOf(2)).replace("{duration}", rwt.fni(3600));
    }

    private static String[][] xzd() {
        int n = rwq.csmw.length;
        String[] stringArray = new String[n];
        String[] stringArray2 = new String[n];
        for (int i = 0; i < n; ++i) {
            stringArray[i] = "gui/resources/mastery_emblem_" + rwq.csmx[i] + ".dds";
            stringArray2[i] = rwt.fnk(rwq.csmw[i]);
        }
        return new String[][]{stringArray, stringArray2, {csin, csio}};
    }
}

