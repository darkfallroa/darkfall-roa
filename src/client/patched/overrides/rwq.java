// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class rwq
extends lay {
    static final int csmo = 720;
    static final int csmp = 14;
    static final int csmq = 10;
    static final int csmr = 130;
    static final int csms = 64;
    static final int csmt = 196;
    static final int csmu = 280;
    static final int csmv = 34;
    static final int[] csmw = new int[]{1, 2, 3, 5, 7};
    static final String[] csmx = new String[]{"berserker", "cutthroat", "vanguard", "oracle", "deadeye"};
    static final String[] csmy = new String[]{"Berserker", "Cutthroat", "Vanguard", "Oracle", "Deadeye"};
    static final String[] csmz = new String[]{"mastery_role_dps", "mastery_role_dps", "mastery_role_tank", "mastery_role_healer", "mastery_role_dps"};
    static final String[] csna = new String[]{"Damage", "Damage", "Tank", "Healer", "Damage"};
    static final String[] csnb = new String[]{"Two-handers and rage. Deadlier as you bleed.", "Knives and bleeds. Strike from behind.", "Shield and taunts. Hold the line.", "Staff and mending. Keep your allies up.", "Bow and precision. Kill from range."};
    static final String[][] csnc = new String[][]{{"Bloodthirst", "Frenzy", "Enrage"}, {"Opening", "Gore", "Red Harvest"}, {"Provoke", "Aegis", "Unbroken Line"}, {"Communion", "Healing Ward", "Sanctuary"}, {"Bullseye", "Breach", "Phantom Quiver"}};
    static final int csnd = 0;
    private static final double csne = 6.0;
    final SFGuiDarkfall csnf;
    private final rvh csng;
    private final rvh csnh;
    private final rvh csni;
    private final rvi csnj;
    private final kvo[][] csnk = new kvo[csmw.length][];
    private final SFComponentText[] csnl = new SFComponentText[csmw.length];
    private final SFComponentText csnm;
    private final lfp csnn;
    private int cijl = -1;
    private double csml = -1.0;
    private final ndk csno = new rwr(this);

    static int fne(int n) {
        return 14 + n * 140;
    }

    public rwq(SFGuiDarkfall sFGuiDarkfall) {
        super((kbr)((Object)sFGuiDarkfall), null, sFGuiDarkfall.axln.ovw().getPointToCenter(new SFSize(720, rwq.xzg())), new SFSize(720, rwq.xzg()));
        int n;
        this.csnf = sFGuiDarkfall;
        this.csng = new rvh(sFGuiDarkfall, (kay)this);
        this.csnh = new rvh(sFGuiDarkfall, (kay)this);
        this.csni = new rvh(sFGuiDarkfall, (kay)this);
        int n2 = rwq.xzg();
        this.csnj = this.csng.xxx();
        this.csnj.aqm(720, n2);
        this.csng.aaa("Choose your path", 14, 12, 692, 24, sFGuiDarkfall.awtk.awip, rvh.csak, SFComponentText.ALIGNMENT_X.CENTER);
        this.csng.aaa("Every Slayer walks a path. Click one to see what it does.", 14, 36, 692, 18, sFGuiDarkfall.awtk.awim, rvh.csam, SFComponentText.ALIGNMENT_X.CENTER);
        for (n = 0; n < csmw.length; ++n) {
            int n3 = rwq.fne(n);
            this.csnh.aab(n3, 64, 130, 196, rvh.csaj);
            this.csnk[n] = this.csnh.aaa(n3, 64, 130, 196, 1, rvh.csah);
            this.csnh.aae("gui/resources/mastery_emblem_" + csmx[n] + ".dds", n3 + 29, 74, 72);
            this.csnl[n] = this.csnh.aaa(csmy[n], n3, 152, 130, 22, sFGuiDarkfall.awtk.awip, rvh.csal, SFComponentText.ALIGNMENT_X.CENTER);
            this.csnh.aae("gui/resources/" + csmz[n] + ".dds", n3 + 65 - 34, 178, 16);
            this.csnh.aaa(csna[n], n3 + 65 - 14, 176, 60, 20, sFGuiDarkfall.awtk.awim, rvh.csam, SFComponentText.ALIGNMENT_X.LEFT);
            this.csnh.aaa(csnb[n], n3 + 10, 204, 110, sFGuiDarkfall.awtk.awim, rvh.csam);
        }
        this.csnm = this.csng.aaa("Your first mastery is free. Others cost 10 gold at a Slayer Master. Your aura and capstone run on essence.", 14, n2 - 26, 692, 18, sFGuiDarkfall.awtk.awil, rvh.csam, SFComponentText.ALIGNMENT_X.CENTER);
        this.csnn = new lfp((kbr)((Object)sFGuiDarkfall), null, new SFPoint(220, n2 - 26 - 8 - 34), new SFSize(280, 34), SFControlButton.Mode.Click, sFGuiDarkfall.awyx, "Pick a path above");
        this.csnn.pti().aaa(true, (ndm)this.csno);
        this.aal((SFComponent)this.csnn);
        this.csnn.bga(true);
        for (n = 0; n < csmw.length; ++n) {
            this.aal((SFComponent)new rws(this, n));
        }
    }

    private static int xzg() {
        return 342;
    }

    void aej(double d) {
        if (this.csml >= 0.0 && d - this.csml >= 6.0) {
            this.csml = -1.0;
            this.csnn.setText("Try again");
            this.csnn.bga(this.cijl < 0);
        }
    }

    void fnf(int n) {
        if (this.csml >= 0.0 || n < 0 || n >= csmw.length) {
            return;
        }
        this.cijl = n;
        for (int i = 0; i < csmw.length; ++i) {
            boolean bl = i == n;
            for (kvo kvo2 : this.csnk[i]) {
                kvo2.abw(bl ? rvh.csak : rvh.csah);
            }
            this.csnl[i].abw(bl ? rvh.csak : rvh.csal);
        }
        this.csnn.setText("Walk the " + csmy[n] + " path");
        this.csnn.bga(false);
        this.fng(n);
    }

    private void fng(int n) {
        String string;
        this.csni.clear();
        int n2 = 276;
        int n3 = 692;
        n2 = this.csni.aaa("The best of the " + csmy[n], 14, n2, n3, this.csnf.awtk.awin);
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        qsx[] qsxArray = sFPveMasteryConfig == null ? null : sFPveMasteryConfig.getAlterations(csmw[n]);
        int n4 = sFPveMasteryConfig == null ? 0 : sFPveMasteryConfig.getLevelForMp(0);
        ArrayList<qsx> arrayList = new ArrayList<qsx>();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; qsxArray != null && i < csnc[n].length; ++i) {
            qsx qsx2 = rwq.aaa(qsxArray, csnc[n][i]);
            if (qsx2 == null) continue;
            boolean bl = qsx2.ekn(n4);
            (bl ? arrayList : arrayList2).add(qsx2);
        }
        if (!arrayList.isEmpty()) {
            n2 = this.aaa("Yours from the start", n2, rvh.csan);
            for (qsx qsx2 : arrayList) {
                n2 = this.aaa(qsx2, n2, false);
            }
        }
        if (!arrayList2.isEmpty()) {
            n2 = this.aaa("Unlocks as you level", n2, rvh.csam);
            for (qsx qsx2 : arrayList2) {
                n2 = this.aaa(qsx2, n2, true);
            }
        }
        if ((string = rwq.fnh(csmw[n])) != null) {
            this.csni.aae("gui/resources/slayer_talisman_fine.dds", 18, n2 + 2, 32);
            this.csni.aaa("Your first talisman", 66, n2, n3 - 52, 18, this.csnf.awtk.awin, rvh.csal, SFComponentText.ALIGNMENT_X.LEFT);
            this.csni.aaa(string, 66, n2 + 18, n3 - 52, 18, this.csnf.awtk.awim, rvh.csan, SFComponentText.ALIGNMENT_X.LEFT);
            n2 += 42;
        }
        int n5 = n2 + 12 + 34 + 8 + 26;
        this.ahm(720, n5);
        this.abk(this.csnf.axln.ovw().getPointToCenter(new SFSize(720, n5)));
        this.csnj.aqm(720, n5);
        this.csnn.ahl(220, n5 - 26 - 8 - 34);
        this.csnm.ahl(14, n5 - 26);
    }

    private int aaa(String string, int n, SFColorRGBA sFColorRGBA) {
        this.csni.aaa(string, 14, n, 692, 16, this.csnf.awtk.awim, sFColorRGBA, SFComponentText.ALIGNMENT_X.LEFT);
        return n + 20;
    }

    private int aaa(qsx qsx2, int n, boolean bl) {
        int n2 = 692;
        Object object = rwq.coz(rwq.afz(qsx2.vvc(), qsx2.getDescription()));
        boolean bl2 = ((String)object).startsWith("ACTIVE:");
        if (bl2) {
            object = ((String)object).substring("ACTIVE:".length()).trim();
        }
        if (((String)object).length() > 0) {
            object = Character.toUpperCase(((String)object).charAt(0)) + ((String)object).substring(1);
        }
        if (qsx2.vjb() != null && qsx2.vjb().length() > 0) {
            kvo kvo2 = this.csni.aae(qsx2.vjb(), 14, n + 2, 40);
            if (bl) {
                kvo2.abw(rvh.csaq);
            }
        }
        this.csni.aaa(rwq.afz(qsx2.vvb(), qsx2.getName()) + (bl2 ? "  -  active ability" : ""), 66, n, n2 - 52, 18, this.csnf.awtk.awin, bl ? rvh.csap : rvh.csal, SFComponentText.ALIGNMENT_X.LEFT);
        int n3 = this.csni.aaa((String)object, 66, n + 20, n2 - 52, this.csnf.awtk.awim, bl ? rvh.csap : rvh.csam);
        return Math.max(n3, n + 44) + 6;
    }

    private static qsx aaa(qsx[] qsxArray, String string) {
        for (qsx qsx2 : qsxArray) {
            if (qsx2 == null || !string.equals(qsx2.getName())) continue;
            return qsx2;
        }
        return null;
    }

    private static String afz(String string, String string2) {
        if (string == null || string.length() == 0) {
            return string2 == null ? "" : string2;
        }
        String string3 = hhp.akxx.ayf(string);
        return string.equals(string3) ? (string2 == null ? "" : string2) : string3;
    }

    private static String coz(String string) {
        int n = -1;
        int n2 = 0;
        while (n2 + 1 < string.length()) {
            if ((string.charAt(n2) == '.' || string.charAt(n2) == '!') && string.charAt(n2 + 1) == ' ') {
                n = n2 + 1;
                break;
            }
            ++n2;
        }
        return n < 0 ? string : string.substring(0, n);
    }

    private static String fnh(int n) {
        int n2 = rnv.fep((int)n);
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (n2 < 0 || sFSlayerConfig == null) {
            return null;
        }
        float[] fArray = sFSlayerConfig.getTalismanBand(n2, sFSlayerConfig.getGuideTalismanTier());
        if (fArray == null || fArray.length < 2) {
            return null;
        }
        return "Up to " + rnv.aby((int)n2, (float)fArray[1]);
    }

    void xzh() {
        if (this.cijl < 0 || this.csml >= 0.0) {
            return;
        }
        this.csml = this.csnf.axkj.ryj();
        this.csnn.setText("Walking the " + csmy[this.cijl] + " path...");
        this.csnn.bga(true);
        this.csnf.mfz().aad("say !slayer_guide_path " + csmw[this.cijl], null, "");
    }
}

