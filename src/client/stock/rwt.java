// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.util.SFCursor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

final class rwt
extends kay {
    static final int csns = 0;
    static final int csnt = 1;
    static final int csnu = 2;
    static final int csnv = 3;
    static final int csnw = 4;
    static final int csnx = 5;
    static final rww csny = new rwu();
    static final String csnz = "gui/resources/slayer_soul_rising.dds";
    static final rwv[] csoa = new rwv[]{new rwv(0, 1, "Meet the Slayer Master", "Walk to Slayer Master Aero", "Find Slayer Master Aero. He's the one with the ! over his head.", "gui/skills/mastery_slayer01.dds", 1), new rwv(1, 1, "Choose your path", "Choose your path at Aero", "Talk to Slayer Master Aero to learn about masteries and pick your path. Your first mastery is free.", "gui/resources/mastery_emblem_vanguard.dds", 1), new rwv(2, 2, "Take your first contract", "Take the {quarry} contract", "The Slayer Contract Board stands right next to Aero. Grab the {kills} {quarry} contract.", "gui/icons/quest_icon_quests.dds", 2), new rwv(3, 3, "Your first hunt", "Kill {kills} {quarry}", "Kill {kills} {quarry}. Steal their souls while you're at it.", "gui/resources/slayer_soul_rising.dds", 3), new rwv(4, 4, "Collect your reward", "Hand in at the board or Aero", "Head back to the contract board or Slayer Master Aero. A sealed talisman waits for you.", "gui/icons/quest_icon_task.dds", 1), new rwv(5, 5, "Identify your talisman", "Identify the sealed talisman", "Open your backpack and double-click the sealed talisman to see what you got.", "gui/resources/slayer_talisman_unidentified_fine.dds", 0), new rwv(6, 6, "Wear your talisman", "Wear the talisman", "Open your paperdoll and drag the talisman into the Talisman slot.", "gui/resources/slayer_talisman_fine.dds", 0), new rwv(7, 7, "The Slayer's Rule", "Read the Slayer's Rule", "Aero has one last rule for you. Read it, then press I understand.", "gui/effects/ef_pvp_combat.dds", 0)};
    static final int csob = 7;
    static final int csoc = -1;
    static final rwv csod = new rwv(-1, 0, "{quarry}", "Kill {kills} {quarry}", "Kill {kills} {quarry}.", null, 3);
    static final rwv csoe = new rwv(-1, 0, "{quarry}", "Hand in at a board or Slayer Master", "A stage is ready. Hand it in at a board or Slayer Master, or hunt on to {kills} {quarry}.", null, 3);
    static final rwv csof = new rwv(-1, 0, "Return to a Slayer Master", "Hand in at a board or Slayer Master", "All {kills} {quarry} slain. Open any contract board or talk to a Slayer Master to claim your reward.", "gui/icons/quest_icon_task.dds", 1);
    static final String csog = "Slayer Contract";
    static final String csoh = "gui/resources/slayer_points.dds";
    static final int csoi = -2;
    static final int csoj = -3;
    static final String csok = "Mastery";
    static final rwv csol = new rwv(-2, 0, "{auraName}", "{auraName}", "Your {auraName} is unlocked: {effect} for {duration}. Light it with essence from the PvE Mastery window.", null, 0);
    static final rwv csom = new rwv(-2, 0, "Trial {trial} awaits", "Trial {trial} awaits", "{mastery} has reached level {cap}. To go further, pass Trial {trial} at Slayer Master Aero for {price}.", "gui/resources/mastery_orb_archmage.dds", 1);
    static final int cson = 0;
    static final int csoo = 1;
    static final int csop = 2;
    static final int csoq = 472;
    static final int csor = 96;
    static final int csos = 64;
    static final int csot = 14;
    static final int csou = 96;
    static final int csov = 26;
    static final int csow = 8;
    static final int csox = 24;
    static final int csoy = 18;
    static final int csoz = 4;
    static final int cspa = 64;
    static final String cspb = "gui/icons/quest_arrow_card.dds";
    static final int cspc = 4;
    static final int cspd = -10000;
    static final int cspe = 64;
    static final int cspf = 8;
    static final double cspg = 1.0;
    private final SFGuiDarkfall csph;
    private final rvh cspi;
    private final qxr cspj;
    private final rwv cspk;
    private final String cspl;
    private final String cspm;
    private final String cspn;
    private final String cspo;
    private final String cspp;
    private final String cspq;
    private final String cspr;
    private final int csps;
    private final int cspt;
    private final boolean cspu;
    private final boolean cspv;
    private final boolean cspw;
    private final String cspx;
    private final Runnable cspy;
    private Runnable cspz;
    private boolean apuf;
    private boolean csqa;
    private double csqb;
    private boolean csqc;
    private float csqd;
    private float csqe;
    private float csqf;
    private final rvl csqg = new rvl();
    private kvo csqh;
    private SFComponentText csqi;
    private String csqj = "";
    private int cpak;
    private String csqk = "";
    private String csql;
    private int csqm = -1;
    private boolean csqn = true;
    private float csqo;
    private float cnun;
    private float cnuo;
    private SFRectangle csqp;
    private SFRectangle csqq;
    private SFRectangle csqr;
    private SFComponentText csqs;
    private String csqt = "";
    private int csqu = Integer.MIN_VALUE;
    private int csqv;
    private boolean csqw;
    private String csqx = "";
    private String csqy = "";
    private SFComponentText csqz;
    private String csra = "";
    private boolean aryk;
    private boolean aovp;
    private boolean csrb;
    private boolean csrc;
    private boolean csrd;
    private boolean csre;
    private boolean csrf;
    private int csrg;
    private int csrh;
    private int csri;
    private int csrj;
    private boolean csrk;
    private final rww csrl;
    private final int csrm;
    private int atqs;
    private String csrn;
    private String csro;
    private String csrp;
    private String csrq;
    private SFRectangle csrr;
    private SFRectangle csrs;
    private final String csrt;
    private final String csru;
    private final int csrv;

    static rwv adg(int n, boolean bl) {
        if (n == 0 && !bl) {
            return null;
        }
        for (int i = 0; i < csoa.length; ++i) {
            if (rwt.csoa[i].csrw != n) continue;
            return csoa[i];
        }
        return null;
    }

    static int aaa(int n, int n2, int n3, int n4, int n5, boolean bl, int n6, int n7, int n8) {
        if (n3 <= 0 || n3 != n) {
            return 0;
        }
        int n9 = n5 * n7;
        if (n5 >= 1 && n5 < n8 && n2 < n9 && n4 >= n9) {
            return 2;
        }
        if (bl && n2 < n6 && n4 >= n6) {
            return 1;
        }
        return 0;
    }

    static String aad(int[] nArray, boolean bl) {
        if (nArray == null || nArray.length < 3) {
            return "Mastery Orbs";
        }
        String[] stringArray = new String[3];
        int n = 0;
        if (nArray[0] > 0) {
            stringArray[n++] = rwt.adh(nArray[0], "Mastery Orb") + (bl ? ", sold by Aero for Slayer Points," : "");
        }
        if (nArray[1] > 0) {
            stringArray[n++] = rwt.adh(nArray[1], "Ancient Orb");
        }
        if (nArray[2] > 0) {
            stringArray[n++] = rwt.flv(nArray[2]) + " essence";
        }
        if (n == 0) {
            return "nothing";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(i == n - 1 ? " and " : (stringArray[i - 1].endsWith(",") ? " " : ", "));
            }
            stringBuilder.append(stringArray[i]);
        }
        return stringBuilder.charAt(stringBuilder.length() - 1) == ',' ? stringBuilder.substring(0, stringBuilder.length() - 1) : stringBuilder.toString();
    }

    static String adh(int n, String string) {
        return n + " " + string + (n == 1 ? "" : "s");
    }

    static String flv(int n) {
        String string = String.valueOf(n);
        if (n < 1000) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < string.length(); ++i) {
            if (i > 0 && (string.length() - i) % 3 == 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(string.charAt(i));
        }
        return stringBuilder.toString();
    }

    static String fni(int n) {
        if (n > 0 && n % 3600 == 0) {
            return n == 3600 ? "one hour" : n / 3600 + " hours";
        }
        if (n > 0 && n % 60 == 0) {
            return n == 60 ? "one minute" : n / 60 + " minutes";
        }
        return n + " seconds";
    }

    static String adh(String string, int n) {
        if (string == null || string.indexOf(123) < 0) {
            return string;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        int[] nArray = sFPveMasteryConfig == null ? null : sFPveMasteryConfig.getGateCost(n);
        boolean bl = sFSlayerConfig != null && sFSlayerConfig.getMasteryOrbPointCost() > 0;
        return string.replace("{auraLevel}", String.valueOf(2)).replace("{cap}", String.valueOf(n * 10)).replace("{trial}", qsz.fao(n)).replace("{priceSold}", rwt.aad(nArray, bl)).replace("{price}", rwt.aad(nArray, false));
    }

    static int abi(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null || sFGuiManagerDarkfall.aofz.auoo == null) {
            return 0;
        }
        int n = rwt.aam(sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.ciot.auuh));
        if (!qsz.elf(n)) {
            return 0;
        }
        return rwt.aam(sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cipk[n - 1].auuh));
    }

    private static int aam(now now2) {
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    static rwv fnj(int n) {
        String string = qsz.els(n);
        String string2 = qsz.elr(n);
        String string3 = string2.length() == 0 ? qsz.elq(n) : hhp.akxx.ayf(string2);
        String string4 = rwt.fni(3600);
        return new rwv(-2, 0, rwt.csol.csry.replace("{auraName}", string), rwt.csol.csrz.replace("{auraName}", string), rwt.csol.cssa.replace("{auraName}", string).replace("{effect}", string3).replace("{duration}", string4), rwt.fnk(n), rwt.csol.cssc);
    }

    static rwv aqr(int n, int n2) {
        String string = hhp.akxx.ayf(qsz.elj(n));
        return new rwv(-2, 0, rwt.adh(rwt.csom.csry, n2), rwt.adh(rwt.csom.csrz, n2), rwt.adh(rwt.csom.cssa.replace("{mastery}", string), n2), rwt.csom.cssb, rwt.csom.cssc);
    }

    static String fnk(int n) {
        return "gui/resources/mastery_buff_" + qsz.eli(n).toLowerCase(Locale.ENGLISH) + "_aura.dds";
    }

    rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl) {
        this(sFGuiDarkfall, rwv2, qxr2, bl, rwt.xzi(), rwt.xzj(), "Step " + rwv2.csrx + " of 7", rwv2.cssb, "", false, csny);
    }

    rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl, int n, int n2, String string) {
        this(sFGuiDarkfall, rwv2, qxr2, bl, n, String.valueOf(n2), csog, rwv2.cssb != null ? rwv2.cssb : rwt.fnl(n), string, false, null);
    }

    rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, int n, int n2, String string, boolean bl) {
        this(sFGuiDarkfall, rwv2, qxr2, bl, n, String.valueOf(n2), csog, rwv2.cssb != null ? rwv2.cssb : rwt.fnl(n), string, true, null);
    }

    rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, String string) {
        this(sFGuiDarkfall, rwv2, qxr2, true, 0, "", string, rwv2.cssb, "", false, null);
    }

    rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl, String string, rww rww2) {
        this(sFGuiDarkfall, rwv2, qxr2, bl, 0, "", string, rwv2.cssb, "", false, rww2);
    }

    rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl, String string, rww rww2, String string2, Runnable runnable) {
        this(sFGuiDarkfall, rwv2, qxr2, bl, 0, "", string, rwv2.cssb, "", false, rww2, string2, runnable);
    }

    rwt(SFGuiDarkfall sFGuiDarkfall, rux rux2, qxr qxr2, boolean bl, Runnable runnable) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(472, 60));
        this.csph = sFGuiDarkfall;
        this.cspi = new rvh(sFGuiDarkfall, this);
        this.cspj = qxr2;
        int n = rux2.btlu == 1 ? 4 : (rux2.btlu == 2 ? 5 : 0);
        this.cspk = new rwv(-1, 0, rux2.crvp, rux2.crvp, rux2.crvq, rux2.crvr, n);
        this.cspl = rux2.crvo;
        this.cspm = rux2.crvr;
        this.cspn = rux2.crvp;
        this.cspo = rux2.crvp;
        this.cspp = rux2.crvq;
        this.csps = 0;
        this.cspt = rux2.crvs;
        this.cspq = n == 0 ? null : rux2.crvt;
        this.cspr = null;
        this.cspu = true;
        this.cspv = false;
        this.cspw = true;
        this.csrl = null;
        this.csrm = 0;
        this.csrt = "";
        this.csru = "";
        this.csrv = 1;
        this.cspx = runnable == null ? null : rux2.crvx;
        this.cspy = runnable;
        this.apuf = bl;
        this.build();
        this.aao(rux2.crvu, rux2.crvv, rux2.crvw);
    }

    private rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl, int n, String string, String string2, String string3, String string4, boolean bl2, rww rww2) {
        this(sFGuiDarkfall, rwv2, qxr2, bl, n, string, string2, string3, string4, bl2, rww2, null, null);
    }

    private rwt(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl, int n, String string, String string2, String string3, String string4, boolean bl2, rww rww2, String string5, Runnable runnable) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(472, 60));
        this.csph = sFGuiDarkfall;
        this.cspi = new rvh(sFGuiDarkfall, this);
        this.cspj = qxr2;
        this.cspk = rwv2;
        this.cspl = string2;
        this.cspm = string3;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(n);
        String string6 = rof2 == null || rof2.DisplayName == null ? "monsters" : rof2.DisplayName;
        int n2 = Math.max(1, rwt.abi(sFGuiDarkfall.mfz()));
        String string7 = rwv2 != csod && rwv2 != csoe ? string6 : sfl.adk(string6, sfl.aag(sFGuiDarkfall.mfz(), n));
        this.cspn = rwt.aab(rwv2.csry, string, string7, n2) + string4;
        this.cspo = rwt.aab(rwv2.csrz, string, string6, n2);
        this.cspp = rwt.aab(rwv2.cssa, string, string6, n2);
        this.csps = n;
        String string8 = rwv2.cssc == 2 ? "Slayer Contract Board" : (rwv2.cssc == 1 ? "Slayer Master Aero" : (this.cspq = rwv2.cssc == 3 ? "Nearest " + string6 : null));
        this.cspr = rwv2.cssc == 2 ? "The board stands next to Aero." : (rwv2.cssc == 1 ? "Aero stands at every Slayer camp." : null);
        this.cspt = 0;
        this.cspv = rwv2.csrw == 3;
        this.cspu = rwv2.csrw == -1 || this.cspv || rww2 != null;
        this.cspw = bl2 && this.cspr == null;
        this.cspx = runnable == null ? null : string5;
        this.cspy = runnable;
        this.csrl = rww2;
        this.csrm = rww2 == null ? 0 : rwv2.csrx;
        this.atqs = rug.fle(this.csrm);
        this.csrt = string;
        this.csru = string6;
        this.csrv = n2;
        this.apuf = bl;
        this.build();
    }

    private static String aab(String string, String string2, String string3, int n) {
        return rwt.adh(string, n).replace("{kills}", string2).replace("{quarry}", string3).replace("  ", " ").trim();
    }

    private static int xzi() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        return sFSlayerConfig == null ? 0 : sFSlayerConfig.getGuideTaskId();
    }

    private static String xzj() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        return sFSlayerConfig == null ? "" : String.valueOf(sFSlayerConfig.getGuideKills());
    }

    private static String fnl(int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        String string = sla.aab(sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(n));
        return string != null ? string : csoh;
    }

    rwv xzk() {
        return this.cspk;
    }

    boolean nhm() {
        return this.apuf;
    }

    boolean xzl() {
        return !this.apuf && this.csrk;
    }

    int uro() {
        return this.atqs;
    }

    int xzm() {
        return this.cspk.csrx;
    }

    String xzn() {
        return this.cspo;
    }

    String getText() {
        return this.cspp;
    }

    void aac(Runnable runnable) {
        if (runnable == this.cspz) {
            return;
        }
        if (this.aryk) {
            this.xzz();
        }
        this.cspz = runnable;
        if (this.ouu()) {
            this.build();
            this.csqn = true;
            this.yac();
        }
    }

    String xzo() {
        return this.cspq;
    }

    boolean xzp() {
        return this.csqc;
    }

    float xzq() {
        return this.csqd;
    }

    float xzr() {
        return this.csqe;
    }

    float xzs() {
        return this.csqf;
    }

    String xzt() {
        return this.csqk;
    }

    boolean aai(kay kay2) {
        return this.ouu() && kay2 != null && this.ovj() == kay2;
    }

    void aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d, boolean bl) {
        this.csqa = bl;
        if (d >= this.csqb) {
            this.csqb = d + 1.0;
            this.csqc = this.cspk.cssc != 0 && this.aap(sFGuiManagerDarkfall, d);
            this.csqn = true;
            this.yac();
        }
        if (this.cspw && this.apuf && !this.aryk && this.csqh != null != this.xzu()) {
            this.build();
            this.csqn = true;
            this.yac();
        }
        this.yab();
    }

    private boolean xzu() {
        return this.cspq != null && this.xzv() && (this.csqc || !this.cspw);
    }

    private boolean xzv() {
        return this.csrl == null || this.atqs >= this.csrm;
    }

    void pho() {
        this.byq(true);
    }

    void xzw() {
        this.byq(false);
    }

    boolean xzx() {
        return this.aryk;
    }

    boolean aab(int n, int n2, boolean bl, String string, String string2) {
        if (!this.cspu || n == this.csqu && n2 == this.csqv && bl == this.csqw && string == this.csqx && string2 == this.csqy) {
            return false;
        }
        this.csqu = n;
        this.csqv = n2;
        this.csqw = bl;
        this.csqx = string;
        this.csqy = string2;
        String string3 = ruw.aan(n, n2, bl);
        String string4 = this.csqt = string3.length() == 0 ? string3 : string + string3 + string2;
        if (this.csqs != null) {
            this.csqs.bdx(this.csqt);
        }
        if (this.cspv) {
            this.csra = ruw.aqg(n, n2);
            if (this.csqz != null) {
                this.csqz.bdx(this.csra);
            }
        }
        return true;
    }

    boolean aao(int n, int n2, boolean bl) {
        return this.aab(n, n2, bl, "", "");
    }

    int xzy() {
        return this.cspv ? this.csps : 0;
    }

    String vtg() {
        return this.csqt;
    }

    @Override
    public void lyq() {
        if (this.aryk || !this.apuf || this.csqa || !this.csph.mgd()) {
            return;
        }
        SFPoint sFPoint = this.ovk();
        this.csrb = this.csqp != null && this.csqp.contains(sFPoint);
        this.csrc = this.csqq != null && this.csqq.contains(sFPoint);
        this.csrd = this.csqr != null && this.csqr.contains(sFPoint);
        this.csre = this.csrr != null && this.csrr.contains(sFPoint);
        this.csrf = this.csrs != null && this.csrs.contains(sFPoint);
        this.aryk = true;
        this.aovp = false;
        this.csrg = this.csph.pah().X;
        this.csrh = this.csph.pah().Y;
        this.csri = this.csrg - this.ovn();
        this.csrj = this.csrh - this.ovo();
        this.oxc();
    }

    @Override
    public void lxy() {
        if (!this.aryk) {
            super.lxy();
            return;
        }
        int n = this.csph.pah().X;
        int n2 = this.csph.pah().Y;
        if (!(this.aovp || Math.abs(n - this.csrg) <= 4 && Math.abs(n2 - this.csrh) <= 4)) {
            this.aovp = true;
        }
        if (this.aovp) {
            this.ahl(this.fnn(n - this.csri), this.fno(n2 - this.csrj));
        }
    }

    @Override
    public void lxz() {
        if (!this.aryk) {
            super.lxz();
            return;
        }
        boolean bl = !this.aovp && this.csrb && this.csqp != null && this.csqp.contains(this.ovk());
        boolean bl2 = !this.aovp && this.csrc && this.csqq != null && this.csqq.contains(this.ovk());
        boolean bl3 = !this.aovp && this.csrd && this.csqr != null && this.csqr.contains(this.ovk());
        boolean bl4 = !this.aovp && this.csre && this.csrr != null && this.csrr.contains(this.ovk());
        boolean bl5 = !this.aovp && this.csrf && this.csrs != null && this.csrs.contains(this.ovk());
        this.csrk = bl;
        this.xzz();
        if (bl) {
            this.byq(false);
        } else if (bl2 && this.cspy != null) {
            this.cspy.run();
        } else if (bl3 && this.cspz != null) {
            this.cspz.run();
        } else if (bl4 || bl5) {
            this.fnm(bl4 ? -1 : 1);
        }
    }

    private void fnm(int n) {
        rwv rwv2;
        int n2 = rug.acf(this.atqs, n, this.csrm);
        if (this.csrl == null || n2 == this.atqs) {
            return;
        }
        rwv rwv3 = rwv2 = n2 >= this.csrm ? null : this.csrl.flm(n2);
        if (n2 < this.csrm && rwv2 == null) {
            return;
        }
        this.atqs = n2;
        this.csrn = rwv2 == null ? null : this.csrl.fln(n2);
        this.csro = rwv2 == null ? null : rwt.aab(rwv2.csry, this.csrt, this.csru, this.csrv);
        this.csrp = rwv2 == null ? null : rwt.aab(rwv2.cssa, this.csrt, this.csru, this.csrv);
        this.csrq = rwv2 == null ? null : rwv2.cssb;
        this.build();
        this.csqn = true;
        this.yac();
        this.yab();
        this.abj(this.csph.mfz());
    }

    @Override
    public void mgl() {
        if (this.aryk) {
            this.xzz();
        }
        super.mgl();
    }

    @Override
    public SFCursor mpq() {
        if (!(!this.apuf || this.csqp != null && this.csqp.contains(this.ovk()) || this.csqq != null && this.csqq.contains(this.ovk()) || this.csqr != null && this.csqr.contains(this.ovk()) || this.csrr != null && this.csrr.contains(this.ovk()) || this.csrs != null && this.csrs.contains(this.ovk()))) {
            return this.csph.axla;
        }
        return super.mpq();
    }

    @Override
    public void cne() {
        if (this.aryk) {
            this.aryk = false;
            this.aovp = false;
            if (this.oxe()) {
                this.oxd();
            }
        }
        super.cne();
    }

    private void xzz() {
        boolean bl = this.aovp;
        this.aryk = false;
        this.aovp = false;
        this.csrb = false;
        this.csrc = false;
        this.csrd = false;
        this.csre = false;
        this.csrf = false;
        if (this.oxe()) {
            this.oxd();
        }
        if (bl) {
            this.cspj.amb(this.ovn(), this.ovo());
        }
    }

    private void byq(boolean bl) {
        if (bl == this.apuf) {
            return;
        }
        if (this.aryk) {
            this.xzz();
        }
        this.apuf = bl;
        if (bl) {
            this.csrk = false;
            if (this.ouu() && this.ovj() != null) {
                this.ovx();
            }
        }
        this.atqs = rug.fle(this.csrm);
        this.build();
        this.csqn = true;
        this.yac();
        this.yab();
        this.abj(this.csph.mfz());
    }

    private void build() {
        this.cspi.clear();
        this.csqh = null;
        this.csqi = null;
        this.csql = null;
        this.csqm = -1;
        this.csqp = null;
        this.csqq = null;
        this.csqr = null;
        this.csrr = null;
        this.csrs = null;
        this.csqs = null;
        this.csqz = null;
        if (this.apuf) {
            this.yaa();
        } else {
            this.ahm(1, 1);
        }
    }

    private void yaa() {
        int n;
        int n2;
        int n3;
        String string;
        rvi rvi2 = this.cspi.xxx();
        boolean bl = this.xzv();
        String string2 = string = bl ? this.cspm : this.csrq;
        if (string != null) {
            this.cspi.aae(string, 14, 18, 64);
        }
        int n4 = 92;
        int n5 = 472 - n4 - 14;
        boolean bl2 = this.csrl != null && this.csrm > 1;
        this.cspi.aaa(bl ? this.cspl : this.csrn, n4, 10, bl2 ? n5 - 48 - 4 - 6 : n5, 16, this.csph.awtk.awim, rvh.csam, SFComponentText$ALIGNMENT_X.LEFT);
        if (this.cspu && bl) {
            this.csqs = this.cspi.aaa(this.csqt, n4, 10, bl2 ? n5 - 48 - 4 - 6 : n5, 16, this.csph.awtk.awim, rvh.csak, SFComponentText$ALIGNMENT_X.RIGHT);
        }
        if (bl2) {
            n3 = 434;
            this.csrr = this.aae(n3 - 4 - 24, "<", rug.apw(this.atqs, this.csrm));
            this.csrs = this.aae(n3, ">", rug.apx(this.atqs, this.csrm));
        }
        this.cspi.aaa(bl ? this.cspn : this.csro, n4, 27, n5, 24, this.csph.awtk.awip, bl ? rvh.csak : rvh.csam, SFComponentText$ALIGNMENT_X.LEFT);
        this.cspi.aab(n4, 54, n5, 1, rvh.csai);
        n3 = this.cspi.aaa(bl ? this.cspp : this.csrp, n4, 60, n5, this.csph.awtk.awin, rvh.csal);
        if (this.xzu()) {
            this.csqh = this.cspi.aae(cspb, n4 + 32, (n3 += 6) + 32, 64);
            this.csqh.abw(rvh.csan);
            n2 = this.cspv ? 72 : 0;
            this.csqi = this.cspi.aaa("", n4 + 64 + 8, n3, n5 - 64 - 8 - n2, 64, this.csph.awtk.awin, rvh.csan, SFComponentText$ALIGNMENT_X.LEFT);
            if (this.cspv) {
                this.csqz = this.cspi.aaa(this.csra, n4 + n5 - 64, n3, 64, 64, this.csph.awtk.awin, rvh.csak, SFComponentText$ALIGNMENT_X.RIGHT);
            }
            this.csqj = this.cspq.length() == 0 ? "" : this.cspq + "  -  ";
            n3 += 68;
        }
        n2 = Math.max(82, n3) + 10;
        int n6 = 362;
        this.cspi.aaa(n6, n2, 96, 26, "Got it", this.csph.awtk.awin, true);
        this.csqp = new SFRectangle(n6, n2, 96, 26);
        if (this.cspx != null) {
            n = n6 - 8 - 96;
            this.cspi.aaa(n, n2, 96, 26, this.cspx, this.csph.awtk.awin, true);
            this.csqq = new SFRectangle(n, n2, 96, 26);
        }
        if (this.cspz != null) {
            n = (this.csqq != null ? this.csqq.X : n6) - 8 - 96;
            this.cspi.aaa(n, n2, 96, 26, nfb.bqtb.fjh(), this.csph.awtk.awin, true);
            this.csqr = new SFRectangle(n, n2, 96, 26);
        }
        this.ahm(472, n2 + 26 + 14);
        rvi2.aqm(472, n2 + 26 + 14);
    }

    private SFRectangle aae(int n, String string, boolean bl) {
        this.cspi.aaa(n, 8, 24, 18, string, this.csph.awtk.awim, bl);
        return bl ? new SFRectangle(n, 8, 24, 18) : null;
    }

    private void yab() {
        if (!this.apuf || this.csqa) {
            if (!this.ovr()) {
                this.bew(true);
            }
            if (this.ovn() != -10000 || this.ovo() != -10000) {
                this.ahl(-10000, -10000);
            }
            return;
        }
        if (this.ovr()) {
            this.bew(false);
        }
        if (this.aovp) {
            return;
        }
        int n = this.cspj.vwd() ? this.cspj.vwe() : (SFDarkfallConfig.sab() - this.ovt()) / 2;
        int n2 = this.cspj.vwd() ? this.cspj.vwf() : 96;
        n = this.fnn(n);
        n2 = this.fno(n2);
        if (n != this.ovn() || n2 != this.ovo()) {
            this.ahl(n, n2);
        }
    }

    private int fnn(int n) {
        return Math.max(0, Math.min(n, SFDarkfallConfig.sab() - this.ovt()));
    }

    private int fno(int n) {
        return Math.max(0, Math.min(n, SFDarkfallConfig.sac() - this.ovu()));
    }

    private boolean aap(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return false;
        }
        SFVector3 sFVector3 = SFManagerForCharacter.cbw();
        if (sFVector3 == null) {
            return false;
        }
        if (this.cspk.cssc == 3) {
            if (!rvk.aaa(sFGuiManagerDarkfall, this.csps, sFVector3.x, sFVector3.y, sFVector3.z, d, this.csqg)) {
                return false;
            }
            this.fnp(this.csqg.cpak);
            return this.abv(this.csqg.aisz, sFVector3.y, this.csqg.Z);
        }
        if (this.cspk.cssc == 4) {
            if (!rvk.aab(sFGuiManagerDarkfall, this.cspt, sFVector3.x, sFVector3.y, sFVector3.z, d, this.csqg)) {
                return false;
            }
            this.fnp(this.csqg.cpak);
            return this.abv(this.csqg.aisz, sFVector3.y, this.csqg.Z);
        }
        if (this.cspk.cssc == 5) {
            SFVector3 sFVector32 = qyy.aac(sFGuiManagerDarkfall, this.cspt);
            return sFVector32 != null && this.abv(sFVector32.x, sFVector32.y, sFVector32.z);
        }
        SFVector3 sFVector33 = rwt.aaa(sFGuiManagerDarkfall, this.cspk.cssc, sFVector3);
        if (sFVector33 != null) {
            return this.abv(sFVector33.x, sFVector33.y, sFVector33.z);
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        String string = sFSlayerConfig == null ? null : sFSlayerConfig.nearestCamp(sFVector3.x, sFVector3.z);
        rnr rnr2 = string == null ? null : (rnr)sFSlayerConfig.getCamps().get(string);
        return rnr2 != null && this.abv(rnr2.cosb, sFVector3.y, rnr2.cosc);
    }

    private void fnp(int n) {
        if (n == this.cpak) {
            return;
        }
        this.cpak = n;
        this.csqk = rvk.fna(n);
        this.csqm = -1;
    }

    private boolean abv(float f, float f2, float f3) {
        this.csqd = f;
        this.csqe = f2;
        this.csqf = f3;
        return true;
    }

    private static SFVector3 aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n, SFVector3 sFVector3) {
        if (sFGuiManagerDarkfall.aogj == null || SFResourceConstants.uor <= 0) {
            return null;
        }
        String string = n == 2 ? "contract board" : "slayer master";
        SFVector3 sFVector32 = null;
        float f = 0.0f;
        for (huc huc2 : sFGuiManagerDarkfall.aogj.olo()) {
            SFVector3 sFVector33;
            nlg nlg2;
            String string2;
            if (huc2 == null || huc2.aonn == null || huc2.aonn.Type != SFResourceConstants.uor || (string2 = (nlg2 = huc2.mnl()) == null ? null : nlg2.fjh()) == null || !string2.toLowerCase().contains(string) || (sFVector33 = huc2.getWorldPosition()) == null) continue;
            float f2 = sFVector3.distanceLength(sFVector33);
            if (sFVector32 != null && !(f2 < f)) continue;
            sFVector32 = sFVector33;
            f = f2;
        }
        return sFVector32;
    }

    private void yac() {
        if (this.csqh == null || this.csqi == null) {
            return;
        }
        if (this.csqh.ovr() == this.csqc) {
            this.csqh.bew(!this.csqc);
        }
        if (!this.csqc) {
            String string;
            this.csqm = -1;
            String string2 = string = this.cspr != null ? this.cspr : "";
            if (!string.equals(this.csql)) {
                this.csql = string;
                this.csqi.bdx(string);
            }
        }
    }

    void abj(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (this.csqh == null || this.csqi == null || !this.csqc || sFGuiManagerDarkfall == null) {
            return;
        }
        SFVector3 sFVector3 = SFManagerForCharacter.cbw();
        float f = rvk.abh(sFGuiManagerDarkfall);
        if (sFVector3 == null || Float.isNaN(f)) {
            return;
        }
        if (!this.csqn && f == this.csqo && sFVector3.x == this.cnun && sFVector3.z == this.cnuo) {
            return;
        }
        this.csqn = false;
        this.csqo = f;
        this.cnun = sFVector3.x;
        this.cnuo = sFVector3.z;
        float f2 = this.csqd - sFVector3.x;
        float f3 = this.csqe - sFVector3.y;
        float f4 = this.csqf - sFVector3.z;
        this.csqh.ats(rvk.abu(f2, f4, f));
        int n = (int)Math.sqrt(f2 * f2 + f3 * f3 + f4 * f4);
        if (n != this.csqm) {
            this.csqm = n;
            this.csql = null;
            this.csqi.bdx((this.csqk.length() == 0 ? this.csqj : this.csqk) + n + " m");
        }
    }
}

