// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Locale;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGamelogicInfo;

final class ruu
implements rww {
    static final int crqg = 0;
    static final int crqh = 1;
    static final int crqi = 2;
    static final int crqj = 3;
    static final int crqk = 4;
    static final int crql = 5;
    static final int crqm = 6;
    static final int crqn = 7;
    static final int crqo = 8;
    static final int crqp = 9;
    static final int crqq = 10;
    static final int crqr = 1;
    static final int crqs = 2;
    static final int crqt = 3;
    static final int crqu = 1;
    static final int crqv = 2;
    static final int crqw = 1;
    private static final int crqx = -3;
    private static final int crqy = -2;
    private static final int crqz = 0;
    private static final int crra = 1;
    static final String crrb = "gui/resources/mastery_essence.dds";
    static final String crrc = "gui/resources/mastery_orb_archmage.dds";
    static final rwv crrd = new rwv(-3, 0, "Open the PvE Mastery window", "Open the PvE Mastery window", "Click the star on the top bar to open your mastery and see what {mastery} unlocks as it levels.", null, 0);
    static final rwv crre = new rwv(-3, 0, "Put {ability} on your hotbar", "Put {ability} on your hotbar", "Drag {ability} from the PvE Mastery window onto your hotbar so it's ready to use.", null, 0);
    static final rwv crrf = new rwv(-3, 0, "Reach level {auraLevel}", "Reach level {auraLevel}: {auraName}", "Keep killing. Your {auraName} unlocks at level {auraLevel}.", null, 0);
    static final rwv crrg = new rwv(-3, 0, "Light {auraName}", "Light {auraName}", "Your {auraName} is ready: {effect} for {duration}. Double-click it in the PvE Mastery window to light it with essence.", null, 0);
    static final rwv crrh = new rwv(-3, 0, "Reach level {nextLevel}", "Reach level {nextLevel}: {nextName}", "Keep going. {nextName} unlocks at level {nextLevel}.", null, 0);
    static final rwv crri = new rwv(-3, 0, "{lastName} unlocked", "Reach level {nextLevel}: {nextName}", "The PvE Mastery window shows what {lastName} does. Next up: {nextName} at level {nextLevel}.", null, 0);
    static final rwv crrj = new rwv(-3, 0, "{lastName} unlocked", "Reach level {nextLevel}: {nextName}", "The PvE Mastery window shows what {lastName} does. Next up: your capstone, {capstone}, at level {nextLevel}.", null, 0);
    static final rwv crrk = new rwv(-3, 0, "Go to Slayer Master Aero for Trial {trial}", "Go to Slayer Master Aero for Trial {trial}", "{mastery} has hit level {cap}. Talk to Slayer Master Aero about Trial {trial} to go further.", "gui/resources/mastery_orb_archmage.dds", 1);
    static final rwv crrl = new rwv(-3, 0, "Put {capstone} on your hotbar", "Put {capstone} on your hotbar", "{capstone} is yours, and each use costs essence. Drag it from the PvE Mastery window onto your hotbar.", null, 0);
    static final rwv crrm = new rwv(-3, 0, "A Mastery Orb", "Earn {orbCost} Slayer Points", "Trial {trial} needs {orbs}. Earn {orbCost} Slayer Points from contracts and Aero will sell you one.", "gui/resources/mastery_orb_archmage.dds", 0);
    static final rwv crrn = new rwv(-3, 0, "Buy a Mastery Orb", "Buy a Mastery Orb from Aero", "You have enough Slayer Points for a Mastery Orb. Buy one from Slayer Master Aero.", "gui/resources/mastery_orb_archmage.dds", 1);
    static final rwv crro = new rwv(-3, 0, "Gather essence", "Gather {essence} essence", "Trial {trial} needs {essence} essence. Keep hunting - the souls you steal add up.", "gui/resources/mastery_essence.dds", 0);
    static final rwv crrp = new rwv(-3, 0, "Trial {trial}", "Pass Trial {trial} at Aero", "Open Slayer Master Aero's Trials tab. Accept Trial {trial}, then hand in {price}.", "gui/resources/mastery_orb_archmage.dds", 1);
    static final rwv crrq = new rwv(-2, 0, "Trial {passed} passed", "Trial {passed} passed", "{mastery} can now grow to level {newCap}. Trial {nextTrial} waits for you there.", null, 0);
    static final String crrr = "Open Mastery";
    static final String crrs = "_64";
    static final String crrt = "Mastery Guide  Step {n} of {m}";
    static final String crru = "{next}  {pct}%";
    static final String crrv = "Mastery Orb: {points}/{orbCost} Slayer Points";
    static final String crrw = "Essence {have}/{essence} for Trial {trial}";
    static final String crrx = "Accept Trial {trial} at Aero";
    static final String crry = "Hand in Trial {trial} at Aero";
    static final double crrz = 5.0;
    static final double crsa = 30.0;
    static final double crsb = 1.0;
    static final double crsc = 30.0;
    static final String crsd = "mastery_guide_window";
    static final String crse = "mastery_guide_ability_";
    static final String crsf = "mastery_guide_aura_";
    static final String crsg = "mastery_guide_capstone_";
    static final String crsh = "mastery_guide_visit_";
    private static final String[] crsi = ruu.coi("mastery_guide_ability_");
    private static final String[] crsj = ruu.coi("mastery_guide_aura_");
    private static final String[] crsk = ruu.coi("mastery_guide_capstone_");
    private static final String[] crsl = ruu.coi("mastery_guide_visit_");
    private final SFGuiDarkfall crsm;
    private nox crsn;
    private now crso;
    private now crsp;
    private now crsq;
    private now crsr;
    private now crss;
    private final now[] crst = new now[SFManagerForCharacter.cipk.length];
    private final now[] crsu = new now[SFManagerForCharacter.cipj.length];
    private int crsv = -1;
    private int crsw = -1;
    private int crsx = -1;
    private int crsy;
    private int crsz;
    private int crta;
    private boolean ado;
    private boolean crtb;
    private double crtc;
    private double crtd = -1.0;
    private int crte = -1;
    private int crtf = -1;
    private int crtg = 0;
    private rwv crth;
    private String crti;
    private rwv crtj;
    private int crtk;
    private rwv crtl;
    private String crtm;
    private int crtn = -1;
    private boolean crto;
    private boolean crtp;
    private boolean crtq;
    private boolean crtr;
    private boolean crts;
    private double crtt;
    private int crtu;
    private int crtv;
    private int crtw = -1;
    private int crtx;
    private int crty;
    private int crtz;
    private boolean crua;
    private boolean crub;
    private int cruc = -1;
    private int crud;
    private int crue;
    private String cruf;
    private int crug;
    private double cruh;
    private static int crui = -1;
    private static int cruj;
    private static rwv cruk;
    private static String crul;

    static boolean aaa(int n, int n2, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n3, int n4) {
        return n > n2 && bl && bl2 && bl3 && bl4 && n3 == 1 && n4 <= 1;
    }

    static int aaa(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, int n, int n2, int n3, int n4, int n5, int n6, int[] nArray) {
        if (!bl && n < n2) {
            return 1;
        }
        if (bl2 && !bl3 && n < n2) {
            return 2;
        }
        if (n < n2) {
            return 3;
        }
        if (!bl4) {
            return 4;
        }
        if (n < n3) {
            return 5;
        }
        if (!bl5) {
            return 6;
        }
        if (!bl6) {
            return 7;
        }
        if (nArray != null && nArray.length >= 3 && (n4 < nArray[0] || n5 < nArray[1])) {
            return 8;
        }
        if (nArray != null && nArray.length >= 3 && n6 < nArray[2]) {
            return 9;
        }
        return 10;
    }

    static boolean flk(int n) {
        return n == 1 || n == 2 || n == 4 || n == 6 || n == 7;
    }

    static boolean fll(int n) {
        return n == 1 || n == 2 || n == 4 || n == 7;
    }

    static int adb(int n, boolean bl) {
        if (n < 1 || n > 10 || n == 2 && !bl) {
            return 0;
        }
        return !bl && n > 2 ? n - 1 : n;
    }

    static int byg(boolean bl) {
        return ruu.adb(10, bl);
    }

    static int adc(int n, boolean bl) {
        for (int i = 1; n > 0 && i <= 10; ++i) {
            if (ruu.adb(i, bl) != n) continue;
            return i;
        }
        return 0;
    }

    static int aab(int n, int[] nArray, int n2, int n3) {
        if (n >= n3) {
            return 0;
        }
        int n4 = n2 <= n ? n2 : 0;
        for (int i = 0; nArray != null && i < nArray.length; ++i) {
            if (nArray[i] > n || nArray[i] <= n4) continue;
            n4 = nArray[i];
        }
        return n4;
    }

    static int aac(int n, int[] nArray, int n2, int n3) {
        if (n >= n3) {
            return 0;
        }
        int n4 = n2 > n && n2 <= n3 ? n2 : 0;
        for (int i = 0; nArray != null && i < nArray.length; ++i) {
            if (nArray[i] <= n || nArray[i] > n3 || n4 != 0 && nArray[i] >= n4) continue;
            n4 = nArray[i];
        }
        return n4;
    }

    static int abj(int n, int n2, int n3, int n4) {
        if (n2 == n4) {
            return 3;
        }
        return n <= n3 ? 1 : 2;
    }

    static int acg(int n, int n2, int n3) {
        if (n3 <= n2) {
            return n >= n3 ? 100 : 0;
        }
        long l = (long)n - (long)n2;
        if (l <= 0L) {
            return 0;
        }
        long l2 = l * 100L / ((long)n3 - (long)n2);
        return l2 >= 100L ? 100 : (int)l2;
    }

    static int aqb(int n, int n2) {
        return n2 > 0 && n >= n2 ? 2 : 1;
    }

    static int ach(int n, int n2, int n3) {
        return n * 10000 + n2 * 100 + n3;
    }

    static int aqc(int n, int n2) {
        return n * 10 + n2;
    }

    static boolean aaa(double d, double d2, double d3, boolean bl) {
        return bl || d2 >= 0.0 && d >= d2 + d3;
    }

    static boolean aaa(int n, int n2, int n3, int n4, int n5, int n6, boolean bl) {
        return bl && n > 0 && n4 == n && n6 == n3 && n2 == 1 && n5 == 2;
    }

    static boolean afx(String string, String string2) {
        if (string == null || string2 == null || string2.length() == 0) {
            return false;
        }
        int n = string.length();
        int n2 = string2.length();
        int n3 = 0;
        while (n3 <= n) {
            int n4;
            int n5 = string.indexOf(44, n3);
            if (n5 < 0) {
                n5 = n;
            }
            int n6 = n5;
            for (n4 = n3; n4 < n6 && string.charAt(n4) == ' '; ++n4) {
            }
            while (n6 > n4 && string.charAt(n6 - 1) == ' ') {
                --n6;
            }
            if (n6 - n4 == n2 && string.regionMatches(n4, string2, 0, n2)) {
                return true;
            }
            n3 = n5 + 1;
        }
        return false;
    }

    static boolean aab(boolean bl, boolean bl2, int n) {
        return bl && (!bl2 || n > 0);
    }

    static String aad(String string, String[] stringArray) {
        if (string == null || string.indexOf(123) < 0) {
            return string;
        }
        String string2 = string;
        int n = 0;
        while (n + 1 < stringArray.length) {
            if (string2.indexOf(stringArray[n]) >= 0) {
                string2 = string2.replace(stringArray[n], stringArray[n + 1] == null ? "" : stringArray[n + 1]);
            }
            n += 2;
        }
        return string2;
    }

    static rwv aqd(int n, int n2) {
        switch (n) {
            case 1: {
                return crrd;
            }
            case 2: {
                return crre;
            }
            case 3: {
                return crrf;
            }
            case 4: {
                return crrg;
            }
            case 5: {
                return n2 == 3 ? crrj : (n2 == 2 ? crri : crrh);
            }
            case 6: {
                return crrk;
            }
            case 7: {
                return crrl;
            }
            case 8: {
                return n2 == 2 ? crrn : crrm;
            }
            case 9: {
                return crro;
            }
        }
        return crrp;
    }

    ruu(SFGuiDarkfall sFGuiDarkfall) {
        this.crsm = sFGuiDarkfall;
    }

    private static String[] coi(String string) {
        String[] stringArray = new String[8];
        for (int i = 1; i < stringArray.length; ++i) {
            stringArray[i] = string + i;
        }
        return stringArray;
    }

    boolean aae(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        if (d < this.cruh) {
            return false;
        }
        try {
            return this.aag(sFGuiManagerDarkfall, d);
        }
        catch (RuntimeException runtimeException) {
            this.aaa(d, "isEligible", runtimeException);
            return false;
        }
    }

    rwv aaf(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        if (d < this.cruh) {
            return null;
        }
        try {
            return this.aah(sFGuiManagerDarkfall, d);
        }
        catch (RuntimeException runtimeException) {
            this.aaa(d, "card", runtimeException);
            return null;
        }
    }

    boolean aaf(double d, boolean bl) {
        return ruu.aaa(d, this.crtd, 30.0, bl);
    }

    String xwd() {
        return this.crti;
    }

    String xwe() {
        return this.crti;
    }

    String xwf() {
        return this.cruf != null ? this.cruf : (this.crth != null ? this.crth.csrz : null);
    }

    int xwg() {
        return this.crug;
    }

    boolean aaa(rwv rwv2) {
        return rwv2 != null && rwv2 == this.crtl;
    }

    boolean aaa(rwt rwt2, rub rub2) {
        if (!this.ado || this.crth == null || rwt2 == null || rwt2.xzk() != this.crth || this.cruc != this.crtf) {
            return false;
        }
        if (this.crtg == 3 || this.crtg == 5) {
            return rub2.aaa(this.crud, 100, true, "", "");
        }
        if ((this.crtg == 8 || this.crtg == 9) && this.crue > 0) {
            return rub2.aaa(this.crud, this.crue, false, "", "");
        }
        return false;
    }

    String xus() {
        return qsz.elf(this.crsy) ? ruu.flu(this.crsy) : null;
    }

    boolean aab(rwv rwv2) {
        return this.ado && rwv2 != null && rwv2 == this.crth && this.crtg == 1;
    }

    boolean aae(rwt rwt2) {
        return this.ado && this.crth != null && rwt2 != null && rwt2.xzk() == this.crth && ruu.fll(this.crtg);
    }

    rwv aab(rwv rwv2, boolean bl) {
        rwv rwv3 = this.crtj;
        if (rwv3 != null) {
            this.crtj = null;
            return rwv3;
        }
        return bl ? null : rwv2;
    }

    @Override
    public rwv flm(int n) {
        try {
            return this.flo(n);
        }
        catch (RuntimeException runtimeException) {
            this.aaa(this.crsm.axkj.ryj(), "pageCard", runtimeException);
            return null;
        }
    }

    @Override
    public String fln(int n) {
        boolean bl = qsz.elf(this.crsy) && ruu.flr(this.crsy);
        return ruu.aad(crrt, new String[]{"{n}", String.valueOf(n), "{m}", String.valueOf(ruu.byg(bl))});
    }

    private rwv flo(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        int n2 = this.crsy;
        if (!this.ado || this.crth == null || sFPveMasteryConfig == null || sFSlayerConfig == null || !qsz.elf(n2)) {
            return null;
        }
        boolean bl = ruu.flr(n2);
        int n3 = ruu.adc(n, bl);
        if (n3 == 0 || n >= ruu.adb(this.crtg, bl)) {
            return null;
        }
        int n4 = this.crsz;
        int n5 = 2;
        int n6 = n4 * 10;
        int[] nArray = qsz.ela(n2);
        int n7 = ruu.aab(n6 - 1, nArray, n5, n6);
        int n8 = ruu.aac(n6 - 1, nArray, n5, n6);
        int n9 = n3 == 5 ? ruu.abj(n7, n8, n5, n6) : (n3 == 8 ? 1 : 0);
        rwv rwv2 = ruu.aqd(n3, n9);
        String[] stringArray = ruu.aaa(n2, n4, sFPveMasteryConfig.getGateCost(n4), sFSlayerConfig.getMasteryOrbPointCost(), sFPveMasteryConfig, n7, n8);
        return new rwv(-3, n, ruu.aad(rwv2.csry, stringArray), ruu.aad(rwv2.csrz, stringArray), ruu.aad(rwv2.cssa, stringArray), rwv2.cssb != null ? rwv2.cssb : ruu.aaa(n3, n9, n2, n7, n8, sFPveMasteryConfig, this.xwi()), rwv2.cssc);
    }

    void clear() {
        this.crsn = null;
        this.crss = null;
        this.crsr = null;
        this.crsq = null;
        this.crsp = null;
        this.crso = null;
        Arrays.fill(this.crst, null);
        Arrays.fill(this.crsu, null);
        this.crsx = -1;
        this.crsw = -1;
        this.crsv = -1;
        this.crta = 0;
        this.crsz = 0;
        this.crsy = 0;
        this.ado = false;
        this.crtb = false;
        this.crtc = 0.0;
        this.xwh();
        this.crtd = -1.0;
        this.crtj = null;
        this.crtm = null;
        this.crtn = -1;
        this.crtt = 0.0;
        this.crtv = 0;
        this.crtu = 0;
        this.crtw = -1;
        this.cruh = 0.0;
    }

    private boolean aag(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        int n;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null || sFGuiManagerDarkfall.aofz.auoo == null) {
            return false;
        }
        this.aaa(sFGuiManagerDarkfall.aofz.auoo);
        int n2 = ruu.aal(this.crso);
        boolean bl = qsz.elf(n2) && n2 <= this.crst.length;
        int n3 = bl ? ruu.aal(this.crst[n2 - 1]) : 0;
        int n4 = 0;
        for (n = 0; n < this.crst.length; ++n) {
            n4 = Math.max(n4, ruu.aal(this.crst[n]));
        }
        n = sFGuiManagerDarkfall.aofz.aumo;
        if (n2 != this.crsv || n3 != this.crsw || n != this.crsx) {
            this.crtb = true;
            this.crsv = n2;
            this.crsw = n3;
            this.crsx = n;
            return this.ado;
        }
        this.crtb = false;
        if (n2 != this.crsy || n != this.crta) {
            this.crtc = d + 5.0;
            this.xwh();
        }
        if (n != this.crta || this.crtd < 0.0) {
            this.crtd = d;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        boolean bl2 = ruu.aaa(rva.abb(sFGuiManagerDarkfall), 1, sFPveMasteryConfig != null && sFPveMasteryConfig.isSystemEnabled(), sFSlayerConfig != null && sFSlayerConfig.isSystemEnabled(), bl, bl && sFPveMasteryConfig != null && sFPveMasteryConfig.isMasteryAvailable(n2), n3, n4);
        if (ruu.aaa(this.crsy, this.crsz, this.crta, n2, n3, n, this.ado)) {
            this.crtj = ruu.aqe(n2, this.crsz);
        }
        this.crsy = n2;
        this.crsz = n3;
        this.crta = n;
        this.ado = bl2;
        return this.ado;
    }

    private rwv aah(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.ado || d < this.crtc || sFPveMasteryConfig == null || sFSlayerConfig == null) {
            return null;
        }
        if (this.crtb) {
            return null;
        }
        int n = this.crsy;
        int n2 = this.crsz;
        int n3 = ruu.aal(this.crsu[n - 1]);
        int n4 = sFPveMasteryConfig.getLevelForMp(n3);
        int n5 = ruu.aal(this.crsp);
        int n6 = ruu.aal(this.crsq);
        int[] nArray = sFPveMasteryConfig.getGateCost(n2);
        int n7 = 2;
        int n8 = n2 * 10;
        boolean bl = ruu.flr(n);
        this.flp(n);
        if (!this.crto && this.crsm.ciht.mfm()) {
            this.crto = this.coj(crsd);
        }
        if (!this.crts && n4 >= n8 && ruu.aaz(sFGuiManagerDarkfall)) {
            this.crts = this.coj(crsl[n]);
        }
        if (d >= this.crtt) {
            this.crtt = d + 1.0;
            this.aaa(sFGuiManagerDarkfall, n, n4, bl);
        }
        boolean bl2 = qsz.anx(n, qsz.elc(n)) != null;
        int n9 = ruu.aaa(this.crto, bl, this.crtp || !ruu.aab(true, this.crua, this.crtx), this.crtq || !qsz.elt(n) || !ruu.aab(true, this.crub, this.crtz), this.crts, this.crtr || !ruu.aab(bl2, this.crua, this.crty), n4, n7, n8, this.crtu, this.crtv, n5, nArray);
        int[] nArray2 = qsz.ela(n);
        int n10 = ruu.aab(n4, nArray2, n7, n8);
        int n11 = ruu.aac(n4, nArray2, n7, n8);
        int n12 = sFSlayerConfig.getMasteryOrbPointCost();
        int n13 = n9 == 5 ? n11 : (n9 == 8 ? ruu.aqb(n6, n12) : 0);
        int n14 = ruu.ach(n, n9, n13);
        if (n14 != this.crte) {
            this.crte = n14;
            return this.crth;
        }
        if (n14 != this.crtf && this.crth != null && (this.flq(this.crtg) || (this.crtg == 3 || this.crtg == 5) && n4 > this.crtk)) {
            this.crtl = this.crth;
        }
        if (n14 != this.crtf) {
            this.crth = this.aaa(n14, n9, n9 == 5 ? ruu.abj(n10, n11, n7, n8) : n13, n, n2, n10, n11, bl, nArray, n12, sFPveMasteryConfig);
            this.crtf = n14;
            this.crtg = n9;
            this.crtk = n4;
        }
        this.aaa(n, n2, n3, n10, n11, n5, n6, n12, nArray, sFPveMasteryConfig);
        return this.crth;
    }

    private void xwh() {
        this.crte = -1;
        this.crtf = -1;
        this.crtg = 0;
        this.crth = null;
        this.crti = null;
        this.crtk = 0;
        this.crtl = null;
        this.cruc = -1;
        this.cruf = null;
    }

    private void aaa(nox nox2) {
        int n;
        if (nox2 == this.crsn) {
            return;
        }
        this.crsn = nox2;
        this.crso = nox2.btz(SFManagerForCharacter.ciot.auuh);
        this.crsp = nox2.btz(SFManagerForCharacter.cipc.auuh);
        this.crsq = nox2.btz(SFManagerForCharacter.cviq.auuh);
        this.crsr = nox2.btz(SFManagerForCharacter.cvin.auuh);
        for (n = 0; n < this.crst.length; ++n) {
            this.crst[n] = nox2.btz(SFManagerForCharacter.cipk[n].auuh);
        }
        for (n = 0; n < this.crsu.length; ++n) {
            this.crsu[n] = nox2.btz(SFManagerForCharacter.cipj[n].auuh);
        }
    }

    private static int aal(now now2) {
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    private void flp(int n) {
        String string;
        if (this.crss == null) {
            this.crss = this.crsm.anvb.btz("SeenTutorialTopics");
        }
        String string2 = string = this.crss instanceof nrt ? ((nrt)this.crss).suf() : null;
        if (string == this.crtm && n == this.crtn) {
            return;
        }
        this.crtm = string;
        this.crtn = n;
        this.crto = ruu.afx(string, crsd);
        this.crtp = ruu.afx(string, crsi[n]);
        this.crtq = ruu.afx(string, crsj[n]);
        this.crtr = ruu.afx(string, crsk[n]);
        this.crts = ruu.afx(string, crsl[n]);
    }

    private boolean coj(String string) {
        this.crsm.anvb.ayy(string);
        return true;
    }

    private boolean flq(int n) {
        return n == 1 ? this.crto : (n == 2 ? this.crtp : (n == 4 ? this.crtq : (n == 6 ? this.crts : n == 7 && this.crtr)));
    }

    private static boolean flr(int n) {
        return qsz.anx(n, qsz.ali(n, 0)) != null;
    }

    private void aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n, int n2, boolean bl) {
        boolean bl2;
        this.add(n, bl);
        jnv jnv2 = sFGuiManagerDarkfall.aogg;
        this.crtu = jnv2 == null || SFResourceConstants.conk <= 0 ? 0 : jnv2.cye(SFResourceConstants.conk);
        this.crtv = jnv2 == null || SFResourceConstants.conl <= 0 ? 0 : jnv2.cye(SFResourceConstants.conl);
        boolean bl3 = bl && !this.crtp && this.crtx > 0;
        boolean bl4 = bl2 = !this.crtr && this.crty > 0;
        if (jnv2 != null && (bl3 || bl2)) {
            this.aaa(jnv2, n, bl3, bl2);
        }
        if (!this.crtq && n2 >= 2 && this.crtz > 0 && this.aay(sFGuiManagerDarkfall)) {
            this.crtq = this.coj(crsj[n]);
        }
    }

    private void add(int n, boolean bl) {
        if (this.crtw != n) {
            this.crtw = n;
            this.crtx = 0;
            this.crty = 0;
            this.crtz = 0;
            this.crua = false;
            this.crub = false;
        }
        if (SFGamelogicInfo.sbz() != null) {
            String string;
            if (bl && this.crtx <= 0) {
                this.crtx = SFGamelogicInfo.sbz().arm(qsz.anx(n, qsz.ali(n, 0)));
            }
            if ((string = qsz.anx(n, qsz.elc(n))) != null && this.crty <= 0) {
                this.crty = SFGamelogicInfo.sbz().arm(string);
            }
            this.crua = true;
        }
        if (SFGamelogicInfo.sbv() != null) {
            if (this.crtz <= 0 && qsz.elt(n)) {
                this.crtz = SFGamelogicInfo.sbv().arm(qsz.els(n));
            }
            this.crub = true;
        }
    }

    private void aaa(jnv jnv2, int n, boolean bl, boolean bl2) {
        for (int i = 0; i < jnv.avca.H; ++i) {
            for (int j = 0; j < jnv.avca.W; ++j) {
                SFGuiItemClass sFGuiItemClass = jnv2.agj(i, j);
                if (!(sFGuiItemClass instanceof hsa)) continue;
                if (bl && sFGuiItemClass.Type == this.crtx) {
                    this.crtp = this.coj(crsi[n]);
                    bl = false;
                }
                if (!bl2 || sFGuiItemClass.Type != this.crty) continue;
                this.crtr = this.coj(crsk[n]);
                bl2 = false;
            }
        }
    }

    private boolean aay(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        bab[] babArray = sFGuiManagerDarkfall.aofz.oci();
        for (int i = 0; babArray != null && i < babArray.length; ++i) {
            if (babArray[i] == null || babArray[i].cff() != this.crtz) continue;
            return true;
        }
        return false;
    }

    private static boolean aaz(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        return sFGuiManagerDarkfall.aofx != null && sFGuiManagerDarkfall.aofx.ojx() && sFGuiManagerDarkfall.aofx.yln() != null;
    }

    private void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int[] nArray, SFPveMasteryConfig sFPveMasteryConfig) {
        Object object;
        int n9 = this.crtg;
        int n10 = 0;
        int n11 = 0;
        if (n9 == 3 || n9 == 5) {
            object = sFPveMasteryConfig.getLevelMpThresholds();
            n10 = n9 == 5 ? ruu.acg(n3, ruu.aan(object, n4), ruu.aan(object, n5)) : ruu.acg(n3, ruu.aan(object, 1), ruu.aan(object, 2));
        } else if (n9 == 8 && ruu.aqb(n7, n8) == 1) {
            n10 = n7;
            n11 = n8;
        } else if (n9 == 9) {
            n10 = n6;
            n11 = nArray == null || nArray.length < 3 ? 0 : nArray[2];
        } else if (n9 == 10) {
            int n12 = n10 = ruu.aal(this.crsr) == ruu.aqc(n, n2) ? 1 : 0;
        }
        if (this.crtf == this.cruc && n10 == this.crud && n11 == this.crue) {
            return;
        }
        this.cruc = this.crtf;
        this.crud = n10;
        this.crue = n11;
        object = qsz.fao(n2);
        this.cruf = n9 == 3 || n9 == 5 ? ruu.aad(crru, new String[]{"{next}", this.crth.csrz, "{pct}", String.valueOf(n10)}) : (n9 == 8 && n11 > 0 ? ruu.aad(crrv, new String[]{"{points}", rwt.flv(n10), "{orbCost}", rwt.flv(n11)}) : (n9 == 9 ? ruu.aad(crrw, new String[]{"{have}", rwt.flv(n10), "{essence}", rwt.flv(n11), "{trial}", object}) : (n9 == 10 ? ruu.aad(n10 == 1 ? crry : crrx, new String[]{"{trial}", object}) : this.crth.csrz)));
        ++this.crug;
    }

    private static int aan(int[] nArray, int n) {
        return nArray != null && n >= 1 && n <= nArray.length ? nArray[n - 1] : 0;
    }

    private void aaa(double d, String string, RuntimeException runtimeException) {
        this.cruh = d + 30.0;
        this.ado = false;
        nhv.aav(5, "SFMasteryGuide", string + "() failed, the Mastery Guide rests for 30 s: " + String.valueOf(runtimeException));
    }

    private rwv aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl, int[] nArray, int n8, SFPveMasteryConfig sFPveMasteryConfig) {
        int n9 = this.crta;
        if (n == crui && n9 == cruj && cruk != null) {
            this.crti = crul;
            return cruk;
        }
        rwv rwv2 = ruu.aqd(n2, n3);
        String[] stringArray = ruu.aaa(n4, n5, nArray, n8, sFPveMasteryConfig, n6, n7);
        int n10 = ruu.adb(n2, bl);
        rwv rwv3 = new rwv(-3, n10, ruu.aad(rwv2.csry, stringArray), ruu.aad(rwv2.csrz, stringArray), ruu.aad(rwv2.cssa, stringArray), rwv2.cssb != null ? rwv2.cssb : ruu.aaa(n2, n3, n4, n6, n7, sFPveMasteryConfig, this.xwi()), rwv2.cssc);
        crui = n;
        cruj = n9;
        cruk = rwv3;
        this.crti = crul = ruu.aad(crrt, new String[]{"{n}", String.valueOf(n10), "{m}", String.valueOf(ruu.byg(bl))});
        return rwv3;
    }

    private static String[] aaa(int n, int n2, int[] nArray, int n3, SFPveMasteryConfig sFPveMasteryConfig, int n4, int n5) {
        return new String[]{"{mastery}", ruu.fls(n), "{auraName}", qsz.els(n), "{effect}", ruu.flt(n), "{duration}", rwt.fni(3600), "{auraLevel}", String.valueOf(2), "{cap}", String.valueOf(n2 * 10), "{trial}", qsz.fao(n2), "{essence}", rwt.flv(ruu.aao(nArray, 2)), "{orbs}", rwt.adh(ruu.aao(nArray, 0), "Mastery Orb"), "{orbCost}", rwt.flv(n3), "{price}", rwt.aad(nArray, false), "{ability}", ruu.aae(n, qsz.ali(n, 0), sFPveMasteryConfig), "{capstone}", ruu.aae(n, qsz.elc(n), sFPveMasteryConfig), "{nextLevel}", String.valueOf(n5), "{nextName}", ruu.aae(n, n5, sFPveMasteryConfig), "{lastName}", ruu.aae(n, n4, sFPveMasteryConfig)};
    }

    private static int aao(int[] nArray, int n) {
        return nArray == null || nArray.length < 3 ? 0 : nArray[n];
    }

    private static rwv aqe(int n, int n2) {
        String[] stringArray = new String[]{"{passed}", qsz.fao(n2), "{mastery}", ruu.fls(n), "{newCap}", String.valueOf((n2 + 1) * 10), "{nextTrial}", qsz.fao(n2 + 1)};
        return new rwv(-2, 0, ruu.aad(ruu.crrq.csry, stringArray), ruu.aad(ruu.crrq.csrz, stringArray), ruu.aad(ruu.crrq.cssa, stringArray), ruu.flu(n), ruu.crrq.cssc);
    }

    private static String fls(int n) {
        String string = qsz.elj(n);
        String string2 = hhp.akxx.ayf(string);
        return string2 == null || string2.length() == 0 || string2.equals(string) ? qsz.eli(n) : string2;
    }

    private static String flt(int n) {
        String string = qsz.elr(n);
        return string.length() == 0 ? qsz.elq(n) : hhp.akxx.ayf(string);
    }

    private static qsx aaa(int n, int n2, SFPveMasteryConfig sFPveMasteryConfig) {
        qsx[] qsxArray = sFPveMasteryConfig.getAlterations(n);
        for (int i = 0; i < qsxArray.length; ++i) {
            if (qsxArray[i] == null || qsxArray[i].vja() != n2) continue;
            return qsxArray[i];
        }
        return null;
    }

    private static String aae(int n, int n2, SFPveMasteryConfig sFPveMasteryConfig) {
        if (n2 == 2 && qsz.elt(n)) {
            return qsz.els(n);
        }
        qsx qsx2 = ruu.aaa(n, n2, sFPveMasteryConfig);
        if (qsx2 == null) {
            return "";
        }
        String string = qsx2.vvb();
        String string2 = string == null ? null : hhp.akxx.ayf(string);
        return string2 == null || string2.length() == 0 || string2.equals(string) ? qsx2.getName() : string2;
    }

    private static String aaf(int n, int n2, SFPveMasteryConfig sFPveMasteryConfig) {
        String string;
        if (n2 == 2 && qsz.elt(n)) {
            return rwt.fnk(n);
        }
        qsx qsx2 = ruu.aaa(n, n2, sFPveMasteryConfig);
        String string2 = string = qsx2 == null ? null : qsx2.vjb();
        if (string == null || string.length() == 0) {
            return ruu.flu(n);
        }
        while (string.indexOf("//") >= 0) {
            string = string.replace("//", "/");
        }
        return string;
    }

    static String flu(int n) {
        return "gui/resources/mastery_emblem_" + qsz.eli(n).toLowerCase(Locale.ENGLISH) + ".dds";
    }

    private String xwi() {
        String string = this.crsm.annr.cihs.dyk((int)0).btxv;
        return string.substring(0, string.length() - ".dds".length()) + "_64.dds";
    }

    private static String aaa(int n, int n2, int n3, int n4, int n5, SFPveMasteryConfig sFPveMasteryConfig, String string) {
        switch (n) {
            case 1: {
                return string;
            }
            case 2: {
                return ruu.aaf(n3, qsz.ali(n3, 0), sFPveMasteryConfig);
            }
            case 3: 
            case 4: {
                return rwt.fnk(n3);
            }
            case 5: {
                return ruu.aaf(n3, n2 == 1 ? n5 : n4, sFPveMasteryConfig);
            }
            case 7: {
                return ruu.aaf(n3, qsz.elc(n3), sFPveMasteryConfig);
            }
        }
        return ruu.flu(n3);
    }
}

