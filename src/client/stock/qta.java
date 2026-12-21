// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class qta {
    private final aiq cicg;
    private final Map cich = new HashMap();
    private long cici = 0L;
    private SFGUID clyq = null;
    private final rex cojp = new rex();
    private long cicj = 0L;
    private boolean cick = false;
    private Map cicl = null;
    private long cicn = 0L;
    private long cico = 0L;
    private long cicp = 0L;
    private long cicq = 0L;
    private long cojq = 0L;
    private int chyc = 0;
    private SFGUID cidb = null;
    private SFGUID cidc = null;
    private long cidd = 0L;
    private long cide = 0L;
    private float cidg = 0.0f;
    private int cidh = 0;
    private final long[] cojr = new long[8];
    private long cidj = 0L;
    private int cojs = -1;
    private int cojt = 0;
    private long coju = 0L;
    private SFGUID clyr = null;
    private long clys = 0L;
    private SFVector3 clyt = null;
    private final ArrayList clyu = new ArrayList();
    private SFGUID clyv = null;
    private SFGUID cojv = null;
    private SFGUID cidk = null;
    private int cjvg = 0;
    private boolean cidl = false;
    private long cidm = 0L;
    private int cjvh = 0;
    private SFGUID cidn = null;
    private boolean cojw = false;
    private int cojx = -1;
    private final rmt cojy = new rmt();
    private final int[] cojz = new int[8];
    private final SFGUID[] coka = new SFGUID[8];
    private final int[] cokb = new int[8];
    private SFGUID clyx = null;
    private int cidv = 0;
    private long cidw = 0L;
    private int cidx = 0;
    private SFGUID cokc = null;
    private int cokd = 0;
    private long coke = 0L;
    private final Map cidy = new HashMap();
    private final Map cidz = new HashMap();
    private int cjvi = 0;
    private long cjvj = 0L;
    private int cieb = 0;
    private long ciec = 0L;
    private final Map cied = new HashMap();
    private final Map ckob = new HashMap();
    private final Map cliw = new HashMap();
    private final Map clix = new HashMap();
    private final rnb[] cokf = new rnb[8];
    private SFGUID cokg = null;
    private SFGUID cokh = null;
    private SFGUID coki = null;
    private String cokj = null;
    private int cokk = 0;
    private int cokl = 0;
    private SFGUID cokm = null;
    private long cokn = 0L;
    private static final long coko = 600000L;
    private long cokp = 0L;
    private static final String ciep = "berserker, cutthroat, vanguard, elementalist, oracle, blightcaller, deadeye or 1-7";
    public static final int cokq = -1;
    private static final long cokr = 600000L;
    private static final String[] coks = new String[]{"se_pe_mastery_soul_wisp", "se_pe_mastery_soul_wisp_2", "se_pe_mastery_soul_wisp_3", "se_pe_mastery_soul_wisp_4"};
    private static final float cokt = 40.0f;
    private static volatile int[] coku = null;
    private SFGUID cokv = null;
    private boolean cokw = false;
    private static final long cokx = 10000L;
    private long coky = 0L;
    private int clza = 0;
    private long clzb = 0L;
    private SFVector3 clzc = null;
    private static final float clzd = 0.75f;
    private static final String[] cieq = new String[]{"r_Arrow Fire", "r_Arrow Ice", "r_Arrow Acid", "r_Arrow Lightning", "r_Arrow Holy", "r_Arrow Unholy"};
    private static final int[] cier = new int[]{2704, 2096, 1680, 3536, 3248, 5536};
    private static final String[] cies = new String[]{"Fire Protection Penalty", "Cold Protection Penalty", "Acid Protection Penalty", "Lightning Protection Penalty", "Holy Protection Penalty", "Unholy Protection Penalty"};
    private static final Map ciet = new HashMap();
    private long cokz = 0L;
    private static final long cola = 5000L;
    private final HashMap colb = new HashMap();
    private static int[] colc = null;
    private float cold = 0.0f;
    private long ckoc = 0L;
    private long ckod = 0L;
    private SFGUID ckoe = null;
    private int cole = 0;
    private String ckof = null;
    private fnp ckog = null;
    private long ckoh = 0L;
    private int ckoi = 0;
    private int ckoj = 900000;
    private nir ckok = null;
    private long ckol = 0L;
    private int ckom = 0;
    private int ckon = Integer.MIN_VALUE;
    private int clze = Integer.MIN_VALUE;
    private int clzf = Integer.MIN_VALUE;
    private boolean clzg = false;
    private boolean colf = false;
    private static final float[] colg = new float[]{1.0f, 1.3f, 1.6f, 1.9f};
    private static final float cieu = 0.0f;
    private static final float ciev = 0.1f;
    private static final float ciew = 0.25f;
    private static final String[] ciex = qsz.fau(3);
    private static final int[] ciey = qsz.faw(3);
    private static final String[] ciez = qsz.fau(2);
    private static final int[] cifa = qsz.faw(2);
    private static final String[] cifb = qsz.fau(7);
    private static final int[] cifc = qsz.faw(7);
    private static final float[] cifd = qsz.fav(3);
    private static final float[] cife = qsz.fav(2);
    private static final float[] ciff = qsz.fav(7);
    private static final String[] clzh = qsz.fau(5);
    private static final int[] clzi = qsz.faw(5);
    private static final float[] clzj = qsz.fav(5);
    private static final String[] colh = qsz.fau(1);
    private static final int[] coli = qsz.faw(1);
    private static final float[] colj = qsz.fav(1);
    private static final String[][] clzk = new String[][]{ciex, ciez, cifb, clzh, colh};
    private static final float[][] colk = new float[][]{cifd, cife, ciff, clzj, colj};
    private boolean coll = false;
    private boolean colm = false;
    private boolean coln = false;
    private boolean colo = false;
    private boolean colp = false;
    private boolean colq = false;

    public qta(aiq aiq2) {
        this.cicg = aiq2;
    }

    public void aaa(int n, SFVector3 sFVector3, boolean bl, int n2) {
        int n3;
        int n4;
        if (!SFResourceConstants.emt(n)) {
            this.clq("victim is not mastery-hostile (companion, pet or not a monster)");
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled()) {
            this.clq("mastery config missing or SystemEnabled=false");
            return;
        }
        if (sFPveMasteryConfig.getLevelMpThresholds().length != 50) {
            this.clq("LevelMpTable has " + sFPveMasteryConfig.getLevelMpThresholds().length + " entries, not 50 - no MP can be paid");
            return;
        }
        if (this.cicg.axp() == null) {
            this.clq("no attribute manager");
            return;
        }
        int n5 = this.emp(4103);
        if (n5 == 0) {
            n5 = this.aaa(sFPveMasteryConfig);
        }
        if (!qsz.elf(n5)) {
            this.clq("no active mastery");
            return;
        }
        if (n5 == 2 && this.aah(2, System.currentTimeMillis())) {
            this.aad(sFPveMasteryConfig);
        }
        if (!sFPveMasteryConfig.isProgressionEnabled()) {
            this.clq("ProgressionEnabled=false");
            return;
        }
        float f = SFResourceConstants.bry(n);
        if (f <= 0.0f) {
            this.clq("victim rt=" + n + " has initial health " + f + " - MP is health x multipliers, so this pays nothing");
            return;
        }
        float f2 = this.cicg.uvx() == null ? 0.0f : this.cicg.uvx().fgl(2);
        int n6 = rnb.bfr(this.cicg.eqd(0));
        double d = Math.max(0.0, 1.0 + (double)(f2 + (float)n6) / 100.0);
        double d2 = (double)(f * this.aaa(sFVector3, sFPveMasteryConfig) * this.aaa(n, sFPveMasteryConfig) * sFPveMasteryConfig.getSpawnClassMultiplier(f) * this.aab(n, sFPveMasteryConfig)) * d / 10.0;
        int n7 = rmw.aaa(Collections.emptyList(), f, this.xcv(), n2);
        if (n7 > 1) {
            d2 *= (double)rmw.fcx(n7);
        } else if (bl) {
            d2 *= (double)sFPveMasteryConfig.getAssistXpFraction();
        }
        rnb rnb2 = this.fbi(n5);
        int n8 = rnb2.ams(d2);
        if (n8 <= 0) {
            this.clq("kill worth " + d2 + " MP - carried, not a whole point yet (health " + f + ")");
            return;
        }
        int n9 = qsz.elg(n5);
        int n10 = this.emp(n9);
        int n11 = this.emp(qsz.elh(n5));
        if (n11 < 1) {
            n11 = 1;
        }
        if ((n4 = n10 > Integer.MAX_VALUE - n8 ? Integer.MAX_VALUE : n10 + n8) >= (n3 = sFPveMasteryConfig.getMpCapForTier(n11))) {
            rnb2.xfa();
        }
        if (n4 > n3) {
            n4 = n3;
        }
        if (n4 <= n10) {
            this.clq("already at the tier " + n11 + " cap of " + n3 + " MP - break the gate");
            this.aod(n5, n11);
            return;
        }
        this.als(n9, n4);
        int n12 = sFPveMasteryConfig.getLevelForMp(n10);
        int n13 = sFPveMasteryConfig.getLevelForMp(n4);
        if (n13 > n12) {
            this.aaa(n5, n13, n4, sFPveMasteryConfig);
        } else {
            this.aaa(n5, n4 - n10, n4, n13, sFPveMasteryConfig);
        }
    }

    private rnb fbi(int n) {
        if (this.cokf[n] == null) {
            this.cokf[n] = new rnb();
        }
        return this.cokf[n];
    }

    private SFGUID xcv() {
        SFGUID sFGUID = this.cicg.azj();
        return sFGUID != null ? sFGUID : this.cicg.getGUID();
    }

    private void clq(String string) {
    }

    public void bss(SFGUID sFGUID) {
        this.bst(sFGUID);
        this.bqz(sFGUID);
        this.cied.remove(sFGUID);
        this.clix.remove(sFGUID);
    }

    private void aag(int n, int n2, float f) {
        if (f <= 0.0f) {
            return;
        }
        afq afq2 = this.cicg.axp();
        if (afq2 == null) {
            return;
        }
        afu afu2 = afq2.adb(n);
        afu afu3 = afq2.adb(n2);
        if (afu2 == null || afu3 == null || afu2.aom() <= 0.0f) {
            return;
        }
        afu2.aak(Math.min(afu2.aom() + f, afu3.aom()));
    }

    public int vjk() {
        if (this.cicg.axp() == null) {
            return 0;
        }
        return this.emp(4103);
    }

    public void xcw() {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        if (sFListItemTree == null) {
            return;
        }
        for (int i = 1; i <= 7; ++i) {
            dhf dhf2;
            int n;
            String string = qsz.fbg(i);
            if (string == null || string.length() == 0 || (n = sFListItemTree.arm(string)) <= 0 || !cux2.had().bzh(n) || (dhf2 = cux2.had().bzj(n)) == null) continue;
            float f = this.fbj(i);
            if (dhf2.cce() == f) continue;
            dhf2.bft(f);
        }
    }

    public float fbj(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !qsz.elf(n) || this.cicg.axp() == null) {
            return 0.0f;
        }
        return sFPveMasteryConfig.getDisplayLevelForMp(this.emp(qsz.elg(n)));
    }

    public int elv(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !qsz.elf(n) || this.cicg.axp() == null) {
            return 0;
        }
        return sFPveMasteryConfig.getLevelForMp(this.emp(qsz.elg(n)));
    }

    private int aoa(int n, int n2) {
        int n3 = this.aby(n, 5, n2);
        return Math.min(n3, qsz.abw(n, 5, this.xcx()));
    }

    private int xcx() {
        return this.cojx >= 0 ? this.cojx : 0;
    }

    private int xcy() {
        int n = this.emp(4843);
        return n <= 0 ? -1 : Math.min(n - 1, 4);
    }

    public String xcz() {
        if (this.cicg.axp() == null) {
            return "";
        }
        String string = this.fcs(4842);
        return string == null ? "" : string;
    }

    private int aby(int n, int n2, int n3) {
        return qsz.aae(n, n2, n3, this.xcz());
    }

    private int aob(int n, int n2) {
        return this.aby(n, n2, this.elv(n));
    }

    private int fbk(int n) {
        return this.aob(n, 4);
    }

    private int fbl(int n) {
        int n2 = this.fbk(n);
        if (this.cojs < 0 || this.cojt != n) {
            return n2;
        }
        return Math.min(n2, this.cojs);
    }

    private boolean aah(int n, long l) {
        return this.cidj != 0L && l < this.cidj && this.cojt == n;
    }

    private void aae(int n, int n2, long l) {
        this.cidj = l;
        this.cojs = n2;
        this.cojt = n;
    }

    private void xda() {
        this.cidj = 0L;
        this.cojs = -1;
        this.cojt = 0;
        this.xdd();
    }

    public float aab(azz azz2, float f, float f2) {
        if (f2 >= 0.0f || azz2 == null || azz2.cis() || !this.aah(1, System.currentTimeMillis()) || !SFResourceConstants.emt(azz2.ciq())) {
            return f2;
        }
        float f3 = 1.0f;
        if (f + f2 >= f3) {
            return f2;
        }
        return Math.min(0.0f, f3 - f);
    }

    public float aab(azz azz2, float f) {
        return f > 0.0f && this.aao(azz2) ? 0.0f : f;
    }

    public boolean aao(azz azz2) {
        if (azz2 == null || azz2.cif() != 352 || !this.aah(SFGamelogicInfo.vlv())) {
            return false;
        }
        cux cux2 = this.cicg.axi();
        SFGUID sFGUID = azz2.cip();
        return cux2 != null && sFGUID != null && !sFGUID.equals(cux2.getGUID()) && SFResourceConstants.buq(azz2.ciq());
    }

    private void fbm(int n) {
        this.xdb();
        cux cux2 = this.cicg.axi();
        if (n <= 0 || cux2 == null || cux2.gvz() == null) {
            return;
        }
        int n2 = SFGamelogicInfo.sbv().arm("Berserker Fury");
        if (n2 <= 0) {
            return;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(3600.0);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n2);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(n);
        cux2.gvz().aaa((azx)azz2);
        this.cokh = azz2.cik();
    }

    private void xdb() {
        if (this.cokh == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 != null && cux2.gvz() != null) {
            cux2.gvz().abh(this.cokh);
        }
        this.cokh = null;
    }

    private void xdc() {
        this.xdd();
        this.xdh();
        this.cokg = this.clr("se_pe_mastery_berserker_rage");
    }

    private void xdd() {
        this.bwj(this.cokg);
        this.cokg = null;
        this.xdf();
    }

    private void xde() {
        String string = null;
        int n = 0;
        long l = System.currentTimeMillis();
        if (this.aah(SFGamelogicInfo.vlv()) && this.aah(1, l)) {
            cux cux2 = this.cicg.axi();
            doi doi2 = cux2 == null ? null : cux2.haf();
            float f = this.xee();
            float[] fArray = qsz.cohy;
            for (int i = fArray.length; i >= 1; --i) {
                float f2 = fArray[i - 1] + (this.cokk >= i ? 0.03f : 0.0f);
                if (!(f < f2)) continue;
                n = i;
                break;
            }
            String string2 = string = doi2 == null ? null : qta.acy("se_wglow_berserker_enrage_" + n + "_", doi2.gdu);
            if (string != null && SFSpecialEffectConstants.ago(string) <= 0) {
                string = null;
            }
        }
        if (string == null ? this.coki == null : string.equals(this.cokj) && this.coki != null) {
            return;
        }
        this.xdf();
        if (string != null) {
            this.coki = this.clr(string);
            this.cokj = this.coki != null ? string : null;
            this.cokk = this.coki != null ? n : 0;
        }
    }

    private void xdf() {
        this.bwj(this.coki);
        this.coki = null;
        this.cokj = null;
        this.cokk = 0;
    }

    private void xdg() {
        boolean bl;
        int n = 0;
        long l = System.currentTimeMillis();
        boolean bl2 = bl = this.aah(SFGamelogicInfo.vlv()) && !this.aah(1, l) && this.elv(1) >= qsz.ali(1, 0);
        if (bl) {
            float f = this.xee();
            float[] fArray = qsz.cohy;
            for (int i = fArray.length; i >= 1; --i) {
                float f2 = fArray[i - 1] + (this.cokl >= i ? 0.03f : 0.0f);
                if (!(f < f2)) continue;
                n = i;
                break;
            }
        }
        if (n == this.cokl && (n == 0 || this.cokm != null)) {
            this.cokn = 0L;
            return;
        }
        if (bl && n < this.cokl && this.cokm != null) {
            if (this.cokn == 0L) {
                this.cokn = l;
                return;
            }
            if (l - this.cokn < 4000L) {
                return;
            }
        }
        this.cokn = 0L;
        SFGUID sFGUID = this.cokm;
        this.cokm = null;
        this.cokl = 0;
        if (n > 0) {
            this.cokm = this.clr(qsz.cohx[n - 1]);
            this.cokl = this.cokm != null ? n : 0;
        }
        this.bwj(sFGUID);
        if (this.cokl > 0) {
            this.fbm(this.cokl);
        } else {
            this.xdb();
        }
    }

    private void xdh() {
        this.bwj(this.cokm);
        this.cokm = null;
        this.cokl = 0;
        this.cokn = 0L;
        this.xdb();
    }

    private SFGUID clr(String string) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return null;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            this.clu("effect " + string + " missing - run the worldbuilder's mastery_fx.py install");
            return null;
        }
        SFGUID sFGUID = cux2.getMessageDelegator().azx(net.bpfx);
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = sFGUID;
        gsk2.TargetObjectGUID = cux2.gdz().getGUID();
        gsk2.TargetPosition = cux2.gdz().gav();
        cux2.getMessageDelegator().abd(gsk2);
        return sFGUID;
    }

    private void bwj(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            return;
        }
        gsm gsm2 = (gsm)cux2.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        cux2.getMessageDelegator().abd(gsm2);
    }

    private int fbn(int n) {
        return Math.max(0, this.aoc(n, 4));
    }

    public int aoc(int n, int n2) {
        return qsz.aad(n, n2, this.elv(n), this.xcz());
    }

    public void abz(int n, int n2, int n3) {
        boolean bl;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            this.clu("rank choice refused: mastery system off");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_RANK_SYSTEM_OFF"));
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = this.cojq + 1000L;
        if (this.cojq != 0L && l < l2) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RANK_COOLDOWN", new nlg[]{new nly(String.valueOf(Math.max(1L, (l2 - l + 999L) / 1000L)))}));
            return;
        }
        this.cojq = l;
        if (!qsz.elf(n) || !this.fbt(n)) {
            this.clu("rank choice refused: mastery " + n + " not learned");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RANK_NOT_LEARNED", new nlg[]{new nly(this.xdi())}));
            return;
        }
        String string = qsz.elj(n);
        if (n2 < 0 || n2 >= 6) {
            this.clu("rank choice refused: slot " + n2);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RANK_BAD_SLOT", new nlg[]{new nly(String.valueOf(n2))}));
            return;
        }
        boolean bl2 = bl = n2 == 5;
        if (bl && !qsz.elt(n)) {
            this.clu("rank choice refused: " + qsz.eli(n) + " has no aura");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RANK_NO_AURA", new nlg[]{new nmc(string)}));
            return;
        }
        nlg nlg2 = this.aab(sFPveMasteryConfig, n, n2);
        int n4 = this.elv(n);
        int n5 = qsz.abu(n, n2, n4);
        if (n5 == -1) {
            this.clu("rank choice refused: slot " + n2 + " locked at level " + n4);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RANK_SLOT_LOCKED", new nlg[]{nlg2, new nly(String.valueOf(qsz.abv(n, n2, 0))), new nly(String.valueOf(n4))}));
            return;
        }
        if (n3 < 0 || n3 > n5) {
            int n6;
            this.clu("rank choice refused: rank " + n3 + " above unlocked " + n5 + " (slot " + n2 + ", level " + n4 + ")");
            int n7 = qsz.abv(n, n2, n3);
            int n8 = n6 = bl ? n5 + 1 : n5;
            if (n7 < 0) {
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd(bl ? "NOTIFICATION_PVE_MASTERY_AURA_TIER_BAD" : "NOTIFICATION_PVE_MASTERY_RANK_BAD_RANK", new nlg[]{nlg2, new nly(String.valueOf(n6))}));
            } else {
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd(bl ? "NOTIFICATION_PVE_MASTERY_AURA_TIER_TOO_HIGH" : "NOTIFICATION_PVE_MASTERY_RANK_TOO_HIGH", new nlg[]{nlg2, new nly(String.valueOf(n6)), new nly(String.valueOf(bl ? n3 + 1 : n3)), new nly(String.valueOf(n7))}));
            }
            return;
        }
        String string2 = this.xcz();
        boolean bl3 = n3 == n5;
        int n9 = bl3 ? -1 : n3;
        this.acz(4842, qsz.aad(string2, n, n2, n9));
        this.clu("rank choice: " + qsz.eli(n) + " slot " + n2 + " -> " + (String)(bl3 ? "top (" + n5 + ")" : String.valueOf(n3)) + ", '" + string2 + "' -> '" + this.xcz() + "'");
        nly nly2 = new nly(String.valueOf(bl ? n3 + 1 : n3));
        nly nly3 = new nly(String.valueOf(bl ? n5 + 1 : n5));
        if (bl) {
            nly nly4 = new nly(String.valueOf(qta.aaa(sFPveMasteryConfig, n3)));
            nmc nmc2 = new nmc(string);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, bl3 ? new nmd("NOTIFICATION_PVE_MASTERY_AURA_TIER_SET_TOP", new nlg[]{nmc2, nly2, nly4}) : new nmd("NOTIFICATION_PVE_MASTERY_AURA_TIER_SET", new nlg[]{nmc2, nly2, nly3, nly4}));
            if (this.cidl && n3 > this.xcx() && this.emp(4103) == n) {
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_AURA_TIER_NEXT_LIGHT", new nlg[]{new nly(String.valueOf(this.xcx() + 1))}));
            }
            return;
        }
        if (n2 == 4) {
            nly nly5 = new nly(String.valueOf(qta.aab(sFPveMasteryConfig, n3)));
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, bl3 ? new nmd("NOTIFICATION_PVE_MASTERY_CAPSTONE_RANK_SET_TOP", new nlg[]{nlg2, nly2, nly5}) : new nmd("NOTIFICATION_PVE_MASTERY_CAPSTONE_RANK_SET", new nlg[]{nlg2, nly2, nly3, nly5}));
            return;
        }
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, bl3 ? new nmd("NOTIFICATION_PVE_MASTERY_RANK_SET_TOP", new nlg[]{nlg2, nly2}) : new nmd("NOTIFICATION_PVE_MASTERY_RANK_SET", new nlg[]{nlg2, nly2, nly3}));
    }

    private String xdi() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 1; i <= 7; ++i) {
            if (!this.fbt(i)) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(qsz.eli(i));
        }
        return stringBuilder.length() == 0 ? "none" : stringBuilder.toString();
    }

    private nlg aab(SFPveMasteryConfig sFPveMasteryConfig, int n, int n2) {
        if (n2 == 5) {
            return new nly(qsz.els(n));
        }
        qsx[] qsxArray = sFPveMasteryConfig.getAlterations(n);
        if (n2 >= 0 && n2 < qsxArray.length && qsxArray[n2] != null) {
            return new nmc(qsxArray[n2].vvb());
        }
        return new nly(qsz.eli(n) + " " + n2);
    }

    private static int aaa(SFPveMasteryConfig sFPveMasteryConfig, int n) {
        return qsz.aab(sFPveMasteryConfig == null ? 0 : sFPveMasteryConfig.getAuraEssenceCost(), sFPveMasteryConfig == null ? null : sFPveMasteryConfig.getAuraRankCostPercent(), n);
    }

    private static int aab(SFPveMasteryConfig sFPveMasteryConfig, int n) {
        return qsz.aab(sFPveMasteryConfig == null ? 0 : sFPveMasteryConfig.getCapstoneEssenceCost(), sFPveMasteryConfig == null ? null : sFPveMasteryConfig.getCapstoneRankCostPercent(), n);
    }

    private int aaa(SFPveMasteryConfig sFPveMasteryConfig) {
        int n = sFPveMasteryConfig.getAutoActivateMasteryIndex();
        if (!qsz.elf(n)) {
            return 0;
        }
        if (!sFPveMasteryConfig.isMasteryAvailable(n)) {
            nhv.aav(5, "SFPveMasteryManager", "autoActivateMastery() AutoActivateMasteryIndex is " + n + ", which AvailableMasteries does not include - nobody is auto-activated.");
            return 0;
        }
        if (!this.fbt(n)) {
            this.clt("before a test mastery is given");
            this.als(qsz.elh(n), 1);
            nhv.aav(3, "SFPveMasteryManager", "autoActivateMastery() " + this.cicg.awb() + " was GIVEN " + qsz.eli(n) + " without learning it - AutoActivateMasteryIndex is a test setting.");
        }
        this.als(4103, n);
        this.vjm();
        this.vkr();
        nhv.aav(2, "SFPveMasteryManager", "autoActivateMastery() Activated " + qsz.eli(n) + " mastery for " + this.cicg.awb());
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ACTIVATED", new nlg[]{new nmc(qsz.elj(n))}));
        return n;
    }

    private void aaa(int n, int n2, int n3, SFPveMasteryConfig sFPveMasteryConfig) {
        this.vjm();
        this.vkr();
        nhv.aav(2, "SFPveMasteryManager", "notifyLevelUp() " + this.cicg.awb() + " reached " + qsz.eli(n) + " mastery level " + n2);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY_MILESTONE, new nmd("NOTIFICATION_PVE_MASTERY_LEVEL_UP", new nlg[]{new nmc(qsz.elj(n)), new nly(String.valueOf(n2)), new nly(this.aac(n, n3, n2, sFPveMasteryConfig))}));
    }

    private void aaa(int n, int n2, int n3, int n4, SFPveMasteryConfig sFPveMasteryConfig) {
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY_PROGRESS, new nmd("NOTIFICATION_PVE_MASTERY_KILL_PROGRESS", new nlg[]{new nly(String.valueOf(n2)), new nmc(qsz.elj(n)), new nly(String.valueOf(n4)), new nly(this.aac(n, n3, n4, sFPveMasteryConfig))}));
    }

    private void aod(int n, int n2) {
        if (n2 >= 5) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l - this.cokp > 600000L) {
            this.cokp = l;
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TIER_CAPPED", new nlg[]{new nmc(qsz.elj(n)), new nly(String.valueOf(Math.min(n2 * 10, 50))), new nly(qsz.fao(n2))}));
        }
    }

    private String aac(int n, int n2, int n3, SFPveMasteryConfig sFPveMasteryConfig) {
        int[] nArray = sFPveMasteryConfig.getLevelMpThresholds();
        if (n3 >= nArray.length) {
            return n2 + " XP, max level";
        }
        int n4 = sFPveMasteryConfig.getMpCapForTier(Math.max(1, this.emp(qsz.elh(n))));
        if (n2 >= n4) {
            return n2 + " / " + n4 + " XP";
        }
        return n2 + " / " + nArray[n3] + " XP";
    }

    private float aaa(SFVector3 sFVector3, SFPveMasteryConfig sFPveMasteryConfig) {
        if (sFVector3 == null) {
            return sFPveMasteryConfig.getGreenZoneMultiplier();
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        if (sFGamelogicInfo$TileRating == null) {
            return sFPveMasteryConfig.getGreenZoneMultiplier();
        }
        float f = sFGamelogicInfo$TileRating.isRedZone() ? sFPveMasteryConfig.getRedZoneMultiplier() : (sFGamelogicInfo$TileRating.isBlueZone() ? sFPveMasteryConfig.getGreenZoneMultiplier() : (sFGamelogicInfo$TileRating.isYellowZone() ? sFPveMasteryConfig.getYellowZoneMultiplier() : sFPveMasteryConfig.getNeutralZoneMultiplier()));
        if (sFGamelogicInfo$TileRating == SFGamelogicInfo$TileRating.LAWFUL_DUNGEON || sFGamelogicInfo$TileRating == SFGamelogicInfo$TileRating.LAWLESS_DUNGEON) {
            f += sFPveMasteryConfig.getDungeonBonus();
        }
        return f;
    }

    private float aaa(int n, SFPveMasteryConfig sFPveMasteryConfig) {
        if (SFResourceConstants.bsf(n)) {
            return sFPveMasteryConfig.getBossMultiplier();
        }
        if (SFResourceConstants.bsw(n)) {
            return sFPveMasteryConfig.getChampionMultiplier();
        }
        String[] stringArray = sFPveMasteryConfig.getEliteFamilyNames();
        for (int i = 0; i < stringArray.length; ++i) {
            int n2 = SFResourceConstants.apv(stringArray[i]);
            if (n2 <= 0 || n != n2 && !SFGamelogicInfo.sby().adz(n, n2)) continue;
            return sFPveMasteryConfig.getEliteMultiplier();
        }
        return 1.0f;
    }

    /*
     * WARNING - void declaration
     */
    private float aab(int n, SFPveMasteryConfig sFPveMasteryConfig) {
        Object object;
        if (this.cicl == null) {
            this.cicl = new HashMap();
            object = sFPveMasteryConfig.getNpcXpModifiersRaw();
            if (((String)object).trim().length() > 0) {
                void entry;
                String[] stringArray = ((String)object).split(",");
                boolean i = false;
                while (entry < stringArray.length) {
                    String[] stringArray2 = stringArray[entry].split("=");
                    if (stringArray2.length != 2) {
                        nhv.aav(5, "SFPveMasteryManager", "getNpcXpModifier() Invalid NpcXpModifiers entry '" + stringArray[entry] + "'");
                    } else {
                        int n2 = SFResourceConstants.cej(stringArray2[0].trim());
                        if (n2 <= 0) {
                            nhv.aav(2, "SFPveMasteryManager", "getNpcXpModifier() '" + stringArray2[0].trim() + "' is not installed on this server - entry skipped");
                        } else {
                            try {
                                this.cicl.put(n2, Float.valueOf(stringArray2[1].trim()));
                            }
                            catch (NumberFormatException numberFormatException) {
                                nhv.aav(5, "SFPveMasteryManager", "getNpcXpModifier() Invalid modifier in '" + stringArray[entry] + "'");
                            }
                        }
                    }
                    ++entry;
                }
            }
        }
        if ((object = (Float)this.cicl.get(n)) != null) {
            return ((Float)object).floatValue();
        }
        for (Map.Entry entry : this.cicl.entrySet()) {
            if (!SFGamelogicInfo.sby().adz(n, (Integer)entry.getKey())) continue;
            return ((Float)entry.getValue()).floatValue();
        }
        return 1.0f;
    }

    public void vjl() {
        this.emq(4103);
        this.emq(4112);
        this.emq(4837);
        this.emq(4113);
        this.emq(4114);
        this.emq(4843);
        this.emq(4844);
        this.emq(4845);
        this.fct(4842);
        for (int i = 1; i <= 7; ++i) {
            this.emq(qsz.elg(i));
            this.emq(qsz.elh(i));
        }
        this.vjm();
    }

    public void vjm() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.cicg.axp() == null) {
            return;
        }
        int n = this.emp(4103);
        for (int i = 1; i <= 7; ++i) {
            afu afu2;
            float f = 0.0f;
            if (i == n) {
                f = sFPveMasteryConfig.getLevelForMp(this.emp(qsz.elg(i)));
            }
            if ((afu2 = this.emo(qsz.elk(i))) != null) {
                afu2.aak(f);
            }
            this.abp(qsz.elk(i), f);
            float f2 = qsz.eku((int)f);
            afu afu3 = this.emo(qsz.ell(i));
            if (afu3 != null) {
                afu3.aak(f2);
            }
            this.abp(qsz.ell(i), f2);
        }
    }

    public void elw(int n) {
        int n2;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || n <= 0 || this.cicg.axp() == null) {
            return;
        }
        int n3 = this.emp(4103);
        if (!qsz.elf(n3)) {
            return;
        }
        int n4 = qsz.elg(n3);
        int n5 = this.emp(n4);
        int n6 = Math.min(n5 + n, sFPveMasteryConfig.getMpCapForTier(n2 = Math.max(1, this.emp(qsz.elh(n3)))));
        if (n6 <= n5) {
            return;
        }
        this.als(n4, n6);
        int n7 = sFPveMasteryConfig.getLevelForMp(n5);
        int n8 = sFPveMasteryConfig.getLevelForMp(n6);
        if (n8 > n7) {
            this.aaa(n3, n8, n6, sFPveMasteryConfig);
        }
    }

    public void fbo(int n) {
        if (n < 0) {
            this.aew(-((long)n));
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || n <= 0 || this.cicg.axp() == null) {
            this.cicg.aaa("[Mastery] DEV: no mastery XP granted (amount " + n + (sFPveMasteryConfig == null ? ", no mastery config" : "") + ").", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            return;
        }
        int n2 = this.emp(4103);
        if (!qsz.elf(n2)) {
            this.cicg.aaa("[Mastery] DEV: no mastery XP granted - no active mastery.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            return;
        }
        int n3 = qsz.elg(n2);
        int n4 = this.emp(n3);
        int n5 = Math.max(1, this.emp(qsz.elh(n2)));
        int n6 = sFPveMasteryConfig.getMpCapForTier(n5);
        int n7 = (int)Math.min((long)n4 + (long)n, (long)n6);
        String string = qsz.eli(n2);
        if (n7 <= n4) {
            this.cicg.aaa("[Mastery] DEV: " + string + " is at its tier " + n5 + " gate (" + n6 + " xp) - nothing granted. Open the gate or use /set_mastery.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            return;
        }
        this.als(n3, n7);
        int n8 = sFPveMasteryConfig.getLevelForMp(n4);
        int n9 = sFPveMasteryConfig.getLevelForMp(n7);
        if (n9 > n8) {
            this.aaa(n2, n9, n7, sFPveMasteryConfig);
        }
        this.cicg.aaa("[Mastery] DEV: +" + (n7 - n4) + " xp to " + string + ". Level " + n9 + " (" + n7 + " xp)" + (String)(n7 == n6 ? " - stopped at the tier " + n5 + " gate." : "."), SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
    }

    private void aew(long l) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n = this.emp(4103);
        if (sFPveMasteryConfig == null || this.cicg.axp() == null || !qsz.elf(n)) {
            this.cicg.aaa("[Mastery] DEV: no mastery XP removed - " + (sFPveMasteryConfig == null ? "no mastery config." : "no active mastery."), SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            return;
        }
        int n2 = qsz.elg(n);
        int n3 = this.emp(n2);
        int n4 = (int)Math.max(0L, (long)n3 - l);
        this.als(n2, n4);
        this.vjm();
        this.vkr();
        this.cicg.aaa("[Mastery] DEV: -" + (n3 - n4) + " xp from " + qsz.eli(n) + ". Level " + sFPveMasteryConfig.getLevelForMp(n4) + " (" + n4 + " xp)" + (n4 == 0 ? " - at 0 xp, nothing below." : "."), SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
    }

    public void alo(int n, int n2) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (this.cicg.axp() == null) {
            return;
        }
        if (!qsz.elf(n)) {
            this.cicg.aaa("[Mastery] DEV: unknown mastery - use berserker, cutthroat, vanguard, elementalist, oracle, blightcaller, deadeye or 1-7.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            return;
        }
        int n3 = this.alq(n, Math.min(Math.max(n2, 0), 50));
        if (n3 < 0) {
            return;
        }
        this.cicg.aaa("[Mastery] DEV: " + qsz.eli(n) + " set to level " + n3 + " and activated.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
    }

    private boolean aaa(boolean bl, float f) {
        long l = System.currentTimeMillis();
        long l2 = bl ? this.cicp : this.cicq;
        long l3 = l2 + (long)(f * 1000.0f);
        if (l2 != 0L && l < l3) {
            int n = (int)Math.max(1L, (l3 - l + 999L) / 1000L);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TEST_COOLDOWN", new nlg[]{new nly(String.valueOf(n))}));
            return false;
        }
        if (bl) {
            this.cicp = l;
        } else {
            this.cicq = l;
        }
        return true;
    }

    private boolean fbp(int n) {
        if (!qsz.elf(n)) {
            return false;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return false;
        }
        int n2 = SFGamelogicInfo.sbz().arm(qsz.fbg(n));
        return n2 > 0 && cux2.had().bzh(n2);
    }

    public void fbq(int n) {
        if (n == -1) {
            SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
            if (sFPveMasteryConfig == null || this.cicg.axp() == null) {
                return;
            }
            if (!sFPveMasteryConfig.isTestLevelSetEnabled()) {
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_TEST_LEVEL_CLOSED"));
                return;
            }
            if (!this.aaa(true, 3.0f)) {
                return;
            }
            for (int i = 1; i <= 7; ++i) {
                if (!this.fbt(i) && !this.fbp(i)) continue;
                this.fbs(i);
            }
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.cicg.axp() == null) {
            return;
        }
        if (!sFPveMasteryConfig.isTestLevelSetEnabled()) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_TEST_LEVEL_CLOSED"));
            return;
        }
        if (!this.aaa(true, 3.0f)) {
            return;
        }
        this.fbs(n);
    }

    public void fbr(int n) {
        if (this.cicg.axp() == null) {
            return;
        }
        if (n == -1) {
            for (int i = 1; i <= 7; ++i) {
                if (!this.fbt(i) && !this.fbp(i)) continue;
                this.fbs(i);
            }
            return;
        }
        this.fbs(n);
    }

    private void fbs(int n) {
        int n2;
        cux cux2;
        if (!qsz.elf(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TEST_UNKNOWN_MASTERY", new nlg[]{new nly(ciep)}));
            return;
        }
        if (!this.fbt(n) && !this.fbp(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TEST_NOT_LEARNED", new nlg[]{new nmc(qsz.elj(n))}));
            return;
        }
        if (this.emp(4103) == n) {
            this.als(4103, 0);
            this.bty(true);
            this.cidl = false;
            this.cojw = false;
            this.cidm = 0L;
            this.cojx = -1;
            this.als(4114, 0);
            this.als(4843, 0);
        }
        this.als(qsz.elg(n), 0);
        this.als(qsz.elh(n), 0);
        if (this.emp(4837) / 10 == n) {
            this.als(4837, 0);
        }
        if (this.emp(4841) == n) {
            this.als(4841, 0);
        }
        if ((cux2 = this.cicg.axi()) != null && cux2.had() != null && (n2 = SFGamelogicInfo.sbz().arm(qsz.fbg(n))) > 0 && cux2.had().bzh(n2)) {
            cux2.had().bzk(n2);
        }
        this.vjm();
        this.vkr();
        nhv.aav(2, "SFPveMasteryManager", "testForgetMastery() " + this.cicg.awb() + " unlearned " + qsz.eli(n));
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TEST_FORGOTTEN", new nlg[]{new nmc(qsz.elj(n))}));
    }

    public void alp(int n, int n2) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.cicg.axp() == null) {
            return;
        }
        if (!sFPveMasteryConfig.isTestLevelSetEnabled()) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_TEST_LEVEL_CLOSED"));
            return;
        }
        if (!this.aaa(true, 3.0f)) {
            return;
        }
        if (!qsz.elf(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TEST_UNKNOWN_MASTERY", new nlg[]{new nly(ciep)}));
            return;
        }
        if (!sFPveMasteryConfig.isMasteryAvailable(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NOT_IN_BUILD", new nlg[]{new nmc(qsz.elj(n))}));
            return;
        }
        int n3 = Math.min(Math.max(n2, 1), 50);
        int n4 = this.alq(n, n3);
        if (n4 < 0) {
            return;
        }
        if (n3 == n2) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TEST_LEVEL_SET", new nlg[]{new nmc(qsz.elj(n)), new nly(String.valueOf(n4))}));
        } else {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TEST_LEVEL_SET_CLAMPED", new nlg[]{new nmc(qsz.elj(n)), new nly(String.valueOf(n4)), new nly(String.valueOf(1)), new nly(String.valueOf(50))}));
        }
    }

    public void vjn() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.cicg.axp() == null) {
            return;
        }
        if (!sFPveMasteryConfig.isTestLevelSetEnabled()) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_TEST_ESSENCE_CLOSED"));
            return;
        }
        if (!this.aaa(false, 15.0f)) {
            return;
        }
        int n = this.emp(4103);
        if (!qsz.elf(n) || !sFPveMasteryConfig.isMasteryAvailable(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_TEST_NO_MASTERY"));
            return;
        }
        this.elx(sFPveMasteryConfig.getEssencePoolCap());
    }

    private int alq(int n, int n2) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || sFPveMasteryConfig.getLevelMpThresholds().length != 50) {
            return -1;
        }
        int n3 = n2 <= 0 ? 0 : sFPveMasteryConfig.getLevelMpThresholds()[n2 - 1];
        int n4 = Math.max(1, Math.min(5, (n2 + 10 - 1) / 10));
        this.clt("before a set level");
        this.als(qsz.elg(n), n3);
        this.als(qsz.elh(n), n4);
        int n5 = this.emp(4103);
        this.als(4103, n);
        this.vjm();
        this.vkr();
        this.aoh(n5, n);
        return n2;
    }

    public void vjo() {
        nhv.aav(3, "SFPveMasteryManager", "devResetCooldowns() clearing mastery cooldowns for " + String.valueOf(this.cicg.getGUID()));
        this.cich.clear();
        this.cicj = 0L;
        this.cokp = 0L;
        Arrays.fill(this.cojr, 0L);
        this.als(4113, 0);
        this.ely(4113);
        int n = this.waj();
        this.cicg.aaa("[Mastery] DEV: alteration, capstone and mastery-swap cooldowns reset" + (String)(n > 0 ? " (" + n + " skill timer(s) cleared)." : "."), SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
    }

    private int waj() {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < clzk.length; ++i) {
            String[] stringArray = clzk[i];
            for (int j = 0; j < stringArray.length; ++j) {
                int n2 = SFGamelogicInfo.sbz().arm(stringArray[j]);
                if (n2 <= 0 || !cux2.had().bzh(n2)) continue;
                cux2.had().aeu(n2, n2);
                this.etu(n2);
                ++n;
            }
        }
        this.vkr();
        return n;
    }

    public void etu(int n) {
        cux cux2 = this.cicg.axi();
        if (n <= 0 || cux2 == null || cux2.getMessageDelegator() == null || cux2.getGUID() == null || cux2.hbg() == null) {
            return;
        }
        SFGUID sFGUID = cux2.hbg().ity();
        if (sFGUID == null) {
            return;
        }
        gqm gqm2 = (gqm)cux2.getMessageDelegator().aap(4624, cux2.getGUID(), sFGUID);
        gqm2.ConfigType = 12;
        gqm2.SkillType = n;
        cux2.getMessageDelegator().abd(gqm2);
    }

    public void elx(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.cicg.axp() == null) {
            return;
        }
        int n2 = Math.min(Math.max(n, 0), sFPveMasteryConfig.getEssencePoolCap());
        this.als(4112, n2);
        this.cicg.aaa("[Mastery] DEV: essence pool set to " + n2 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
    }

    public void vjp() {
        this.ely(4103);
        this.ely(4112);
        this.ely(4837);
        this.ely(4113);
        this.fcu(4842);
        this.abp(7328, 0.0f);
        this.abp(7488, 0.0f);
        this.abp(7492, 0.0f);
        this.abp(7584, 0.0f);
        this.abp(7600, 0.0f);
        this.abp(7632, 0.0f);
        this.abp(7520, 0.0f);
        this.abp(7536, 0.0f);
        this.abp(7568, 0.0f);
        this.vkr();
        this.cidv = 0;
        this.cidw = 0L;
        this.cidy.clear();
        this.cidz.clear();
        this.cjvi = 0;
        this.cjvj = 0L;
        this.cieb = 0;
        this.ciec = 0L;
        for (int i = 1; i <= 7; ++i) {
            this.ely(qsz.elg(i));
            this.ely(qsz.elh(i));
        }
        this.vjm();
        this.coky = System.currentTimeMillis() + 10000L;
    }

    private afo vjq() {
        if (this.cicg.axi() == null) {
            return null;
        }
        return this.cicg.axi().gvx();
    }

    private void ely(int n) {
        afo afo2 = this.vjq();
        if (afo2 == null) {
            return;
        }
        afx afx2 = afo2.adi(n);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(n);
            afo2.aab(afx2);
        }
        afx2.aet(this.emp(n));
    }

    private void abp(int n, float f) {
        afo afo2 = this.vjq();
        if (afo2 == null) {
            return;
        }
        afu afu2 = afo2.adb(n);
        if (afu2 == null) {
            afu2 = new afu();
            afu2.setType(n);
            afo2.aab(afu2);
        }
        afu2.aak(f);
    }

    public int elz(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || n <= 0 || this.cicg.axp() == null) {
            return 0;
        }
        int n2 = this.emp(4112);
        int n3 = sFPveMasteryConfig.getEssencePoolCap() - n2;
        if (n3 <= 0) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ESSENCE_POOL_FULL", new nlg[]{new nly(String.valueOf(n2))}));
            return 0;
        }
        int n4 = Math.min(n, n3);
        this.als(4112, n2 + n4);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ESSENCE_ATTUNED", new nlg[]{new nly(String.valueOf(n4)), new nly(String.valueOf(n2 + n4)), new nly(String.valueOf(sFPveMasteryConfig.getEssencePoolCap()))}));
        return n4;
    }

    public void ema(int n) {
        if (n <= 0 || this.cicg.axp() == null) {
            return;
        }
        int n2 = this.emp(4112);
        this.als(4112, Math.max(0, n2 - n));
    }

    public int vjr() {
        if (this.cicg.axp() == null) {
            return 0;
        }
        return this.emp(4112);
    }

    public void aaa(int n, SFGUID sFGUID, SFVector3 sFVector3, boolean bl, int n2) {
        if (!SFResourceConstants.emt(n)) {
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return;
        }
        if (!this.xdk()) {
            return;
        }
        float f = SFResourceConstants.bry(n);
        if (f <= 0.0f) {
            return;
        }
        float f2 = this.fby(3);
        double d = rmy.aaa(f, sFPveMasteryConfig.getSoulEssencePerHp(), sFPveMasteryConfig.getSoulHpExponent(), sFPveMasteryConfig.getSoulMinEssence(), f2, n2, bl, sFPveMasteryConfig.getAssistXpFraction());
        int n3 = rmy.aaa(d, niu.six().siy());
        if (n3 <= 0) {
            return;
        }
        int n4 = this.emp(4112);
        int n5 = rmy.acb(n3, n4, sFPveMasteryConfig.getEssencePoolCap());
        if (n5 <= 0) {
            long l = System.currentTimeMillis();
            if (l - this.cicj > 600000L) {
                this.cicj = l;
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ESSENCE_POOL_FULL", new nlg[]{new nly(String.valueOf(n4))}));
            }
            return;
        }
        this.als(4112, n4 + n5);
        this.aaa(sFVector3, sFGUID, n5);
    }

    public void aaa(SFVector3 sFVector3, SFGUID sFGUID, int n) {
        try {
            this.aab(sFVector3, sFGUID, n);
        }
        catch (RuntimeException runtimeException) {
            this.cls(String.valueOf(runtimeException));
        }
    }

    private static synchronized int[] xdj() {
        if (coku != null) {
            return coku;
        }
        if (!SFSpecialEffectConstants.arl(coks[0])) {
            return null;
        }
        int[] nArray = new int[coks.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = SFSpecialEffectConstants.arl(coks[i]) ? SFSpecialEffectConstants.ago(coks[i]) : -1;
        }
        int[] nArray2 = rmy.ady(nArray);
        if (nArray2 == null) {
            return null;
        }
        for (int i = 1; i < nArray2.length; ++i) {
            if (nArray[i] == nArray2[i]) continue;
            nhv.aav(5, "SFPveMasteryManager", "soul wisp fault (logged once): effect '" + coks[i] + "' is not in the effect data, '" + coks[0] + "' drawn in its place");
        }
        coku = nArray2;
        return nArray2;
    }

    private void aab(SFVector3 sFVector3, SFGUID sFGUID, int n) {
        if (sFVector3 == null) {
            return;
        }
        if (sFGUID != null && sFGUID.equals(this.cokv)) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null || cux2.getMessageDelegator() == null) {
            return;
        }
        SFVector3 sFVector32 = cux2.gdz().gav();
        SFGUID sFGUID2 = cux2.gdz().getGUID();
        if (sFVector32 == null || sFGUID2 == null) {
            return;
        }
        if (SFVector3.subtract(sFVector32, sFVector3).length() > 40.0f) {
            return;
        }
        int[] nArray = coku;
        if (nArray == null) {
            nArray = qta.xdj();
        }
        if (nArray == null) {
            this.cls("the smallest wisp (SOUL_WISP_FX[0]) is not in the effect data");
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n2 = rmy.aac(n, sFPveMasteryConfig == null ? null : sFPveMasteryConfig.getSoulWispTierMinEssence(), coks.length);
        this.cokv = sFGUID;
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = nArray[n2];
        gsk2.TargetObjectGUID = sFGUID2;
        gsk2.TargetPosition = new SFVector3(sFVector32);
        gsk2.SourcePosition = new SFVector3(sFVector3);
        gsk2.ajtk |= 2;
        cux2.getMessageDelegator().abd(gsk2);
    }

    private void cls(String string) {
        if (this.cokw) {
            return;
        }
        this.cokw = true;
        nhv.aav(5, "SFPveMasteryManager", "soul wisp fault (souls already banked, logged once): " + string);
    }

    public boolean fbt(int n) {
        if (!qsz.elf(n) || this.cicg.axp() == null) {
            return false;
        }
        return this.emp(qsz.elh(n)) > 0;
    }

    public boolean fbu(int n) {
        return this.acp(n, true);
    }

    private boolean acp(int n, boolean bl) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || !qsz.elf(n) || this.cicg.axp() == null) {
            return false;
        }
        if (!sFPveMasteryConfig.isMasteryAvailable(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NOT_IN_BUILD", new nlg[]{new nmc(qsz.elj(n))}));
            return false;
        }
        if (this.fbt(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ALREADY_LEARNED", new nlg[]{new nmc(qsz.elj(n))}));
            return false;
        }
        this.clt("before learning " + qsz.eli(n));
        this.als(qsz.elh(n), 1);
        nhv.aav(2, "SFPveMasteryManager", "tryLearnMastery() " + this.cicg.awb() + " learned " + qsz.eli(n));
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_LEARNED", new nlg[]{new nmc(qsz.elj(n)), new nly(String.valueOf(10))}));
        if (bl && this.emp(4103) == 0) {
            this.acx(n, "tryLearnMastery()");
        }
        return true;
    }

    private boolean acx(int n, String string) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (!(sFPveMasteryConfig != null && sFPveMasteryConfig.isSystemEnabled() && this.fbt(n) && sFPveMasteryConfig.isMasteryAvailable(n) && this.emp(4103) == 0)) {
            nhv.aav(3, "SFPveMasteryManager", string + " " + this.cicg.awb() + " - " + qsz.eli(n) + " not activated: unlearned, locked, or another mastery is active");
            return false;
        }
        this.als(4103, n);
        this.vjm();
        this.vkr();
        nhv.aav(2, "SFPveMasteryManager", string + " Activated " + qsz.eli(n) + " mastery for " + this.cicg.awb());
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ACTIVATED", new nlg[]{new nmc(qsz.elj(n))}));
        return true;
    }

    public boolean fbv(int n) {
        return this.fbt(n) || this.fbp(n);
    }

    public boolean xdk() {
        for (int i = 1; i <= 7; ++i) {
            if (!this.fbt(i)) continue;
            return true;
        }
        return false;
    }

    public void acy(int n, String string) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        cux cux2 = this.cicg.axi();
        if (sFPveMasteryConfig == null || cux2 == null || cux2.had() == null || this.cicg.axp() == null) {
            return;
        }
        for (int i = 1; i <= 7; ++i) {
            if (i == n || this.fbt(i) || !this.fbp(i)) continue;
            String string2 = qsz.fbg(i);
            if (!sFPveMasteryConfig.isMasteryAvailable(i)) {
                nhv.aav(3, "SFPveMasteryManager", "releaseUnpaidUnlocks() " + this.cicg.awb() + " (" + string + ") holds " + string2 + " for a locked mastery - left alone");
                continue;
            }
            cux2.had().bzk(SFGamelogicInfo.sbz().arm(string2));
            nhv.aav(3, "SFPveMasteryManager", "releaseUnpaidUnlocks() " + this.cicg.awb() + " (" + string + ") held " + string2 + " but never learned or bought it - taken back, a Slayer Master sells it");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NOT_LEARNED", new nlg[]{new nmc(qsz.elj(i))}));
        }
    }

    private void aex(long l) {
        if (this.coky == 0L || l < this.coky) {
            return;
        }
        this.coky = 0L;
        this.xdl();
    }

    private void xdl() {
        int n;
        int n2;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return;
        }
        this.clt("login");
        int n3 = this.emp(4841);
        int n4 = n2 = this.xdk() || !qsz.elf(n3) ? 0 : n3;
        if (n2 != 0 && this.fbp(n2) && sFPveMasteryConfig.isMasteryAvailable(n2)) {
            nhv.aav(3, "SFPveMasteryManager", "repairMasteryState() " + this.cicg.awb() + " holds " + qsz.fbg(n2) + ", the path's free mastery, but never learned it - learning it now");
            this.acp(n2, false);
        }
        this.acy(n2, "login");
        if (this.cicg.uvx() != null) {
            this.cicg.uvx().cmm("login");
        }
        if (this.emp(4103) == 0 && (n = this.aaf(sFPveMasteryConfig)) != 0) {
            nhv.aav(3, "SFPveMasteryManager", "repairMasteryState() " + this.cicg.awb() + " knows a mastery but has none active - activating " + qsz.eli(n));
            this.acx(n, "repairMasteryState()");
        }
    }

    private int aaf(SFPveMasteryConfig sFPveMasteryConfig) {
        int n = this.emp(4841);
        if (qsz.elf(n) && this.fbt(n) && sFPveMasteryConfig.isMasteryAvailable(n)) {
            return n;
        }
        int n2 = 0;
        int n3 = -1;
        for (int i = 1; i <= 7; ++i) {
            int n4;
            if (!this.fbt(i) || !sFPveMasteryConfig.isMasteryAvailable(i) || (n4 = this.emp(qsz.elg(i))) <= n3) continue;
            n2 = i;
            n3 = n4;
        }
        return n2;
    }

    public boolean xdm() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return false;
        }
        if (this.aag(sFPveMasteryConfig) < 0) {
            return false;
        }
        int n = this.emp(4103);
        int n2 = this.emp(qsz.elh(n));
        return this.aac(sFPveMasteryConfig, n, n2);
    }

    private int aag(SFPveMasteryConfig sFPveMasteryConfig) {
        int n;
        int n2 = this.emp(4103);
        if (!qsz.elf(n2) || !this.fbt(n2)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_GATE_NO_MASTERY"));
            return -1;
        }
        int n3 = this.emp(qsz.elh(n2));
        if (n3 >= 5) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ORB_ALREADY_MAX_TIER", new nlg[]{new nmc(qsz.elj(n2))}));
            return -1;
        }
        int n4 = sFPveMasteryConfig.getLevelForMp(this.emp(qsz.elg(n2)));
        if (n4 < (n = n3 * 10)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ORB_LEVEL_TOO_LOW", new nlg[]{new nmc(qsz.elj(n2)), new nly(String.valueOf(n)), new nly(String.valueOf(n4))}));
            return -1;
        }
        return n3;
    }

    private boolean aac(SFPveMasteryConfig sFPveMasteryConfig, int n, int n2) {
        this.clt("before Trial " + qsz.fao(n2));
        int[] nArray = sFPveMasteryConfig.getGateCost(n2);
        if (nArray == null) {
            nhv.aav(5, "SFPveMasteryManager", "tryBreakGate() no gate cost configured for tier " + n2);
            return false;
        }
        int n3 = nArray[0];
        int n4 = nArray[1];
        int n5 = nArray[2];
        cec cec2 = this.xdq();
        if (cec2 == null) {
            return false;
        }
        int n6 = cec2.eyq(SFResourceConstants.conk);
        int n7 = cec2.eyq(SFResourceConstants.conl);
        int n8 = this.emp(4112);
        if (n6 < n3 || n7 < n4 || n8 < n5) {
            if (n8 < n5) {
                nhv.aav(5, "SFPveMasteryManager", "tryBreakGate() GateCosts asks " + n5 + " essence for tier " + n2 + ", and Trials cost orbs only - set the essence field to 0 (" + this.cicg.awb() + " holds " + n8 + ")");
            }
            if (n4 == 0) {
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_GATE_CANNOT_AFFORD_NO_ANCIENT", new nlg[]{new nly(String.valueOf(n6)), new nly(String.valueOf(n3))}));
                return false;
            }
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_GATE_CANNOT_AFFORD", new nlg[]{new nly(String.valueOf(n6)), new nly(String.valueOf(n3)), new nly(String.valueOf(n7)), new nly(String.valueOf(n4))}));
            return false;
        }
        if (!cec2.aad(new int[]{SFResourceConstants.conk, SFResourceConstants.conl}, new int[]{n3, n4})) {
            nhv.aav(5, "SFPveMasteryManager", "tryBreakGate() could not spend the orbs for " + this.cicg.awb() + " after they passed the count check.");
            return false;
        }
        if (n5 > 0) {
            this.als(4112, n8 - n5);
        }
        this.als(qsz.elh(n), n2 + 1);
        nhv.aav(2, "SFPveMasteryManager", "tryBreakGate() " + this.cicg.awb() + " opened " + qsz.eli(n) + " tier " + (n2 + 1) + " for " + n3 + " orbs, " + n4 + " ancient orbs and " + n5 + " essence");
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ORB_CONSUMED", new nlg[]{new nmc(qsz.elj(n)), new nly(String.valueOf(n2 + 1)), new nly(String.valueOf((n2 + 1) * 10))}));
        return true;
    }

    private void clt(String string) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return;
        }
        if (nju.cjmg && !nju.cjvd) {
            return;
        }
        this.aaa(sFPveMasteryConfig, string);
        this.aab(sFPveMasteryConfig, string);
    }

    private int[] xdn() {
        int[] nArray = new int[8];
        for (int i = 1; i <= 7; ++i) {
            nArray[i] = this.emp(qsz.elh(i));
        }
        return nArray;
    }

    private void aaa(SFPveMasteryConfig sFPveMasteryConfig, String string) {
        int n;
        int[] nArray = sFPveMasteryConfig.getTrialEssenceRefund();
        if (nArray.length == 0) {
            return;
        }
        int n2 = 1;
        if (this.emp(4844) >= n2) {
            return;
        }
        int[] nArray2 = this.xdn();
        long l = rmv.aae(nArray2, nArray);
        int n3 = n = this.emp(4112);
        if (l > 0L) {
            n3 = (int)Math.min(Integer.MAX_VALUE, (long)n + l);
            this.als(4112, n3);
        }
        this.als(4844, n2);
        nhv.aav(3, "SFPveMasteryManager", "creditTrialEssenceRefundOnce() " + this.cicg.awb() + " " + String.valueOf(this.cicg.getGUID()) + " (" + string + ") tiers " + Arrays.toString(nArray2) + ": " + l + " essence refunded, pool " + n + " -> " + n3 + ", marked v" + n2);
        if (l > 0L) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TRIAL_ESSENCE_REFUND", new nlg[]{new nly(String.valueOf(l))}));
        }
    }

    private void aab(SFPveMasteryConfig sFPveMasteryConfig, String string) {
        int[] nArray = sFPveMasteryConfig.getMasteryGoldRefund();
        if (nArray == null) {
            return;
        }
        int n = 1;
        if (this.emp(4845) >= n) {
            return;
        }
        int[] nArray2 = this.xdn();
        int n2 = this.emp(4841);
        long l = rmv.aaa(nArray2, n2, nArray);
        Object object = "no wallet";
        if (l > 0L) {
            boolean bl;
            if (rej.abd(nju.cjmg, nju.cyjy)) {
                nhv.aav(3, "SFPveMasteryManager", "creditMasteryGoldRefundOnce() " + this.cicg.awb() + " (" + string + ") is owed " + l + " gold on an instance that keeps no gold - left for the home cluster");
                return;
            }
            cff cff2 = this.cicg.azy();
            if (cff2 == null) {
                nhv.aav(3, "SFPveMasteryManager", "creditMasteryGoldRefundOnce() " + this.cicg.awb() + " (" + string + ") is owed " + l + " gold and has no wallet yet - left for the next try");
                return;
            }
            BigDecimal bigDecimal = cff2.ftr();
            BigDecimal bigDecimal2 = bigDecimal.add(BigDecimal.valueOf(l));
            cff2.aaj(BigDecimal.valueOf(l));
            String string2 = this.cicg.axp().adm(4096);
            try {
                bl = string2 != null && new BigDecimal(string2.trim()).compareTo(bigDecimal2) == 0;
            }
            catch (NumberFormatException numberFormatException) {
                bl = false;
            }
            if (cff2.ftr().compareTo(bigDecimal2) != 0 || !bl) {
                nhv.aav(5, "SFPveMasteryManager", "creditMasteryGoldRefundOnce() " + this.cicg.awb() + " (" + string + ") credited " + l + " gold but the wallet reads " + String.valueOf(cff2.ftr()) + " and the saved currency " + string2 + " - marked anyway, never paid twice");
            }
            object = String.valueOf(bigDecimal) + " -> " + String.valueOf(bigDecimal2);
        }
        this.als(4845, n);
        nhv.aav(3, "SFPveMasteryManager", "creditMasteryGoldRefundOnce() " + this.cicg.awb() + " " + String.valueOf(this.cicg.getGUID()) + " (" + string + ") tiers " + Arrays.toString(nArray2) + ", path " + n2 + ": " + l + " gold refunded, wallet " + (String)(l > 0L ? object : "unchanged") + ", marked v" + n);
        if (l > 0L) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_GOLD_REFUND", new nlg[]{new nly(String.valueOf(l))}));
        }
    }

    public static int aoe(int n, int n2) {
        return n * 10 + n2;
    }

    public boolean xdo() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return false;
        }
        int n = this.aag(sFPveMasteryConfig);
        if (n < 0) {
            return false;
        }
        int n2 = this.emp(4103);
        int n3 = qta.aoe(n2, n);
        if (this.emp(4837) == n3) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TRIAL_ALREADY_ACCEPTED", new nlg[]{new nmc(qsz.elj(n2)), new nly(qsz.fao(n))}));
            return false;
        }
        this.als(4837, n3);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TRIAL_ACCEPTED", new nlg[]{new nmc(qsz.elj(n2)), new nly(qsz.fao(n))}));
        return true;
    }

    public boolean xdp() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return false;
        }
        int n = this.aag(sFPveMasteryConfig);
        if (n < 0) {
            return false;
        }
        int n2 = this.emp(4103);
        if (this.emp(4837) != qta.aoe(n2, n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TRIAL_NOT_ACCEPTED", new nlg[]{new nmc(qsz.elj(n2)), new nly(qsz.fao(n))}));
            return false;
        }
        if (!this.aac(sFPveMasteryConfig, n2, n)) {
            return false;
        }
        this.als(4837, 0);
        return true;
    }

    private cec xdq() {
        if (this.cicg.axi() == null || this.cicg.axi().hag() == null) {
            return null;
        }
        cdb cdb2 = this.cicg.axi().hag().fgb();
        if (!(cdb2 instanceof cec)) {
            return null;
        }
        return (cec)cdb2;
    }

    private boolean aaa(SFPveMasteryConfig sFPveMasteryConfig, int n, String string) {
        boolean bl = sFPveMasteryConfig != null && sFPveMasteryConfig.isSystemEnabled();
        boolean bl2 = this.cicg.axp() != null;
        boolean bl3 = qsz.elf(n);
        if (bl && bl2 && bl3) {
            return true;
        }
        nhv.aav(5, "SFPveMasteryManager", string + "() refused swap to " + n + " for " + this.cicg.awb() + ": config=" + (sFPveMasteryConfig != null) + " enabled=" + bl + " attributes=" + bl2 + " validIndex=" + bl3);
        if (!bl || !bl2) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_SYSTEM_DISABLED"));
        }
        return false;
    }

    public boolean etv(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (!this.aaa(sFPveMasteryConfig, n, "canBeginMasterySwap")) {
            return false;
        }
        if (!sFPveMasteryConfig.isMasteryAvailable(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NOT_IN_BUILD", new nlg[]{new nmc(qsz.elj(n))}));
            return false;
        }
        if (!this.fbt(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NOT_LEARNED", new nlg[]{new nmc(qsz.elj(n))}));
            return false;
        }
        if (this.emp(4103) == n) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_SWAP_ALREADY_ACTIVE", new nlg[]{new nmc(qsz.elj(n))}));
            return false;
        }
        if (this.aac(sFPveMasteryConfig)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_SWAP_IN_PVP"));
            return false;
        }
        int n2 = this.aab(sFPveMasteryConfig);
        if (n2 > 0) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_SWAP_COOLDOWN", new nlg[]{new nly(this.emn(n2))}));
            return false;
        }
        return true;
    }

    public int aab(SFPveMasteryConfig sFPveMasteryConfig) {
        int n;
        if (sFPveMasteryConfig == null || this.emp(4103) == 0) {
            return 0;
        }
        int n2 = this.emp(4113);
        if (n2 <= 0) {
            return 0;
        }
        int n3 = (int)(System.currentTimeMillis() / 1000L);
        if (n2 > n3) {
            nhv.aav(5, "SFPveMasteryManager", "getSwapCooldownRemaining() " + this.cicg.awb() + "'s last swap is stamped " + (n2 - n3) + "s in the future - repaired to now");
            this.als(4113, n3);
            this.ely(4113);
            n2 = n3;
        }
        return (n = n2 + (int)(sFPveMasteryConfig.getSwapCooldownHours() * 3600.0f) - n3) > 0 ? n : 0;
    }

    public boolean etw(int n) {
        if (!this.etv(n)) {
            return false;
        }
        if (SFSkillConstants.clzl <= 0) {
            nhv.aav(5, "SFPveMasteryManager", "beginMasterySwap() s_Mastery Swap is not in the skilltree - the swap cast cannot start");
            return false;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.hbg() == null) {
            nhv.aav(5, "SFPveMasteryManager", "beginMasterySwap() no character or skill manager for " + this.cicg.awb() + " - the swap cast cannot start");
            return false;
        }
        cux2.hbg().abq(SFSkillConstants.clzl, 1.0f);
        grh grh2 = (grh)this.cicg.getMessageDelegator().aap(4617, this.cicg.getGUID(), cux2.getGUID());
        grh2.SkillType = SFSkillConstants.clzl;
        grh2.hjo = 1;
        grh2.ConfigType = 16;
        grh2.xep = 1;
        grh2.xeq = n;
        this.cicg.getMessageDelegator().abd(grh2);
        return true;
    }

    public void bvu(boolean bl) {
        if (this.clza == 0) {
            return;
        }
        this.clza = 0;
        this.clzb = 0L;
        this.clzc = null;
        if (bl) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_SWAP_INTERRUPTED"));
        }
    }

    public boolean wiu() {
        return this.clza != 0;
    }

    private SFVector3 wiv() {
        cux cux2 = this.cicg.axi();
        return cux2 == null || cux2.gdz() == null ? null : cux2.gdz().gav();
    }

    private void adu(long l) {
        if (this.clza == 0) {
            return;
        }
        SFVector3 sFVector3 = this.wiv();
        if (this.clzc != null && sFVector3 != null && SFVector3.distance(this.clzc, sFVector3) > 0.75f) {
            this.bvu(true);
            return;
        }
        if (l < this.clzb) {
            return;
        }
        int n = this.clza;
        this.clza = 0;
        this.clzb = 0L;
        this.clzc = null;
        this.etx(n);
    }

    public boolean etx(int n) {
        int n2;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (!this.aaa(sFPveMasteryConfig, n, "commitMasterySwap")) {
            return false;
        }
        if (!this.etv(n)) {
            nhv.aav(3, "SFPveMasteryManager", "commitMasterySwap() " + this.cicg.awb() + "'s swap to " + qsz.eli(n) + " refused at the landing, nothing stamped: learned=" + this.fbt(n) + " available=" + sFPveMasteryConfig.isMasteryAvailable(n) + " pvpMarked=" + this.aac(sFPveMasteryConfig) + " active=" + this.emp(4103) + " cooldownLeft=" + this.aab(sFPveMasteryConfig) + "s");
            return false;
        }
        if (!sFPveMasteryConfig.isMasteryAvailable(n)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NOT_IN_BUILD", new nlg[]{new nmc(qsz.elj(n))}));
            return false;
        }
        int n3 = this.emp(4103);
        if (n3 == n) {
            this.aac(n, sFPveMasteryConfig);
            return false;
        }
        int n4 = (int)(System.currentTimeMillis() / 1000L);
        if (n3 != 0) {
            n2 = this.aab(sFPveMasteryConfig);
            if (n2 > 0) {
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_SWAP_COOLDOWN", new nlg[]{new nly(this.emn(n2))}));
                return false;
            }
            this.als(4113, n4);
        }
        n2 = this.emp(4103);
        this.als(4103, n);
        this.vjm();
        this.vkr();
        this.aoh(n2, n);
        this.acm(0, "se_pe_mastery_swap_done_" + qta.eue(n));
        nhv.aav(2, "SFPveMasteryManager", "commitMasterySwap() " + this.cicg.awb() + " activated " + qsz.eli(n) + " mastery");
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ACTIVATED", new nlg[]{new nmc(qsz.elj(n))}));
        return true;
    }

    private void aac(int n, SFPveMasteryConfig sFPveMasteryConfig) {
        int n2 = this.emp(qsz.elg(n));
        int n3 = sFPveMasteryConfig.getLevelForMp(n2);
        int n4 = Math.max(1, this.emp(qsz.elh(n)));
        int n5 = Math.min(n4 * 10, 50);
        int n6 = this.emp(4112);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_STATUS_HEADER", new nlg[]{new nmc(qsz.elj(n))}));
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_STATUS_LEVEL", new nlg[]{new nly(String.valueOf(n3)), new nly(String.valueOf(n5)), new nly(String.valueOf(n4)), new nly(String.valueOf(5)), new nly(this.aac(n, n2, n3, sFPveMasteryConfig))}));
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_STATUS_ESSENCE", new nlg[]{new nly(String.valueOf(n6)), new nly(String.valueOf(sFPveMasteryConfig.getEssencePoolCap()))}));
        for (int i = 1; i <= 7; ++i) {
            int n7;
            int n8;
            if (i == n || (n8 = sFPveMasteryConfig.getLevelForMp(n7 = this.emp(qsz.elg(i)))) <= 0) continue;
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_STATUS_INACTIVE", new nlg[]{new nmc(qsz.elj(i)), new nly(String.valueOf(n8))}));
        }
    }

    public void aaa(dit dit2, int n, dnq dnq2) {
        if (this.cick || dit2 == null || dnq2 == null) {
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return;
        }
        if (!SFResourceConstants.emt(dnq2.TargetResourceType)) {
            if (dnq2.Magnitude > 0.0f && SFGamelogicInfo.sby().adz(dnq2.TargetResourceType, SFResourceConstants.ucs) && SFGamelogicInfo.sbz().adz(dnq2.hjm, SFSkillConstants.wap) && (this.cicg.axi() == null || !this.cicg.axi().getGUID().equals(dnq2.TargetObjectGUID)) && !this.bsc(dnq2.TargetObjectGUID) && !this.etz(dnq2.TargetResourceType)) {
                this.cidv = 0;
            }
            return;
        }
        int n2 = this.emp(4103);
        if (!qsz.elf(n2)) {
            return;
        }
        int n3 = sFPveMasteryConfig.getLevelForMp(this.emp(qsz.elg(n2)));
        if (this.aac(sFPveMasteryConfig)) {
            return;
        }
        this.vkl();
        this.aaa(dit2, n, dnq2, n2, n3, sFPveMasteryConfig);
        if (n2 == 3) {
            this.aad(dnq2, n3, sFPveMasteryConfig);
        } else if (n2 == 2) {
            this.aae(dnq2, n3, sFPveMasteryConfig);
        } else if (n2 == 7) {
            this.aaa(dnq2, n3, sFPveMasteryConfig);
        }
    }

    private void aaa(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        if (dnq2.Magnitude <= 0.0f) {
            return;
        }
        if (!SFSkillConstants.emv(dnq2.hjm)) {
            return;
        }
        if (dnq2.hjo != 0 && dnq2.hjo == this.chyc) {
            return;
        }
        this.chyc = dnq2.hjo;
        if (SFSkillConstants.whr > 0 && dnq2.hjm == SFSkillConstants.whr) {
            this.aac(dnq2, n, sFPveMasteryConfig);
            this.aey(System.currentTimeMillis());
            return;
        }
        this.aab(dnq2, n, sFPveMasteryConfig);
    }

    private void aab(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        boolean bl;
        if (!qsz.ciam || n < qsz.ali(7, 0) || dnq2.TargetObjectGUID == null) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l - this.cjvj > (long)(this.xeb() * 1000.0f)) {
            this.cjvi = 0;
        }
        int n2 = this.fcf(n);
        this.cjvj = l;
        ++this.cjvi;
        this.ceg("cadence: hit " + this.cjvi + "/" + n2);
        if (n >= qsz.ali(7, 1)) {
            if (l - this.ciec > (long)(this.xeb() * 1000.0f)) {
                this.cieb = 0;
            }
            this.ciec = l;
            if (this.cieb < this.xea()) {
                ++this.cieb;
            }
            this.vjy();
        }
        boolean bl2 = bl = this.cjvi >= n2;
        if (this.cide != 0L && l < this.cide && SFResourceConstants.emt(dnq2.TargetResourceType)) {
            this.aaa(dnq2.njt, qsz.cimx, dnq2.TargetPosition);
            this.aab(dnq2.TargetObjectGUID, this.aaa(this.aaa(dnq2.Magnitude, bl, dnq2.njz, dnq2.hjm, dnq2.TargetResourceType, l), dnq2.hjo, bsb.mpm, dnq2.hjm), dnq2.TargetPosition);
        }
        if (!bl) {
            this.alr(this.cjvi, n2);
            return;
        }
        this.cjvi = 0;
        this.alr(0, this.fcf(n));
        this.aaa(dnq2, n, sFPveMasteryConfig, n2);
    }

    private float aaa(float f, boolean bl, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, int n, int n2, long l) {
        int n3;
        float f2 = f;
        if (bl) {
            f2 *= 1.0f + qsz.cias;
        }
        if ((n3 = this.cojz[7]) > 0) {
            f2 *= 1.0f + qsz.alm(7, n3);
        }
        if ((f2 = this.aaa(f2, n2, bsb.mpm, sFSkillConstants$HitLocationTypes, n)) <= 0.0f) {
            return 0.0f;
        }
        return f2 * qsz.cimr;
    }

    private void aaa(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig, int n2) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        float f = qsz.cias;
        float f2 = dnq2.TargetPosition == null ? 0.0f : this.alo(dnq2.TargetPosition);
        float f3 = dnq2.Magnitude * f;
        this.aaa(dnq2.njt, qsz.ciao, dnq2.TargetPosition);
        this.ceg("cadence crit: +" + Math.round(f * 100.0f) + "% folded into the arrow on every " + n2 + "th hit (about " + Math.round(f3) + "), " + Math.round(f2) + "m out");
        if (sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] BULLSEYE - +" + Math.round(f * 100.0f) + "% on hit " + n2 + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
    }

    private int aaj(dnq dnq2) {
        if (dnq2.gsl <= 0) {
            return -1;
        }
        Object v = SFGamelogicInfo.sci().get(new Integer(dnq2.gsl));
        if (!(v instanceof cku)) {
            return -1;
        }
        String string = ((cku)v).ghs();
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < cieq.length; ++i) {
            if (!cieq[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    private void alr(int n, int n2) {
        if (!qsz.cian) {
            return;
        }
        this.abp(7520, n < 0 ? 0.0f : (float)n);
        this.abp(7536, n2 < 0 ? 0.0f : (float)n2);
    }

    private void cee(String string) {
        if (this.cieb > 0) {
            this.cieb = 0;
            this.vjy();
        }
        if (this.cjvi <= 0) {
            return;
        }
        this.cjvi = 0;
        this.alr(0, 0);
        this.ceg("cadence: streak broken - " + string);
    }

    private void aey(long l) {
        if (this.cieb > 0) {
            this.ciec = l;
            this.vjy();
        }
        if (this.cjvi > 0) {
            this.cjvj = l;
        }
    }

    private void adg(long l) {
        long l2 = (long)(this.xeb() * 1000.0f);
        if (this.cieb > 0 && l - this.ciec > l2) {
            this.cieb = 0;
            this.vjy();
        }
        if (this.cjvi <= 0 || l - this.cjvj <= l2) {
            return;
        }
        this.cjvi = 0;
        this.alr(0, 0);
        this.ceg("cadence: streak lapsed");
    }

    private boolean aaa(SFGUID sFGUID, long l, int n) {
        if (sFGUID == null) {
            return false;
        }
        int n2 = 0;
        if (l - this.cjvj <= (long)(this.xeb() * 1000.0f)) {
            n2 = this.cjvi;
        }
        return n2 + 1 >= n;
    }

    private int emd(int n) {
        return qsz.fax(this.aby(7, 0, n));
    }

    private static String bcv(float f) {
        float f2 = (float)Math.round(f * 1000.0f) / 10.0f;
        return f2 == (float)Math.round(f2) ? String.valueOf((int)f2) : String.valueOf(f2);
    }

    private float adh(long l) {
        if (this.cieb <= 0) {
            return 0.0f;
        }
        if (l - this.ciec > (long)(this.xeb() * 1000.0f)) {
            return 0.0f;
        }
        int n = this.vjs();
        if (n < qsz.ali(7, 1)) {
            return 0.0f;
        }
        int n2 = qsz.abl(7, 1, this.aby(7, 1, n));
        float f = qsz.cibb[n2];
        return f * Math.min(1.0f, (float)this.cieb / (float)this.xea());
    }

    private int vjs() {
        return this.emp(4103) == 7 ? this.elv(7) : 0;
    }

    private void aac(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        if (n < qsz.ali(7, 3)) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null || dnq2.TargetObjectGUID == null) {
            return;
        }
        int n2 = this.aaj(dnq2);
        String string = n2 < 0 ? qsz.cibj : cies[n2];
        int n3 = n2 < 0 ? 6416 : cier[n2];
        int n4 = SFGamelogicInfo.sbv().arm(string);
        if (n4 <= 0) {
            this.ceg("breach: effect '" + string + "' missing from the effect tree");
            return;
        }
        int n5 = qsz.abl(7, 3, this.aby(7, 3, n));
        float f = this.fcg(n5);
        float f2 = this.aay(cux2);
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(f2);
        azz2.aou(qsz.cibi);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(n3);
        azz2.aoz(n4);
        azz2.ack(-f);
        azz2.acm(-f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(dnq2.hjm);
        this.aab(dnq2.TargetObjectGUID, azz2, dnq2.TargetPosition);
        this.aaa(dnq2.njt, qsz.cibk, dnq2.TargetPosition);
        this.bst(dnq2.TargetObjectGUID);
        SFGUID sFGUID = this.aaa(dnq2.njt, qta.emf(dnq2.TargetResourceType), dnq2.TargetPosition);
        if (sFGUID != null) {
            rab rab2 = new rab();
            rab2.bwwn = sFGUID;
            rab2.ckoo = System.currentTimeMillis() + (long)(f2 * 1000.0f);
            this.ckob.put(dnq2.TargetObjectGUID, rab2);
        }
        this.ceg("breach: -" + f + " " + string + " for " + f2 + "s on mesh " + String.valueOf(dnq2.njt));
        if (sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] Breach - " + string + " -" + Math.round(f) + " for " + Math.round(f2) + "s.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
    }

    private float aay(cux cux2) {
        float f = qsz.cibh;
        if (cux2 == null || cux2.had() == null || SFSkillConstants.whr <= 0) {
            return f;
        }
        dhf dhf2 = cux2.had().bzj(SFSkillConstants.whr);
        if (dhf2 == null) {
            return f;
        }
        float f2 = dhf2.bwk(2);
        if (f2 <= 0.0f) {
            return f;
        }
        return f2 * qsz.cibg;
    }

    private void aab(SFGUID sFGUID, azz azz2, SFVector3 sFVector3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null || sFGUID == null || azz2 == null) {
            return;
        }
        gdc gdc2 = (gdc)cux2.getMessageDelegator().aap(1041, cux2.getGUID(), sFGUID);
        gdc2.aiur = azz2;
        gdc2.SourcePosition = sFVector3;
        cux2.getMessageDelegator().abd(gdc2);
    }

    private float alm(SFVector3 sFVector3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return 0.0f;
        }
        SFVector3 sFVector32 = cux2.gdz().gav();
        return (float)Math.atan2(sFVector32.x - sFVector3.x, sFVector32.z - sFVector3.z);
    }

    private static String aaa(cku cku2) {
        int n = cku2.ghq();
        if (n <= 0) {
            return null;
        }
        return qsz.cgb(SFSpecialEffectConstants.cch(n));
    }

    private void aaf(String string, SFVector3 sFVector3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || sFVector3 == null || string == null || cux2.getMessageDelegator() == null) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            this.ceg("effect '" + string + "' missing");
            return;
        }
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        if (cux2.gdz() == null || cux2.gdz().gav() == null || cux2.gdz().getGUID() == null) {
            return;
        }
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = net.bpgj;
        gsk2.TargetResourceType = SFResourceConstants.ulj;
        gsk2.TargetPosition = sFVector3;
        int n2 = 32;
        n2 |= 1;
        gsk2.SourceObjectGUID = cux2.gdz().getGUID();
        n2 |= 2;
        gsk2.SourcePosition = new SFVector3(cux2.gdz().gav());
        float f = Math.max(0.65f, Math.min(1.0f, (float)this.elv(3) / 100.0f));
        gsk2.abu(f);
        gsk2.setPowerRadius(0.0f);
        gsk2.ctm(n2 |= 0x10);
        cux2.getMessageDelegator().abd(gsk2);
        this.cge("aegis: authored impact '" + string + "' power " + f + " at " + String.valueOf(sFVector3) + " (engine-only target, source " + String.valueOf(gsk2.SourceObjectGUID) + ")");
    }

    private void aag(String string, SFVector3 sFVector3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || sFVector3 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            this.ceg("effect '" + string + "' missing");
            return;
        }
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n;
        gsk2.TargetPosition = sFVector3;
        float f = Math.max(0.1f, Math.min(1.0f, (float)this.elv(3) / 100.0f));
        gsk2.ctm(gsk2.lni() | 0x10);
        gsk2.abu(f);
        gsk2.setPowerRadius(0.0f);
        cux2.getMessageDelegator().abd(gsk2);
        this.cge("aegis: positional fx '" + string + "' power " + f + " at " + String.valueOf(sFVector3));
    }

    private SFGUID aaa(SFGUID sFGUID, String string, SFVector3 sFVector3) {
        return this.aaa(sFGUID, string, sFVector3, 0.0f);
    }

    private SFGUID aaa(SFGUID sFGUID, String string, SFVector3 sFVector3, float f) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || sFVector3 == null || sFGUID == null) {
            return null;
        }
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            this.ceg("effect '" + string + "' missing");
            return null;
        }
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = cux2.getMessageDelegator().azx(net.bpfx);
        gsk2.TargetObjectGUID = sFGUID;
        gsk2.TargetPosition = sFVector3;
        if (cux2.gdz() != null && sFGUID.equals(cux2.gdz().getGUID())) {
            gsk2.PowerRadius = qta.ety(cux2.getResourceType());
            gsk2.ajtk |= 0x40;
        }
        if (f > 0.0f) {
            gsk2.ajtk |= 8;
            gsk2.Duration = f;
        }
        cux2.getMessageDelegator().abd(gsk2);
        return gsk2.hjp;
    }

    private void bst(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        rab rab2 = (rab)this.ckob.remove(sFGUID);
        if (rab2 == null || rab2.bwwn == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        gsm gsm2 = (gsm)cux2.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = rab2.bwwn;
        cux2.getMessageDelegator().abd(gsm2);
    }

    private void bqz(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        rco rco2 = (rco)this.cliw.remove(sFGUID);
        if (rco2 == null || rco2.bwwn == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        gsm gsm2 = (gsm)cux2.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = rco2.bwwn;
        cux2.getMessageDelegator().abd(gsm2);
    }

    /*
     * WARNING - void declaration
     */
    private void wfq() {
        void var5_6;
        Object object;
        long l;
        if (!this.clix.isEmpty()) {
            l = System.currentTimeMillis();
            object = this.clix.values().iterator();
            while (object.hasNext()) {
                Long l2 = (Long)object.next();
                if (l2 != null && l2 > l) continue;
                object.remove();
            }
        }
        if (this.cliw.isEmpty()) {
            return;
        }
        l = System.currentTimeMillis();
        object = new ArrayList();
        for (Map.Entry entry : this.cliw.entrySet()) {
            rco n = (rco)entry.getValue();
            if (n == null || l < n.ckoo) continue;
            ((ArrayList)object).add(entry.getKey());
        }
        boolean i = false;
        int n = ((ArrayList)object).size();
        while (var5_6 < n) {
            this.bqz((SFGUID)((ArrayList)object).get((int)var5_6));
            ++var5_6;
        }
    }

    public void wfr() {
        if (this.cliw.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.cliw.keySet());
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            this.bqz((SFGUID)arrayList.get(i));
        }
    }

    private void wak() {
        if (this.ckob.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.ckob.entrySet()) {
            if (((rab)entry.getValue()).ckoo > l) continue;
            arrayList.add(entry.getKey());
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            this.bst((SFGUID)arrayList.get(i));
        }
    }

    public void wal() {
        if (this.ckob.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.ckob.keySet());
        for (int i = 0; i < arrayList.size(); ++i) {
            this.bst((SFGUID)arrayList.get(i));
        }
    }

    public void wam() {
        this.xew();
        this.bvu(false);
        this.wal();
        this.wfr();
        this.wjm();
        this.wat();
        this.xdh();
        this.xdd();
        if (this.cidl) {
            this.fco(this.emp(4103));
        }
        this.bty(true);
        this.xeo();
        this.wjh();
        this.wjp();
        this.cied.clear();
        this.clix.clear();
        this.cokp = 0L;
    }

    private static String era(int n) {
        float f = qta.emg(n);
        if (f <= 0.0f) {
            return qsz.ckns;
        }
        if (f < qsz.cknt) {
            return qsz.ckns + "_small";
        }
        if (f > qsz.cknu) {
            return qsz.ckns + "_large";
        }
        return qsz.ckns;
    }

    private static String fbw(int n) {
        String string;
        if (n <= 0) {
            return "se_pe_mastery_ward_ready";
        }
        String string2 = string = SFGamelogicInfo.sby() == null ? null : SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return "se_pe_mastery_ward_ready";
        }
        if (string.startsWith("r_")) {
            string = string.substring(2);
        }
        StringBuffer stringBuffer = new StringBuffer("se_pe_mastery_aegis_");
        boolean bl = true;
        for (int i = 0; i < string.length(); ++i) {
            char c = Character.toLowerCase(string.charAt(i));
            if (c >= 'a' && c <= 'z' || c >= '0' && c <= '9') {
                stringBuffer.append(c);
                bl = false;
                continue;
            }
            if (bl) continue;
            stringBuffer.append('_');
            bl = true;
        }
        String string3 = stringBuffer.toString();
        if (string3.endsWith("_")) {
            string3 = string3.substring(0, string3.length() - 1);
        }
        return SFSpecialEffectConstants.ago(string3) > 0 ? string3 : "se_pe_mastery_ward_ready";
    }

    private static String fbx(int n) {
        String string;
        String string2 = qta.fbw(n);
        if (string2.startsWith("se_pe_mastery_aegis_") && SFSpecialEffectConstants.ago(string = "se_pe_mastery_aegis_catch_" + string2.substring("se_pe_mastery_aegis_".length())) > 0) {
            return string;
        }
        return "se_pe_mastery_aegis_catch";
    }

    private static String emf(int n) {
        float f = qta.emg(n);
        if (f <= 0.0f) {
            return qsz.cibn;
        }
        if (f < qsz.cibo) {
            return qsz.cibn + "_small";
        }
        if (f > qsz.cibp) {
            return qsz.cibn + "_large";
        }
        return qsz.cibn;
    }

    private static float emg(int n) {
        return qta.emi(n)[0];
    }

    private static float emh(int n) {
        return qta.emi(n)[1];
    }

    public static float ety(int n) {
        float f = qta.emi(n)[1];
        if (f <= 0.0f) {
            return 1.0f;
        }
        float f2 = f / 1.28f;
        if (f2 < 0.5f) {
            return 0.5f;
        }
        if (f2 > 2.5f) {
            return 2.5f;
        }
        return f2;
    }

    private static float[] emi(int n) {
        String string = SFResourceConstants.bsc(n);
        if (string == null) {
            return qta.vjx();
        }
        float[] fArray = (float[])ciet.get(string);
        if (fArray != null) {
            return fArray;
        }
        float[] fArray2 = qta.cef(string);
        ciet.put(string, fArray2);
        nhv.aav(3, "SFPveMasteryManager", "monster size: measured " + string + " height=" + String.format("%.2f", new Float(fArray2[0])) + " halfWidth=" + String.format("%.2f", new Float(fArray2[1])) + (fArray2[0] == qsz.chyb ? " (DEFAULT - mesh could not be read)" : ""));
        return fArray2;
    }

    private static float[] vjx() {
        float f = qsz.chyb;
        return new float[]{f, f * 0.5f};
    }

    private static float[] cef(String string) {
        Document document;
        Object object = string.replace('\\', '/');
        if (!((String)object).startsWith("animations/")) {
            object = "animations/" + (String)object;
        }
        if ((document = lrq.bfx("xml/" + (String)object)) == null) {
            return qta.vjx();
        }
        NodeList nodeList = document.getElementsByTagName("BoundingBox");
        if (nodeList.getLength() <= 0) {
            return qta.vjx();
        }
        Element element = (Element)nodeList.item(0);
        float f = qta.aab(element, "Y");
        float f2 = Math.max(qta.aab(element, "X"), qta.aab(element, "Z")) * 0.5f;
        if (f <= 0.1f || f2 <= 0.05f) {
            return qta.vjx();
        }
        return new float[]{f, f2};
    }

    private static float aab(Element element, String string) {
        return qta.aaa(element, "Max", string) - qta.aaa(element, "Min", string);
    }

    private static float aaa(Element element, String string, String string2) {
        NodeList nodeList = element.getElementsByTagName(string);
        if (nodeList.getLength() <= 0) {
            return 0.0f;
        }
        NodeList nodeList2 = ((Element)nodeList.item(0)).getElementsByTagName("SFVector3");
        if (nodeList2.getLength() <= 0) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(((Element)nodeList2.item(0)).getAttribute(string2));
        }
        catch (NumberFormatException numberFormatException) {
            return 0.0f;
        }
    }

    private void adj(long l) {
        if (this.cide == 0L || l < this.cide) {
            return;
        }
        this.cide = 0L;
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_QUICKDRAW_SPENT"));
        this.vjy();
        this.vkb();
    }

    private void vjy() {
        long l = System.currentTimeMillis();
        float f = this.adh(l);
        this.abp(7488, f);
        int n = this.adh(l) > 0.0f ? this.cieb : 0;
        this.abp(7568, n);
        this.adk(l);
    }

    private void aaa(cux cux2, long l) {
        float f = qsz.eky(this.aby(7, 4, this.vjs()));
        this.cide = l + (long)(f * 1000.0f);
        if (this.vjs() >= qsz.ali(7, 1)) {
            this.cieb = this.xea();
            this.ciec = l;
        }
        this.vjy();
        this.aac(cux2, f);
        this.acm(0, qsz.chzm);
        this.acm(0, qsz.chzn);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_QUICKDRAW_ACTIVE", new nlg[]{new nly(String.valueOf(Math.round(qsz.cimr * 100.0f))), new nly(String.valueOf(Math.round(f)))}));
    }

    private void vjz() {
        if (this.cide == 0L) {
            return;
        }
        this.cide = 0L;
        this.vjy();
        this.vkb();
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_QUICKDRAW_CANCELLED"));
    }

    private void aac(cux cux2, float f) {
        if (cux2 == null || cux2.gvz() == null) {
            return;
        }
        int n = SFGamelogicInfo.sbv().arm(qsz.chzk);
        if (n <= 0) {
            this.ceg("buff effect '" + qsz.chzk + "' is not in the effecttree - run scripts/apply_deadeye_haste_buff.py");
            return;
        }
        this.vkb();
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(f);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(1);
        cux2.gvz().aaa((azx)azz2);
        this.cidb = azz2.cik();
    }

    private void adk(long l) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gvz() == null) {
            return;
        }
        if (this.adh(l) <= 0.0f) {
            this.vka();
            return;
        }
        if (this.cidc != null && this.cidd == this.ciec) {
            return;
        }
        int n = SFGamelogicInfo.sbv().arm(qsz.chzl);
        if (n <= 0) {
            this.ceg("buff effect '" + qsz.chzl + "' is not in the effecttree - run scripts/apply_deadeye_second_nature_buff.py");
            return;
        }
        this.vka();
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(this.xeb());
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(Math.max(1, this.cieb));
        cux2.gvz().aaa((azx)azz2);
        this.cidc = azz2.cik();
        this.cidd = this.ciec;
    }

    private void aez(long l) {
        if (this.cidv > 0 && this.cidw != 0L && l - this.cidw > (long)(this.xdu() * 1000.0f)) {
            this.cidv = 0;
        }
        this.xdr();
    }

    private void xdr() {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gvz() == null) {
            return;
        }
        if (this.cidv <= 0) {
            this.xds();
            return;
        }
        if (this.cokc != null && this.cokd == this.cidv && this.coke == this.cidw) {
            return;
        }
        int n = SFGamelogicInfo.sbv().arm(qsz.cogu);
        if (n <= 0) {
            this.ceg("buff effect '" + qsz.cogu + "' is not in the effecttree");
            return;
        }
        this.xds();
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(this.xdu());
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(Math.max(1, this.cidv));
        cux2.gvz().aaa((azx)azz2);
        this.cokc = azz2.cik();
        this.cokd = this.cidv;
        this.coke = this.cidw;
    }

    private void xds() {
        cux cux2 = this.cicg.axi();
        if (cux2 != null && cux2.gvz() != null && this.cokc != null) {
            cux2.gvz().abh(this.cokc);
        }
        this.cokc = null;
        this.cokd = 0;
        this.coke = 0L;
    }

    private void vka() {
        cux cux2 = this.cicg.axi();
        if (cux2 != null && cux2.gvz() != null && this.cidc != null) {
            cux2.gvz().abh(this.cidc);
        }
        this.cidc = null;
        this.cidd = 0L;
    }

    private void vkb() {
        cux cux2 = this.cicg.axi();
        if (cux2 != null && cux2.gvz() != null && this.cidb != null) {
            cux2.gvz().abh(this.cidb);
        }
        this.cidb = null;
    }

    private void cge(String string) {
        nhv.aav(3, "SFPveMasteryManager", "taunt: " + string);
    }

    private void ceg(String string) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig != null && sFPveMasteryConfig.isDevKillFeedback()) {
            nhv.aav(3, "SFPveMasteryManager", "mastery: " + string);
        }
    }

    private void aab(ctn ctn2) {
        if (ctn2 == null || ctn2.gdz() == null) {
            return;
        }
        this.aaa(ctn2.gdz().getGUID(), "se_pe_mastery_taunt_mark", ctn2.gdz().gav());
    }

    public void abj(int n, SFGUID sFGUID) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || sFGUID != null && cux2.getGUID().equals(sFGUID)) {
            return;
        }
        if (this.bsc(sFGUID) || this.etz(n)) {
            return;
        }
        this.cidv = 0;
        if (this.cieb > 0) {
            this.cieb = 0;
            this.vjy();
        }
        if (this.cjvi > 0) {
            this.cjvi = 0;
            this.alr(0, this.fcf(this.vjs()));
        }
    }

    private boolean etz(int n) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || n <= 0) {
            return false;
        }
        return SFDarkfallAlignmentRules.aac(cux2.getResourceType(), n);
    }

    private boolean bsc(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.cicg.azj();
        cux cux2 = this.cicg.axi();
        if (sFGUID2 == null || sFGUID == null || cux2 == null || cux2.getMessageDelegator() == null || cux2.getMessageDelegator().kbw() == null) {
            return false;
        }
        SFObject sFObject = cux2.getMessageDelegator().kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof cux)) {
            return false;
        }
        aiq aiq2 = ((cux)sFObject).bes();
        return aiq2 != null && sFGUID2.equals(aiq2.azj());
    }

    public void aaf(SFVector3 sFVector3, int n) {
        this.cee("shot hit nothing");
    }

    public float aaa(SFGUID sFGUID, int n, SFVector3 sFVector3) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return 1.0f;
        }
        if (this.aac(sFPveMasteryConfig)) {
            return 1.0f;
        }
        if (!SFSkillConstants.emv(n)) {
            return 1.0f;
        }
        long l = System.currentTimeMillis();
        int n2 = this.emp(4103) == 7 ? this.elv(7) : 0;
        float f = 0.0f;
        if (n2 >= qsz.ali(7, 0) && qsz.ciam && this.aaa(sFGUID, l, this.fcf(n2))) {
            f += qsz.cias;
        }
        float f2 = 1.0f + f;
        int n3 = this.cojz[7];
        if (n3 > 0) {
            f2 *= 1.0f + qsz.alm(7, n3);
        }
        return f2;
    }

    private float alo(SFVector3 sFVector3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return 0.0f;
        }
        return SFVector3.distance(cux2.gdz().gav(), sFVector3);
    }

    private float fby(int n) {
        if (this.cicg == null || this.cicg.uvx() == null) {
            return 0.0f;
        }
        return this.cicg.uvx().fgl(n);
    }

    private float abq(float f, float f2, float f3) {
        if (f <= 0.0f) {
            return f;
        }
        if (f2 <= 0.0f) {
            return f;
        }
        float f4 = f - f2;
        float f5 = f * 0.7f;
        if (f4 < f5) {
            f4 = f5;
        }
        if (f4 < f3) {
            f4 = f3;
        }
        return Math.min(f4, f);
    }

    private float fbz(int n) {
        switch (n) {
            case 2: {
                return this.fby(15);
            }
            case 3: {
                return this.fby(20);
            }
            case 5: {
                return this.fby(24);
            }
            case 7: {
                return this.fby(29);
            }
            case 1: {
                return this.fby(62);
            }
        }
        return 0.0f;
    }

    private float fca(int n) {
        float f = this.fch(60);
        return qsz.faq(n) + Math.min(Math.max(0.0f, f), 0.25f);
    }

    private float fcb(int n) {
        float f = this.fch(61);
        return qsz.far(n) + Math.min(Math.max(0.0f, f), 0.1f);
    }

    private float aof(int n, int n2) {
        float f = qsz.alh(n, this.aby(n, 4, n2));
        return this.abq(f, this.fbz(n), 60.0f);
    }

    private float fcc(int n) {
        float f = qsz.cknk[n];
        return this.abq(f, this.fby(19), 5.0f);
    }

    private float xdt() {
        return Math.max(1.0f, 10.0f + this.fby(13));
    }

    private float xdu() {
        return Math.max(1.0f, 6.0f + this.fby(14));
    }

    private int xdv() {
        int n = 10;
        int n2 = Math.round(this.fby(16));
        return Math.max(4, n - Math.max(0, n2));
    }

    private int fcd(int n) {
        int n2 = qsz.epm(this.aby(2, 3, n));
        int n3 = Math.round(this.fby(17));
        return Math.max(1, n2 + Math.max(0, n3));
    }

    private float xdw() {
        return Math.max(0.0f, this.fby(18));
    }

    private float xdx() {
        return Math.max(0.0f, this.fby(22));
    }

    public float xdy() {
        float f = this.fby(21) / 100.0f;
        if (f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(0.75f, f);
    }

    private int fce(int n) {
        int n2 = qsz.ets(this.aby(5, 1, n));
        if (n2 <= 0) {
            return n2;
        }
        int n3 = Math.round(this.fby(23));
        int n4 = n2 + Math.max(0, n3);
        return Math.min(n4, qsz.clyf.length);
    }

    private float xdz() {
        return Math.max(0.0f, this.fby(25)) / 100.0f;
    }

    private int fcf(int n) {
        int n2 = this.emd(n);
        int n3 = Math.round(this.fby(26));
        return Math.max(4, n2 - Math.max(0, n3));
    }

    private int xea() {
        int n = qsz.cibc;
        int n2 = Math.round(this.fby(27));
        int n3 = n + Math.max(0, n2);
        if (n3 < 1) {
            n3 = 1;
        }
        return Math.min(n3, 15);
    }

    private float xeb() {
        return Math.max(1.0f, qsz.ciar + this.fby(28));
    }

    private float fcg(int n) {
        float f = qsz.cibf[n];
        return Math.max(0.0f, f + Math.max(0.0f, this.fby(30)));
    }

    private float fch(int n) {
        if (this.cicg == null || this.cicg.uvx() == null) {
            return 0.0f;
        }
        return this.cicg.uvx().fgl(n) / 100.0f;
    }

    public void bxe(boolean bl) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || sFPveMasteryConfig.getPvpSuppressionSeconds() <= 0.0f) {
            return;
        }
        long l = System.currentTimeMillis();
        if (!this.wiz()) {
            this.vkf();
            this.cokz = l;
            return;
        }
        this.cici = l;
        if (bl || l - this.cokz >= 5000L) {
            this.wiw();
            this.cokz = l;
        }
    }

    public void vkf() {
        this.bvu(true);
        boolean bl = !this.wiz();
        this.cici = System.currentTimeMillis();
        if (bl && this.cicg != null && this.cicg.uvx() != null) {
            this.cicg.uvx().bga(this.xed());
        }
        this.vkx();
        this.vjz();
        if (this.vki() > 0.0f) {
            this.abp(7328, 0.0f);
        }
        if (this.cidl) {
            this.xem();
        }
        this.bxg(false);
        this.cidv = 0;
        this.clys = 0L;
        this.wjm();
        if (this.cieb > 0) {
            this.cieb = 0;
            this.vjy();
        }
        if (this.cjvi > 0) {
            this.cjvi = 0;
            this.alr(0, 0);
        }
        this.xef();
        this.xdg();
        this.xde();
        this.wiw();
    }

    private void wiw() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        this.bfc(sFPveMasteryConfig == null ? 0.0f : sFPveMasteryConfig.getPvpSuppressionSeconds());
    }

    private void bfc(float f) {
        this.wiy();
        if (f <= 0.0f) {
            return;
        }
        this.clyq = this.abs(SFGamelogicInfo.sbv().arm("PvP Combat"), f);
    }

    private SFGUID abs(int n, float f) {
        return rew.aaa(this.cicg.axi(), n, f, this.cojp);
    }

    public int wix() {
        int n;
        int n2 = 0;
        String[][] stringArray = qsz.clxt;
        int n3 = 0;
        for (n = 0; n < stringArray.length; ++n) {
            n3 = Math.max(n3, stringArray[n].length);
        }
        for (n = 0; n < n3; ++n) {
            for (int i = 0; i < stringArray.length; ++i) {
                if (n >= stringArray[i].length) continue;
                int n4 = SFGamelogicInfo.sbv().arm(stringArray[i][n]);
                if (n4 <= 0) {
                    nhv.aav(5, "SFPveMasteryManager", "devApplyTestDebuffs() '" + stringArray[i][n] + "' is not an effect - nothing applied for it");
                    continue;
                }
                if (this.abs(n4, 900.0f) == null) continue;
                ++n2;
            }
        }
        return n2;
    }

    private void wiy() {
        rew.aac(this.cicg.axi(), this.clyq);
        this.clyq = null;
    }

    private boolean xec() {
        return rew.aab(this.cicg.axi(), this.clyq);
    }

    private void afa(long l) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || sFPveMasteryConfig.getPvpSuppressionSeconds() <= 0.0f) {
            return;
        }
        if (!this.aac(sFPveMasteryConfig)) {
            if (this.clyq != null && !this.xec()) {
                this.clyq = null;
            }
            return;
        }
        if (this.xec()) {
            return;
        }
        float f = sFPveMasteryConfig.getPvpSuppressionSeconds() - (float)(l - this.cici) / 1000.0f;
        if (f <= 0.0f) {
            return;
        }
        this.clyq = null;
        this.bfc(f);
    }

    public void eua(int n) {
        float f;
        this.vkf();
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        float f2 = f = sFPveMasteryConfig == null ? 0.0f : sFPveMasteryConfig.getPvpSuppressionSeconds();
        if (n <= 0 || f <= 0.0f || (float)n >= f) {
            return;
        }
        this.cici -= (long)((f - (float)n) * 1000.0f);
        this.bfc(n);
    }

    public float xed() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || sFPveMasteryConfig.getPvpSuppressionSeconds() <= 0.0f) {
            return 0.0f;
        }
        float f = sFPveMasteryConfig.getPvpSuppressionSeconds() - (float)(System.currentTimeMillis() - this.cici) / 1000.0f;
        return f > 0.0f ? f : 0.0f;
    }

    public boolean wiz() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        return sFPveMasteryConfig != null && this.aac(sFPveMasteryConfig);
    }

    private boolean aac(SFPveMasteryConfig sFPveMasteryConfig) {
        if (sFPveMasteryConfig.getPvpSuppressionSeconds() <= 0.0f) {
            return false;
        }
        return System.currentTimeMillis() - this.cici < (long)(sFPveMasteryConfig.getPvpSuppressionSeconds() * 1000.0f);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaa(dit dit2, int n, dnq dnq2, int n2, int n3, SFPveMasteryConfig sFPveMasteryConfig) {
        qsx[] qsxArray = sFPveMasteryConfig.getAlterations(n2);
        if (qsxArray.length == 0) {
            return;
        }
        long l = System.currentTimeMillis();
        for (int i = 0; i < qsxArray.length; ++i) {
            qsx qsx2 = qsxArray[i];
            if (!qsx2.ekn(n3)) continue;
            int n4 = this.aby(n2, qsx2.vjd(), n3);
            Integer n5 = n2 * 100 + i;
            Long l2 = (Long)this.cich.get(n5);
            float f = qsx2.eks(n4);
            if (l2 != null && l - l2 < (long)(f * 1000.0f)) continue;
            float f2 = qsx2.ekr(n4) * (1.0f + this.fch(10));
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            if (!niu.six().agu(f2)) continue;
            if (sFPveMasteryConfig.isDevKillFeedback() && qsx2.viz()) {
                this.cicg.aaa("[Mastery] " + qsx2.getName() + " rank " + qsx2.ekq(n4) + " fired", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            }
            if (!qsx2.viz()) {
                this.cich.put(n5, l);
                continue;
            }
            int n6 = qsx2.eko(dnq2.hjm);
            if (n6 <= 0) continue;
            this.cich.put(n5, l);
            this.cick = true;
            try {
                dit2.aaa(n6, qsx2.ekt(n4), 1.0f, false, n, dnq2);
                continue;
            }
            finally {
                this.cick = false;
            }
        }
    }

    private void aad(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        if (n < qsz.ali(3, 2)) {
            return;
        }
        if (!SFSkillConstants.erc(dnq2.hjm)) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null || dnq2.TargetObjectGUID == null) {
            return;
        }
        if (!this.aaz(cux2)) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l - this.coju < 8000L) {
            return;
        }
        this.coju = l;
        int n2 = qsz.abl(3, 2, this.aby(3, 2, n));
        int n3 = bsb.chxb > 0 ? bsb.chxb : bsb.mpw;
        float f = this.aaa(qsz.cknr[n2] * this.xek(), dnq2.TargetResourceType, n3, dnq2.njz, dnq2.hjm);
        if (f <= 0.0f) {
            this.cge("shield slam: stopped by armour on " + String.valueOf(dnq2.TargetObjectGUID));
            return;
        }
        this.aab(dnq2.TargetObjectGUID, this.aaa(f, dnq2.hjo, n3, dnq2.hjm), dnq2.TargetPosition);
        this.aaa(dnq2.njt, qta.era(dnq2.TargetResourceType), dnq2.TargetPosition);
        this.cge("shield slam: +" + f + " on " + String.valueOf(dnq2.TargetObjectGUID) + " (rank " + n2 + ", shield x" + this.xek() + ", effect type " + n3 + ")");
        if (sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] Shield Slam: +" + Math.round(f) + " bonus damage, threat x" + Math.round(SFAIConstants.chxa) + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
    }

    private void aae(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        doi doi2;
        if (dnq2.Magnitude <= 0.0f) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            return;
        }
        if (n >= qsz.ali(2, 0) && SFSkillConstants.bwu(dnq2.hjm) && dnq2.hjm != SFSkillConstants.whr && dnq2.hjm != SFSkillConstants.whs) {
            this.aaa(dnq2.TargetObjectGUID, dnq2.njt, dnq2.TargetResourceType, dnq2.TargetPosition, qsz.eng(n), dnq2.Magnitude);
        }
        boolean bl = (doi2 = cux2.haf()) != null && doi2.gdu > 0 && doi2.jbr() == SFInventoryConstants$WeaponTypes.KNIVES;
        long l = System.currentTimeMillis();
        if (this.cidy.size() > 128) {
            this.cidy.clear();
        }
        if (this.cidz.size() > 128) {
            this.cidz.clear();
        }
        if (bl && n >= qsz.ali(2, 2)) {
            if (this.cidw != 0L && l - this.cidw > (long)(this.xdu() * 1000.0f)) {
                this.cidv = 0;
            }
            if (dnq2.hjo != this.cidx) {
                this.cidx = dnq2.hjo;
                int n2 = qsz.abl(2, 2, this.aby(2, 2, n));
                int n3 = Math.round(qsz.chxo[n2] / 0.02f);
                if (this.cidv < n3) {
                    ++this.cidv;
                    if (this.cidv == n3 && sFPveMasteryConfig.isDevKillFeedback()) {
                        this.cicg.aaa("[Mastery] Momentum at full ramp (+" + Math.round(qsz.chxo[n2] * 100.0f) + "% melee damage).", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
                    }
                }
            }
            this.cidw = l;
            this.xdr();
        }
        if (bl && n >= qsz.ali(2, 1)) {
            this.aaf(dnq2, n, sFPveMasteryConfig);
        }
        if (bl && n >= qsz.ali(2, 3) && SFSkillConstants.bwn(dnq2.hjm)) {
            this.aag(dnq2, n, sFPveMasteryConfig);
        }
    }

    private void aaf(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        if (!this.aak(dnq2)) {
            return;
        }
        this.aah(dnq2, n, sFPveMasteryConfig);
    }

    private boolean aak(dnq dnq2) {
        if (dnq2.njz == SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK) {
            return true;
        }
        Long l = (Long)this.clix.get(dnq2.TargetObjectGUID);
        return l != null && System.currentTimeMillis() < l;
    }

    private void aah(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        if (this.cicg.axi() == null) {
            return;
        }
        qtc qtc2 = (qtc)this.cidz.get(dnq2.TargetObjectGUID);
        if (qtc2 == null) {
            qtc2 = new qtc();
            this.cidz.put(dnq2.TargetObjectGUID, qtc2);
        }
        qtc2.cjvo = dnq2.Magnitude;
        qtc2.cjvr = System.currentTimeMillis();
        qtc2.njt = dnq2.njt;
        qtc2.TargetResourceType = dnq2.TargetResourceType;
        if (dnq2.TargetPosition != null) {
            qtc2.cliy = new SFVector3(dnq2.TargetPosition);
        }
        qtc2.cjvp = Math.min(qtc2.cjvp + 1, 10);
        this.aaa(dnq2.TargetObjectGUID, qtc2, n, dnq2.hjo, dnq2.SourcePosition);
        if (qtc2.cjvp <= 1) {
            this.aaa(dnq2.njt, "se_pe_mastery_gore_open", dnq2.TargetPosition);
        }
        if (sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] Gore " + qtc2.cjvp + "/10", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
    }

    private void aaa(SFGUID sFGUID, float f, float f2, SFVector3 sFVector3) {
        if (f <= 0.0f) {
            return;
        }
        this.aaa(sFGUID, Math.max(1.0f, f - f2), 0, sFVector3);
    }

    private void vvd() {
        float f = 1.0f;
        if (this.aah(2, System.currentTimeMillis()) && this.emp(4103) == 2) {
            f = qsz.epn(this.fbl(2));
        }
        if (f > 1.0f) {
            this.aag(f * 0.5f, true);
            return;
        }
        if ((this.cjvg & 1) == 1) {
            this.aag(1.0f, false);
        }
    }

    private void aag(float f, boolean bl) {
        Object object;
        Object object22;
        if (this.cidz.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = (long)(this.xdt() * 1000.0f);
        int n = this.elv(2);
        cux cux2 = this.cicg.axi();
        SFVector3 sFVector3 = cux2 == null || cux2.gdz() == null ? null : cux2.gdz().gav();
        Iterator iterator = this.cidz.entrySet().iterator();
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            SFGUID sFGUID = (SFGUID)entry.getKey();
            object22 = (Object[])entry.getValue();
            if (sFVector3 != null && object22.cliy != null && SFVector3.distance(sFVector3, object22.cliy) > 30.0f) {
                iterator.remove();
                object22.cjvp = 0;
                object22.cjvq = 0;
                arrayList.add(new Object[]{sFGUID, object22});
                continue;
            }
            if (object22.cjvq > 0 && l - object22.cjvm > 120000L) {
                object22.cjvq = 0;
                arrayList.add(new Object[]{sFGUID, object22});
                continue;
            }
            if (object22.cjvp > 0 && l - object22.cjvr > l2 && !bl) {
                object22.cjvp = 0;
                arrayList.add(new Object[]{sFGUID, object22});
                continue;
            }
            object = object22.cliy;
            float f2 = SFResourceConstants.ame(object22.TargetResourceType, SFGamelogicInfo.sbv().arm("Bleeding Damage"));
            this.aaa(sFGUID, f * object22.cjvo * (float)object22.cjvp * qsz.epl(this.aby(2, 1, n)), f2, (SFVector3)object);
            this.aaa(sFGUID, f * object22.cjvo * (float)object22.cjvq * 0.06f, f2, (SFVector3)object);
            this.aaa(object22.njt, "se_pe_mastery_bleed_tick", (SFVector3)object);
        }
        int n2 = arrayList.size();
        for (int i = 0; i < n2; ++i) {
            object22 = (Object[])arrayList.get(i);
            object = (SFGUID)object22[0];
            qtc qtc2 = (qtc)object22[1];
            this.aaa((SFGUID)object, qtc2, this.elv(2), 0, qtc2.cliy);
        }
        if (this.cidz.isEmpty()) {
            this.aah(0, 0, 0.0f);
        } else {
            Object object3 = null;
            for (Object object22 : this.cidz.values()) {
                if (object3 != null && object22.cjvr <= object3.cjvr) continue;
                object3 = object22;
            }
            if (object3 != null && l - object3.cjvr <= (long)(this.xdt() * 1000.0f)) {
                this.aah(object3.cjvp, object3.cjvq, this.aaa((qtc)object3, l));
            } else {
                this.aah(0, 0, 0.0f);
            }
        }
    }

    private boolean vve() {
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            return false;
        }
        doi doi2 = cux2.haf();
        return doi2 != null && doi2.gdu > 0 && doi2.jbr() == SFInventoryConstants$WeaponTypes.KNIVES;
    }

    private void aaa(SFGUID sFGUID, qtc qtc2, int n, int n2, SFVector3 sFVector3) {
        boolean bl;
        cux cux2 = this.cicg.axi();
        if (cux2 == null || sFGUID == null) {
            return;
        }
        int n3 = SFGamelogicInfo.sbv().arm("Bleeding Damage");
        int n4 = SFGamelogicInfo.sbv().arm("Rupture");
        if (n3 <= 0) {
            return;
        }
        long l = System.currentTimeMillis();
        boolean bl2 = qtc2.cjvp > 0;
        boolean bl3 = this.aaa(qtc2.cxi, qtc2.cjvl, 20.0f);
        long l2 = l - qtc2.cjvl;
        long l3 = (long)((this.xdt() - 4.0f) * 1000.0f);
        if (bl2 != bl3 || bl2 && l2 > l3) {
            qtc2.cxi = this.aaa(sFGUID, cux2, qtc2.cxi, bl2, 20, n3, n2, sFVector3);
            qtc2.cjvl = l;
        }
        boolean bl4 = qtc2.cjvq > 0;
        boolean bl5 = bl = bl4 && qtc2.cjvm > qtc2.cjvn;
        if (bl4 != this.aaa(qtc2.cjvk, qtc2.cjvn, 120.0f) || bl) {
            qtc2.cjvn = l;
            qtc2.cjvk = this.aaa(sFGUID, cux2, qtc2.cjvk, bl4, 120, n4 > 0 ? n4 : n3, n2, sFVector3);
        }
        if (qtc2.cjvp <= 0 && qtc2.cjvq <= 0) {
            this.cidz.remove(sFGUID);
        } else {
            this.cidz.put(sFGUID, qtc2);
        }
        this.aah(qtc2.cjvp, qtc2.cjvq, this.aaa(qtc2, l));
    }

    private boolean aaa(SFGUID sFGUID, long l, float f) {
        if (sFGUID == null || l == 0L) {
            return false;
        }
        return System.currentTimeMillis() < l + (long)(f * 1000.0f);
    }

    private SFGUID aaa(SFGUID sFGUID, cux cux2, SFGUID sFGUID2, boolean bl, int n, int n2, int n3, SFVector3 sFVector3) {
        if (!bl) {
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(n);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aoz(n2);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(n3);
        this.aab(sFGUID, azz2, sFVector3);
        return azz2.cik();
    }

    private float aaa(qtc qtc2, long l) {
        if (qtc2 == null || qtc2.cjvp <= 0) {
            return 0.0f;
        }
        float f = (float)(l - qtc2.cjvr) / 1000.0f;
        float f2 = this.xdt() - f;
        return f2 < 0.0f ? 0.0f : f2;
    }

    private static String bel(float f) {
        String string = String.valueOf(f);
        return string.endsWith(".0") ? string.substring(0, string.length() - 2) : string;
    }

    private void aah(int n, int n2, float f) {
        this.abp(7584, n);
        this.abp(7600, n2);
        this.abp(7632, f);
    }

    private void aag(dnq dnq2, int n, SFPveMasteryConfig sFPveMasteryConfig) {
        if (!this.aak(dnq2)) {
            if (sFPveMasteryConfig.isDevKillFeedback()) {
                this.cicg.aaa("[Mastery] Rupture needs a Power Attack from behind.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            }
            return;
        }
        qtc qtc2 = (qtc)this.cidz.get(dnq2.TargetObjectGUID);
        if (qtc2 == null || qtc2.cjvp < this.xdv()) {
            if (sFPveMasteryConfig.isDevKillFeedback()) {
                this.cicg.aaa("[Mastery] Rupture needs " + this.xdv() + " Gore stacks (have " + (qtc2 == null ? 0 : qtc2.cjvp) + ").", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            }
            return;
        }
        int n2 = SFGamelogicInfo.sbv().arm("Bleeding Damage");
        if (n2 <= 0) {
            return;
        }
        int n3 = this.fcd(n);
        if (qtc2.cjvq >= n3) {
            qtc2.cjvp = 0;
            qtc2.cjvm = System.currentTimeMillis();
            qtc2.cjvo = dnq2.Magnitude;
            qtc2.cjvr = qtc2.cjvm;
            this.aaa(dnq2.TargetObjectGUID, qtc2, n, dnq2.hjo, dnq2.SourcePosition);
            this.aaa(dnq2.njt, "se_pe_mastery_blood_gush", dnq2.TargetPosition);
            this.aaa(dnq2.njt, "se_pe_mastery_rupture_sound", dnq2.TargetPosition);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RUPTURE_REFRESH", new nlg[]{new nly(String.valueOf(qtc2.cjvq)), new nly(String.valueOf(n3))}));
            return;
        }
        qtc2.cjvp = 0;
        ++qtc2.cjvq;
        qtc2.cjvm = System.currentTimeMillis();
        qtc2.cjvo = dnq2.Magnitude;
        qtc2.cjvr = System.currentTimeMillis();
        this.aaa(dnq2.TargetObjectGUID, qtc2, n, dnq2.hjo, dnq2.SourcePosition);
        SFVector3 sFVector3 = dnq2.TargetPosition != null ? dnq2.TargetPosition : dnq2.SourcePosition;
        this.aaa(dnq2.njt, "se_pe_mastery_blood_gush", sFVector3);
        this.aaa(dnq2.njt, "se_pe_mastery_rupture_sound", sFVector3);
        this.aaa(dnq2.njt, "se_pe_mastery_bleed_tick", new SFVector3(sFVector3.x + 0.25f, sFVector3.y, sFVector3.z));
        this.aaa(dnq2.njt, "se_pe_mastery_bleed_tick", new SFVector3(sFVector3.x, sFVector3.y, sFVector3.z + 0.25f));
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RUPTURE", new nlg[]{new nly(String.valueOf(qtc2.cjvq)), new nly(String.valueOf(n3)), new nly(String.valueOf(this.xdv()))}));
    }

    private void aaa(SFGUID sFGUID, float f, dnq dnq2) {
        this.aaa(sFGUID, f, dnq2.hjo, dnq2.SourcePosition);
    }

    private void aaa(SFGUID sFGUID, float f, int n, SFVector3 sFVector3) {
        this.aab(sFGUID, this.aae(f, n), sFVector3);
    }

    private float aaa(float f, int n, int n2, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, int n3) {
        cux cux2;
        if (f <= 0.0f || n2 <= 0) {
            return 0.0f;
        }
        float f2 = f - SFResourceConstants.ame(n, n2);
        if ((f2 = bxa.agw(f2)) > 55.0f) {
            f2 = 55.0f;
        }
        if (sFSkillConstants$HitLocationTypes == SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK) {
            f2 *= 1.4f;
        }
        if ((cux2 = this.cicg.axi()) != null && cux2.hgn() != null) {
            nhz nhz2 = cux2.hgn().bjj(n3);
            f2 = -bxa.aaa(-f2, bxa.aaa((int[])nhz2.bszv, (float[])nhz2.bszw, n3, cux2.getResourceType(), n));
        }
        return f2 <= 0.0f ? 0.0f : f2;
    }

    private azz aae(float f, int n) {
        return this.aaa(f, n, bsb.mqb, 0);
    }

    private azz aaa(float f, int n, int n2, int n3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || f <= 0.0f || n2 <= 0) {
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(-3.0);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aot(352);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.ack(-f);
        azz2.acm(-f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(n3);
        azz2.aoz(n2);
        azz2.apa(n);
        return azz2;
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, SFVector3 sFVector3, float f, float f2) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null || sFGUID == null) {
            return;
        }
        if (this.emp(4103) != 2) {
            return;
        }
        int n2 = this.elv(2);
        if (n2 < qsz.ali(2, 0)) {
            return;
        }
        if (!this.vve()) {
            return;
        }
        if (this.aac(sFPveMasteryConfig)) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            return;
        }
        int n3 = qsz.abl(2, 0, this.aby(2, 0, n2));
        long l = (long)(Math.max(1.0f, f) * 1000.0f);
        this.clix.put(sFGUID, new Long(System.currentTimeMillis() + l));
        qtc qtc2 = (qtc)this.cidz.get(sFGUID);
        int n4 = qsz.enh(this.aby(2, 0, n2));
        if (qtc2 == null) {
            qtc2 = new qtc();
            this.cidz.put(sFGUID, qtc2);
        }
        qtc2.njt = sFGUID2;
        qtc2.TargetResourceType = n;
        if (sFVector3 != null) {
            qtc2.cliy = new SFVector3(sFVector3);
        }
        if (f2 > 0.0f) {
            qtc2.cjvo = f2;
        }
        qtc2.cjvr = System.currentTimeMillis();
        qtc2.cjvp = Math.min(qtc2.cjvp + n4, 10);
        this.aaa(sFGUID, qtc2, n2, 0, sFVector3);
        this.bqz(sFGUID);
        SFGUID sFGUID3 = this.aaa(sFGUID2, "se_pe_mastery_exposed", sFVector3, f);
        if (sFGUID3 != null) {
            rco rco2 = new rco();
            rco2.bwwn = sFGUID3;
            rco2.ckoo = System.currentTimeMillis() + l;
            this.cliw.put(sFGUID, rco2);
        }
        this.aaa(sFGUID, cux2, f);
        if (sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] Opening - back exposed to you for " + Math.round(f) + "s.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
    }

    private void aaa(SFGUID sFGUID, cux cux2, float f) {
        int n = SFGamelogicInfo.sbv().arm("Opening");
        if (n <= 0 || sFGUID == null) {
            return;
        }
        this.cied.remove(sFGUID);
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(f);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        this.aab(sFGUID, azz2, null);
        this.cied.put(sFGUID, azz2.cik());
    }

    private boolean aah(SFPveMasteryConfig sFPveMasteryConfig) {
        return sFPveMasteryConfig != null && sFPveMasteryConfig.isSystemEnabled() && this.cicg.axp() != null && this.emp(4103) == 1 && this.elv(1) >= 1 && !this.aac(sFPveMasteryConfig) && this.xei();
    }

    private float xee() {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gvz() == null) {
            return 1.0f;
        }
        float f = cux2.gvz().adf(354);
        if (f <= 0.0f) {
            return 1.0f;
        }
        return cux2.gvz().adf(352) / f;
    }

    private void xef() {
        int n;
        int n2;
        float f = 0.0f;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (this.aah(sFPveMasteryConfig) && (n2 = this.elv(1)) >= qsz.ali(1, n = 0)) {
            f = this.fcb(this.aby(1, n, n2)) * qsz.bfq(this.xee());
        }
        if ((n2 = this.cojz[1]) > 0) {
            f += qsz.alm(1, n2);
        }
        if (Math.abs(f - this.cold) < 0.01f && (f != 0.0f || this.cold == 0.0f)) {
            return;
        }
        this.cold = f;
        this.abp(7492, f);
    }

    private void bwk(SFGUID sFGUID) {
        if (sFGUID == null || this.emp(4103) != 1) {
            return;
        }
        this.colb.put(sFGUID, System.currentTimeMillis());
    }

    private int xeg() {
        long l = System.currentTimeMillis() - 5000L;
        Iterator iterator = this.colb.entrySet().iterator();
        while (iterator.hasNext()) {
            if ((Long)iterator.next().getValue() >= l) continue;
            iterator.remove();
        }
        return this.colb.size();
    }

    private static boolean fci(int n) {
        if (n <= 0) {
            return false;
        }
        if (colc == null) {
            String[] stringArray = new String[]{"s_Whirlwind Attack_Greataxe", "s_Whirlwind Attack_Greatclub", "s_Whirlwind Attack_Greatsword", "s_Whirlwind Attack_Polearm"};
            int[] nArray = new int[stringArray.length * 2];
            boolean bl = false;
            for (int i = 0; i < stringArray.length; ++i) {
                nArray[i * 2] = SFGamelogicInfo.sbz().arm(stringArray[i]);
                nArray[i * 2 + 1] = SFGamelogicInfo.sbz().arm(stringArray[i] + "_1");
                bl |= nArray[i * 2] > 0;
            }
            if (!bl) {
                return false;
            }
            colc = nArray;
        }
        for (int i = 0; i < colc.length; ++i) {
            if (colc[i] <= 0 || colc[i] != n) continue;
            return true;
        }
        return false;
    }

    public float fcj(int n) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (!this.aah(sFPveMasteryConfig)) {
            return 1.0f;
        }
        int n2 = this.elv(1);
        float f = 1.0f + 0.3f * qsz.bfq(this.xee());
        int n3 = 3;
        if (n2 >= qsz.ali(1, n3) && qta.fci(n)) {
            int n4 = Math.min(this.xeg(), qsz.fas(this.aby(1, n3, n2)));
            f *= 1.0f + 0.08f * (float)n4;
        }
        return f;
    }

    public int xeh() {
        int n;
        if (!this.aah(SFGamelogicInfo.vlv())) {
            return 0;
        }
        int n2 = this.elv(1);
        if (n2 < qsz.ali(1, n = 1)) {
            return 0;
        }
        int n3 = qsz.abl(1, n, this.aby(1, n, n2));
        return n3 + 1 << 7;
    }

    public void aaa(float f, int n, SFVector3 sFVector3) {
        if (f <= 0.0f) {
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (!this.aah(sFPveMasteryConfig)) {
            return;
        }
        int n2 = this.elv(1);
        float f2 = 0.0f;
        int n3 = 0;
        if (n2 >= qsz.ali(1, n3)) {
            f2 += qsz.fap(this.aby(1, n3, n2));
        }
        int n4 = 2;
        if (SFSkillConstants.bwn(n) && n2 >= qsz.ali(1, n4)) {
            f2 += this.fca(this.aby(1, n4, n2));
        }
        if (f2 <= 0.0f) {
            return;
        }
        float f3 = f * f2 * qsz.bfq(this.xee());
        if (f3 < 0.5f) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            return;
        }
        int n5 = SFGamelogicInfo.sbv().arm("Health Bonus");
        if (n5 <= 0) {
            nhv.aav(5, "SFPveMasteryManager", "applyBloodthirst() effect 'Health Bonus' is missing - no lifesteal");
            return;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(-3.0);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(352);
        azz2.aoz(n5);
        azz2.ack(f3);
        azz2.acm(f3);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(n);
        float f4 = Math.min(f3, qta.abg(cux2));
        this.aab(cux2.getGUID(), azz2, null);
        this.amz(sFVector3);
        this.aac(f4, sFVector3);
    }

    private static float abg(cux cux2) {
        if (cux2.gvz() == null) {
            return 0.0f;
        }
        float f = cux2.gvz().adf(354);
        float f2 = cux2.gvz().adf(352);
        return Math.max(0.0f, f - f2);
    }

    private void aac(float f, SFVector3 sFVector3) {
        if (f < 0.5f || sFVector3 == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null || cux2.getMessageDelegator() == null) {
            return;
        }
        SFVector3 sFVector32 = cux2.gdz().gav();
        int n = SFSpecialEffectConstants.ago("se_damage_number");
        if (sFVector32 == null || n <= 0) {
            return;
        }
        float f2 = 0.5f;
        SFVector3 sFVector33 = new SFVector3(sFVector32.x + (sFVector3.x - sFVector32.x) * f2, sFVector32.y + 0.5f, sFVector32.z + (sFVector3.z - sFVector32.z) * f2);
        SFGUID sFGUID = net.aal(net.bpfw, this.cicg.axt(), this.cicg.getGUID().getObjectSpaceGUID());
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), sFGUID);
        gsk2.setSpecialEffectType(n);
        gsk2.adm(sFVector33);
        gsk2.adl(new SFVector3(-f, 0.0f, 0.0f));
        gsk2.setDuration(1.0);
        gsk2.ctm(10);
        cux2.getMessageDelegator().abd(gsk2);
    }

    private void amz(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null || cux2.getMessageDelegator() == null) {
            return;
        }
        SFVector3 sFVector32 = cux2.gdz().gav();
        SFGUID sFGUID = cux2.gdz().getGUID();
        int n = SFSpecialEffectConstants.ago("se_pe_mastery_berserker_lifesteal");
        if (sFVector32 == null || sFGUID == null || n <= 0) {
            return;
        }
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = sFGUID;
        gsk2.TargetPosition = new SFVector3(sFVector32);
        gsk2.SourcePosition = new SFVector3(sFVector3);
        gsk2.ajtk |= 2;
        cux2.getMessageDelegator().abd(gsk2);
    }

    public void fck(int n) {
        String string;
        String string2;
        String string3 = SFSkillConstants.bwn(n) ? "se_wglow_berserker_power_" : (string2 = qta.fcl(n) ? "se_wglow_berserker_whirlwind_" : null);
        if (string2 == null || !this.aah(SFGamelogicInfo.vlv())) {
            return;
        }
        cux cux2 = this.cicg.axi();
        doi doi2 = cux2 == null ? null : cux2.haf();
        String string4 = string = doi2 == null ? null : qta.acy(string2, doi2.gdu);
        if (string == null || SFSpecialEffectConstants.ago(string) <= 0) {
            return;
        }
        this.clr(string);
    }

    static String acy(String string, int n) {
        String string2;
        String string3 = string2 = n <= 0 || SFGamelogicInfo.sby() == null ? null : SFGamelogicInfo.sby().dww(n);
        if (string2 == null) {
            return null;
        }
        if (string2.startsWith("r_")) {
            string2 = string2.substring(2);
        }
        StringBuffer stringBuffer = new StringBuffer(string);
        boolean bl = true;
        for (int i = 0; i < string2.length(); ++i) {
            char c = Character.toLowerCase(string2.charAt(i));
            if (c >= 'a' && c <= 'z' || c >= '0' && c <= '9') {
                stringBuffer.append(c);
                bl = false;
                continue;
            }
            if (bl) continue;
            stringBuffer.append('_');
            bl = true;
        }
        String string4 = stringBuffer.toString();
        return string4.endsWith("_") ? string4.substring(0, string4.length() - 1) : string4;
    }

    private static boolean fcl(int n) {
        if (!qta.fci(n) || colc == null) {
            return false;
        }
        for (int i = 0; i < colc.length; i += 2) {
            if (colc[i] != n) continue;
            return true;
        }
        return false;
    }

    public float vkh() {
        int n;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return 1.0f;
        }
        if (this.aac(sFPveMasteryConfig)) {
            return 1.0f;
        }
        float f = 1.0f;
        long l = System.currentTimeMillis();
        if (this.emp(4103) == 2) {
            n = this.elv(2);
            if (this.cidv > 0 && n >= qsz.ali(2, 2) && l - this.cidw <= (long)(this.xdu() * 1000.0f)) {
                int n2 = qsz.abl(2, 2, this.aby(2, 2, n));
                f *= 1.0f + Math.min((float)this.cidv * 0.02f, qsz.chxo[n2]);
            }
        }
        if ((n = this.cojz[2]) > 0) {
            f *= 1.0f + qsz.alm(2, n);
        }
        return f;
    }

    private boolean acd(float f, float f2) {
        float f3 = this.vki();
        float f4 = Math.min(f, f2 - f3);
        if (f4 <= 0.0f) {
            return false;
        }
        this.abp(7328, f3 + f4);
        return true;
    }

    private float vki() {
        afo afo2 = this.vjq();
        if (afo2 == null) {
            return 0.0f;
        }
        afu afu2 = afo2.adb(7328);
        return afu2 == null ? 0.0f : afu2.aom();
    }

    public boolean wja() {
        long l;
        long l2;
        int n;
        boolean bl;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return false;
        }
        int n2 = this.emp(4103);
        boolean bl2 = n2 == 3;
        boolean bl3 = n2 == 2;
        boolean bl4 = n2 == 7;
        boolean bl5 = n2 == 5;
        boolean bl6 = bl = n2 == 1;
        if (!(bl2 || bl3 || bl4 || bl5 || bl)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_CAPSTONE_NOT_BUILT"));
            return this.afk("capstone", "active mastery " + n2 + " has none built");
        }
        String string = this.fcn(n2);
        if (bl && this.clv(string)) {
            return this.afk(string, "wrong weapon (needs a two-hander)");
        }
        if (bl2 && this.cgf(string)) {
            return this.afk(string, "wrong weapon (needs one-hander and shield)");
        }
        if (bl3 && !this.vve()) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_CAPSTONE_NEEDS_KNIVES"));
            return this.afk(string, "wrong weapon (needs knives)");
        }
        if (bl4 && !this.wjb()) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NEEDS_BOW", new nlg[]{new nly(string)}));
            return this.afk(string, "wrong weapon (needs a bow)");
        }
        if (bl5 && this.chn(string)) {
            return this.afk(string, "wrong weapon (needs a staff)");
        }
        int n3 = this.elv(n2);
        if (n3 < (n = qsz.elc(n2))) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_CAPSTONE_LEVEL_LOCKED", new nlg[]{new nly(string), new nly(String.valueOf(n)), new nly(String.valueOf(n3))}));
            return this.afk(string, "level " + n3 + " below " + n);
        }
        if (this.aac(sFPveMasteryConfig)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_CAPSTONE_PVP_SEALED"));
            return this.afk(string, "PvP marked");
        }
        long l3 = System.currentTimeMillis();
        if (l3 - (l2 = this.cojr[n2]) < (l = (long)(this.aof(n2, n3) * 1000.0f))) {
            long l4 = (l2 + l - l3) / 1000L;
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_CAPSTONE_COOLDOWN", new nlg[]{new nly(string), new nly(String.valueOf(l4))}));
            return this.afk(string, "cooldown, " + l4 + "s left");
        }
        int n4 = this.fbn(n2);
        int n5 = qta.aab(sFPveMasteryConfig, n4);
        int n6 = this.emp(4112);
        if (n5 > 0 && n6 < n5) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_CAPSTONE_CANNOT_AFFORD", new nlg[]{new nly(string), new nly(String.valueOf(n4)), new nly(String.valueOf(n5)), new nly(String.valueOf(n6))}));
            return this.afk(string, "essence " + n6 + " below cost " + n5 + " at rank " + n4);
        }
        return true;
    }

    private boolean afk(String string, String string2) {
        this.clu(string + " refused: " + string2);
        return false;
    }

    private void clu(String string) {
        nhv.aav(3, "SFPveMasteryManager", "mastery-spend: " + this.cicg.avw() + " " + this.cicg.avy() + " " + String.valueOf(this.cicg.getGUID()) + " " + string);
    }

    public boolean eub(int n) {
        int n2 = qta.euc(n);
        if (n2 < 0) {
            return true;
        }
        if (this.cicg.axp() == null) {
            return false;
        }
        if (this.emp(4103) != n2) {
            this.cge("capstone: refused, skill type " + n + " belongs to mastery " + n2 + ", not the active one");
            return false;
        }
        if (SFSkillConstants.ckoq > 0 && n == SFSkillConstants.ckoq) {
            return this.wav();
        }
        if (SFSkillConstants.copy > 0 && n == SFSkillConstants.copy) {
            return this.xex();
        }
        return this.wja();
    }

    public static boolean fcm(int n) {
        return qta.euc(n) >= 0;
    }

    private static int euc(int n) {
        if (SFSkillConstants.ckoq > 0 && n == SFSkillConstants.ckoq) {
            return 3;
        }
        if (SFSkillConstants.clzm > 0 && n == SFSkillConstants.clzm) {
            return 5;
        }
        if (SFSkillConstants.copy > 0 && n == SFSkillConstants.copy) {
            return 5;
        }
        if (SFSkillConstants.clzs > 0 && n == SFSkillConstants.clzs) {
            return 2;
        }
        if (SFSkillConstants.clzt > 0 && n == SFSkillConstants.clzt) {
            return 7;
        }
        if (SFSkillConstants.coqa > 0 && n == SFSkillConstants.coqa) {
            return 1;
        }
        return -1;
    }

    private boolean xei() {
        cux cux2 = this.cicg.axi();
        doi doi2 = cux2 == null ? null : cux2.haf();
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = doi2 == null || doi2.gdu <= 0 ? null : doi2.jbr();
        return sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.GREATSWORD || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.GREATAXE || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.GREATCLUB || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.POLEARM;
    }

    private boolean clv(String string) {
        if (this.xei()) {
            return false;
        }
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NEEDS_TWO_HANDER", new nlg[]{new nly(string)}));
        return true;
    }

    private boolean wjb() {
        cux cux2 = this.cicg.axi();
        doi doi2 = cux2 == null ? null : cux2.haf();
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = doi2 == null ? null : doi2.jbr();
        return sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.BOW || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.NATURAL_BOW;
    }

    public void vkk() {
        if (!this.wja()) {
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n = this.emp(4103);
        boolean bl = n == 3;
        boolean bl2 = n == 7;
        boolean bl3 = n == 5;
        boolean bl4 = n == 1;
        String string = this.fcn(n);
        int n2 = this.elv(n);
        int n3 = this.fbk(n);
        int n4 = this.fbn(n);
        int n5 = qsz.elc(n);
        long l = System.currentTimeMillis();
        long l2 = (long)(this.aof(n, n2) * 1000.0f);
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gvz() == null) {
            return;
        }
        this.cojr[n] = l;
        int n6 = this.emp(4112);
        int n7 = qta.aab(sFPveMasteryConfig, n4);
        if (n7 > 0) {
            this.als(4112, Math.max(0, n6 - n7));
        }
        this.clu(string + " fired at level " + n2 + " rank " + n4 + ", essence " + n6 + " -> " + this.emp(4112) + ", cooldown " + l2 / 1000L + "s");
        if (bl3) {
            float f = qsz.anz(5, n3);
            this.aae(n, n3, l + (long)(f * 1000.0f));
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_SANCTUARY_ACTIVE", new nlg[]{new nly(qta.bel(qsz.wit())), new nly(String.valueOf(Math.round(qsz.fba(n3)))), new nly(String.valueOf(Math.round(2.0f))), new nly(String.valueOf(Math.round(f)))}));
            return;
        }
        if (bl2) {
            this.aaa(cux2, l);
            return;
        }
        float f = qsz.anz(n, n3);
        this.aae(n, n3, l + (long)(f * 1000.0f));
        if (bl) {
            this.abp(7312, qsz.faz(n3));
        }
        this.aaa(cux2, string);
        if (bl) {
            this.acm(83886246, "se_pe_mastery_unbroken_line");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_UNBROKEN_LINE_ACTIVE", new nlg[]{new nly(String.valueOf(Math.round(qsz.faz(n3) * 100.0f))), new nly(String.valueOf(Math.round(f)))}));
        } else if (bl4) {
            this.acm(16777692, "se_pe_mastery_berserker_enrage");
            this.xdc();
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_ENRAGE_ACTIVE", new nlg[]{new nly(String.valueOf(Math.round(f)))}));
        } else {
            this.acm(83886282, "se_pe_mastery_red_harvest");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RED_HARVEST_ACTIVE", new nlg[]{new nly(qta.bel(qsz.epn(n3))), new nly(String.valueOf(Math.round(f)))}));
        }
    }

    private void aaa(cux cux2, String string) {
        int n = this.emp(4103);
        float f = qsz.anz(n, this.fbl(n));
        int n2 = SFGamelogicInfo.sbv().arm(string);
        if (n2 <= 0) {
            return;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(f);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n2);
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(1);
        cux2.gvz().aaa((azx)azz2);
        this.cidk = azz2.cik();
    }

    private void aad(SFPveMasteryConfig sFPveMasteryConfig) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gvz() == null) {
            return;
        }
        this.cidj = System.currentTimeMillis() + 10000L;
        if (this.cidk != null) {
            cux2.gvz().abh(this.cidk);
            this.cidk = null;
        }
        this.aaa(cux2, "Red Harvest");
        if (sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] Red Harvest refreshed by the kill.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
    }

    public void vkl() {
        if (this.cidj == 0L || System.currentTimeMillis() < this.cidj) {
            return;
        }
        String string = this.fcn(this.cojt);
        this.xda();
        this.wjp();
        this.abp(7312, 0.0f);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_CAPSTONE_FADES", new nlg[]{new nly(string)}));
    }

    private void xej() {
        if (this.cidj == 0L || this.cojt != 3 || this.emp(4103) != 3) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || this.aaz(cux2)) {
            return;
        }
        this.xda();
        this.abp(7312, 0.0f);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_UNBROKEN_LINE_BROKEN"));
    }

    private String vkm() {
        return this.fcn(this.emp(4103));
    }

    private String fcn(int n) {
        int n2;
        int n3 = n2 = n == 0 ? this.emp(4103) : n;
        if (n2 == 2) {
            return "Red Harvest";
        }
        if (n2 == 7) {
            return "Phantom Quiver";
        }
        if (n2 == 5) {
            return "Sanctuary";
        }
        if (n2 == 1) {
            return "Enrage";
        }
        return "Unbroken Line";
    }

    private int wan() {
        if (this.ckon == Integer.MIN_VALUE) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            this.ckon = sFListItemTree == null ? -1 : sFListItemTree.arm("r_Mastery Training Dummy");
        }
        return this.ckon;
    }

    private int wjc() {
        if (this.clze == Integer.MIN_VALUE) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            this.clze = sFListItemTree == null ? -1 : sFListItemTree.arm("r_Mastery Healing Dummy");
        }
        return this.clze;
    }

    private int wjd() {
        if (this.clzf == Integer.MIN_VALUE) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            this.clzf = sFListItemTree == null ? -1 : sFListItemTree.arm("r_Mastery Ally Dummy");
        }
        return this.clzf;
    }

    private void aad(ctn ctn2) {
        if (ctn2.gvx() == null) {
            return;
        }
        float f = ctn2.gvx().adf(354);
        float f2 = ctn2.gvx().adf(352);
        if (f <= 0.0f || f2 < f * 0.99f) {
            return;
        }
        float f3 = f * 0.4f;
        ctn2.gvx().aaa(352, f3 - f2);
        this.cge("healing dummy: knocked to " + Math.round(40.0f) + "% (" + Math.round(f3) + " of " + Math.round(f) + ") - it never regenerates, so it stays there");
    }

    private void wao() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || !sFPveMasteryConfig.isTestLevelSetEnabled()) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l - this.ckoc < 8000L) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null || cux2.getMessageDelegator() == null || cux2.getMessageDelegator().kbw() == null) {
            return;
        }
        int n = this.wan();
        if (n <= 0 && this.wjc() <= 0 && this.wjd() <= 0) {
            return;
        }
        this.ckoc = l;
        SFVector3 sFVector3 = cux2.gdz().gav();
        ArrayList<ctn> arrayList = new ArrayList<ctn>();
        for (dxg dxg2 : cux2.getMessageDelegator().kbw().kbs().aby().values()) {
            for (Object object : dxg2.kbr()) {
                ctn ctn2;
                if (!(object instanceof ctn) || !(ctn2 = (ctn)object).gwi() || ctn2.gdz() == null) continue;
                if (ctn2.getResourceType() == this.wjc() || ctn2.getResourceType() == this.wjd()) {
                    if (!(SFVector3.distance(sFVector3, ctn2.gdz().gav()) <= 60.0f)) continue;
                    this.aad(ctn2);
                    continue;
                }
                if (ctn2.getResourceType() != n || SFVector3.distance(sFVector3, ctn2.gdz().gav()) > 60.0f) continue;
                arrayList.add(ctn2);
            }
        }
        if (!arrayList.isEmpty()) {
            this.cge("training dummy: " + arrayList.size() + " dummy(s) on this node within " + Math.round(60.0f) + "m");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int n2 = 0;
        for (int i = 0; i < arrayList.size(); ++i) {
            Object object;
            object = (ctn)arrayList.get(i);
            if (this.aac((ctn)object)) {
                ++n2;
            }
            this.aab((ctn)object);
        }
        this.cge("training dummy: requested Unbroken Line from " + n2 + " dummy(s)");
        if (n2 > 0 && sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] Training dummy casts Unbroken Line.", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
    }

    private boolean aac(ctn ctn2) {
        if (SFSkillConstants.ckoq <= 0 || ctn2.gdz() == null || ctn2.getMessageDelegator() == null) {
            return false;
        }
        if (!(ctn2.had() instanceof djf)) {
            return false;
        }
        ((djf)ctn2.had()).abq(SFSkillConstants.ckoq, 100.0f);
        ctn2.had().aeu(SFSkillConstants.ckoq, SFSkillConstants.ckoq);
        grh grh2 = (grh)ctn2.getMessageDelegator().aap(4617, ctn2.getGUID(), ctn2.getGUID());
        grh2.SkillType = SFSkillConstants.ckoq;
        grh2.hjo = ++this.ckom;
        ctn2.getMessageDelegator().abd(grh2);
        return true;
    }

    private void wje() {
        if (this.clzg || SFSkillConstants.clzl <= 0) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.hbg() == null) {
            return;
        }
        cux2.hbg().abq(SFSkillConstants.clzl, 1.0f);
        this.clzg = true;
    }

    public void vkn() {
        this.vkl();
        this.xef();
        this.xdg();
        this.xde();
        this.war();
        this.wau();
        ++this.cjvg;
        this.afb(System.currentTimeMillis());
        if ((this.cjvg & 1) == 0) {
            this.vvd();
            return;
        }
        this.vvd();
        this.wje();
        this.xev();
        this.xeu();
        this.xeq();
        this.xet();
        this.xer();
        this.xes();
        this.wao();
        this.wak();
        this.wfq();
        long l = System.currentTimeMillis();
        this.adv(l);
        this.xej();
        this.aez(l);
        this.afa(l);
        this.xcw();
        this.adu(l);
        this.aex(l);
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        this.adj(l2);
        this.adg(l2);
        if (!this.cidl) {
            return;
        }
        int n = this.emp(4103);
        int n2 = (int)((this.cidm - l2) / 1000L);
        if (n2 < 0) {
            n2 = 0;
        }
        if (Math.abs(this.cjvh - n2) >= 5) {
            this.cjvh = n2;
            this.als(4114, n2);
        }
        if (l2 >= this.cidm) {
            this.acr(n, false);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AURA_HOUR_SPENT"));
            return;
        }
        if (!qsz.elt(n)) {
            this.acr(n, true);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AURA_OFF_NOT_BUILT"));
            return;
        }
        int n3 = this.elv(n);
        if (!qsz.fbh(n3)) {
            this.aca(n, n, n3);
            return;
        }
        if (this.cojw) {
            this.cojw = false;
            this.alz(n, n2);
            this.xep();
        }
        if (this.aac(sFPveMasteryConfig)) {
            return;
        }
        this.aog(n, this.aoa(n, n3));
    }

    private boolean wap() {
        cux cux2 = this.cicg.axi();
        return cux2 != null && this.aaz(cux2);
    }

    private boolean cgf(String string) {
        if (this.wap()) {
            return false;
        }
        cux cux2 = this.cicg.axi();
        doi doi2 = cux2 == null ? null : cux2.haf();
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = doi2 == null ? null : doi2.jbr();
        boolean bl = cux2 != null && this.aaz(cux2);
        this.cge(string + ": refused, holding " + (sFInventoryConstants$WeaponTypes == null ? "nothing" : sFInventoryConstants$WeaponTypes.name()) + (bl ? " with a shield" : ", no shield"));
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NEEDS_SHIELD", new nlg[]{new nly(string)}));
        return true;
    }

    public float vkj() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return 0.0f;
        }
        if (this.emp(4103) != 3) {
            return 0.0f;
        }
        int n = this.elv(3);
        if (n < qsz.ali(3, 3)) {
            return 0.0f;
        }
        if (this.aac(sFPveMasteryConfig)) {
            return 0.0f;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || !this.aaz(cux2)) {
            return 0.0f;
        }
        if (cux2.had() == null || !cux2.had().bzl(SFSkillConstants.wdz)) {
            return 0.0f;
        }
        int n2 = qsz.abl(3, 3, this.aby(3, 3, n));
        float f = (6.0f + 3.0f * (float)n2 + this.xdx()) * this.xek();
        if (f > 0.0f && sFPveMasteryConfig.isDevKillFeedback()) {
            this.cicg.aaa("[Mastery] Bulwark thorns " + Math.round(f) + ".", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
        }
        return f;
    }

    public void aab(SFGUID sFGUID, int n, int n2, SFVector3 sFVector3) {
        this.bwk(sFGUID);
        if (sFGUID == null || sFVector3 == null) {
            return;
        }
        if (!SFSkillConstants.fdw(n2)) {
            return;
        }
        float f = this.vkj();
        if (f <= 0.0f) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        if (SFVector3.distance(sFVector3, cux2.gdz().gav()) > 4.0f) {
            return;
        }
        int n3 = bsb.mqk;
        if ((f = this.aaa(f, n, n3, null, n2)) <= 0.0f) {
            return;
        }
        float f2 = SFResourceConstants.bry(n);
        if (f2 > 0.0f) {
            f = Math.min(f, f2 * 0.1f);
        }
        if (f <= 0.0f) {
            return;
        }
        this.aab(sFGUID, this.aaa(f, 0, n3, n2), sFVector3);
    }

    private boolean abb(cux cux2) {
        doi doi2 = cux2 == null ? null : cux2.haf();
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = doi2 == null ? null : doi2.jbr();
        return sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.MAGIC_STAFF || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.NATURAL_MAGIC_STAFF;
    }

    private boolean chn(String string) {
        cux cux2 = this.cicg.axi();
        if (this.abb(cux2)) {
            return false;
        }
        doi doi2 = cux2 == null ? null : cux2.haf();
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = doi2 == null ? null : doi2.jbr();
        this.cge(string + ": refused, holding " + (sFInventoryConstants$WeaponTypes == null ? "nothing" : sFInventoryConstants$WeaponTypes.name()) + ", no staff");
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_NEEDS_STAFF", new nlg[]{new nly(string)}));
        return true;
    }

    private boolean aaz(cux cux2) {
        return this.abh(cux2) > 0;
    }

    private int abh(cux cux2) {
        if (cux2 == null || cux2.hag() == null || cux2.hag().fgb() == null) {
            return 0;
        }
        cea cea2 = cux2.hag().fgb().fmk();
        if (cea2 == null) {
            return 0;
        }
        int n = cea2.aak(SFPaperdollConstants$LayerTypes.LAYER_SHIELD);
        return n > 0 ? n : 0;
    }

    private float xek() {
        int n = this.abh(this.cicg.axi());
        if (n <= 0) {
            return 0.5f;
        }
        float f = SFResourceConstants.adw(n, 1936) + SFResourceConstants.adw(n, 4496) + SFResourceConstants.adw(n, 4912);
        float f2 = f / 0.68f;
        if (f2 < 0.5f) {
            return 0.5f;
        }
        if (f2 > 1.75f) {
            return 1.75f;
        }
        return f2;
    }

    private boolean waq() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return false;
        }
        if (this.emp(4103) != 3) {
            return false;
        }
        if (this.elv(3) < qsz.ali(3, 1)) {
            return false;
        }
        if (this.aac(sFPveMasteryConfig)) {
            return false;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || !this.aaz(cux2)) {
            return false;
        }
        return System.currentTimeMillis() >= this.ckod;
    }

    private void war() {
        boolean bl;
        boolean bl2 = this.waq();
        boolean bl3 = bl = bl2 && !this.aab(this.cicg.axi(), this.abh(this.cicg.axi()));
        if (bl && this.ckoe == null) {
            this.was();
            return;
        }
        if (!bl && this.ckoe != null) {
            this.wat();
            return;
        }
        if (bl && this.cole != this.abh(this.cicg.axi())) {
            this.wat();
            this.was();
        }
    }

    private boolean aab(cux cux2, int n) {
        if (cux2 == null || n <= 0 || cux2.hcb() == null || SFGamelogicInfo.sby() == null) {
            return false;
        }
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (!(ngx2 instanceof njb)) {
            return false;
        }
        String string = ((njb)ngx2).kfe();
        try {
            String string2 = cux2.hcb().bhc(n);
            return string2 != null && string != null && !string2.equalsIgnoreCase(string);
        }
        catch (RuntimeException runtimeException) {
            return true;
        }
    }

    private void was() {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        String string = qta.fbw(this.abh(cux2));
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            this.cge("aegis: effect '" + string + "' missing - run scripts/apply_ward_shield_glow.py");
            return;
        }
        this.cge("aegis: ward glow '" + string + "'");
        this.ckoe = cux2.getMessageDelegator().azx(net.bpfx);
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.ckoe;
        gsk2.TargetObjectGUID = cux2.gdz().getGUID();
        gsk2.TargetPosition = cux2.gdz().gav();
        gsk2.setPowerRadius(qta.ety(cux2.getResourceType()));
        gsk2.ctm(gsk2.lni() | 0x40);
        cux2.getMessageDelegator().abd(gsk2);
        this.cole = this.abh(cux2);
    }

    private void wat() {
        this.cole = 0;
        if (this.ckoe == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            this.ckoe = null;
            return;
        }
        gsm gsm2 = (gsm)cux2.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = this.ckoe;
        cux2.getMessageDelegator().abd(gsm2);
        this.ckoe = null;
    }

    private void wau() {
        if (this.ckog != null && System.currentTimeMillis() >= this.ckoh) {
            this.ckog = null;
            this.cge("aegis: riposte bolt never reported back, held spell dropped");
        }
    }

    public boolean aad(int n, SFVector3 sFVector3) {
        if (!this.waq()) {
            return false;
        }
        if (!SFResourceConstants.emt(n)) {
            return false;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null || cux2.gdz() == null) {
            return false;
        }
        if (!cux2.had().bzl(SFSkillConstants.wdz)) {
            return false;
        }
        if (sFVector3 == null || cux2.gdz().gax() == null) {
            return false;
        }
        float f = bda.aaa(cux2.gdz().gav(), cux2.gdz().gax().shr(), sFVector3);
        if (f > 0.7854f) {
            return false;
        }
        int n2 = this.elv(3);
        long l = System.currentTimeMillis();
        int n3 = qsz.abl(3, 1, this.aby(3, 1, n2));
        float f2 = this.fcc(n3);
        this.ckod = l + (long)(f2 * 1000.0f);
        if (cux2.gdz() != null) {
            this.aaa(cux2.gdz().getGUID(), qta.fbx(this.abh(cux2)), cux2.gdz().gav());
        }
        this.cge("aegis: warded a monster spell, next ward in " + f2 + "s (rank " + n3 + ")");
        return true;
    }

    public boolean aad(fnp fnp2) {
        if (this.aae(fnp2)) {
            return true;
        }
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AEGIS_MIRRORED"));
        return false;
    }

    private boolean aae(fnp fnp2) {
        SFVector3 sFVector3;
        nir nir2;
        boolean bl;
        int n;
        cux cux2 = this.cicg.axi();
        if (fnp2 == null || cux2 == null || cux2.gdz() == null || cux2.gdz().gax() == null || cux2.getMessageDelegator() == null) {
            return false;
        }
        cku cku2 = (cku)SFGamelogicInfo.sch().get(new ckv(fnp2.hjm, 0));
        if (cku2 == null || cku2.getType() <= 0) {
            return false;
        }
        fnp fnp3 = (fnp)fnp2.clone();
        if (fnp3 == null) {
            return false;
        }
        if (fnp2.SourcePosition != null) {
            fnp3.SourcePosition = new SFVector3(fnp2.SourcePosition);
        }
        if (fnp2.TargetPosition != null) {
            fnp3.TargetPosition = new SFVector3(fnp2.TargetPosition);
        }
        fnp3.ahvp |= 0x10;
        fnp3.hjk = cux2.getGUID();
        fnp3.hjo = n = ++this.ckoj;
        long l = System.currentTimeMillis();
        SFVector3 sFVector32 = cux2.gdz().gav();
        float f = cux2.gdz().gax().shr();
        SFVector3 sFVector33 = new SFVector3((float)(-Math.sin(f)), 0.0f, (float)(-Math.cos(f)));
        boolean bl2 = bl = this.ckok != null && l - this.ckol < 750L;
        if (bl) {
            nir2 = new nir(this.ckok);
            sFVector3 = nir2.akc(new SFVector3(0.0f, 0.0f, 1.0f));
        } else {
            sFVector3 = new SFVector3(sFVector33);
            nir2 = nir.akd(sFVector3);
        }
        SFVector3 sFVector34 = new SFVector3(sFVector32);
        sFVector34.y += 1.3f;
        sFVector34.x += sFVector3.x * 1.6f;
        sFVector34.y += sFVector3.y * 1.6f;
        sFVector34.z += sFVector3.z * 1.6f;
        int n2 = this.elv(3);
        cky cky2 = new cky();
        cky2.setGUID(cux2.getMessageDelegator().azx(net.boxo));
        cky2.avl(this.cicg.getGUID());
        cky2.bev(cku2.getType());
        cky2.amm(this.cicg.axt());
        cky2.apa(n);
        cky2.abx(n2);
        cky2.air(Math.max(0.1f, Math.min(1.0f, (float)n2 / 100.0f)));
        cky2.aec(sFVector34);
        cky2.aaq(nir2);
        cky2.aed(new SFVector3(0.0f, 0.0f, 1.0f));
        cky2.aaj(this.aba(cux2));
        cky2.aei(cux2.getMessageDelegator().fcs().TotalTime);
        cux2.getMessageDelegator().aaa(cky2);
        this.ckog = fnp3;
        this.ckoh = l + 4000L;
        this.ckoi = n;
        this.ckof = qta.aaa(cku2);
        this.cge("aegis: riposte bolt launched, missile type " + cku2.getType() + " skill " + fnp2.hjm + " session " + n + " spawn " + String.valueOf(sFVector34) + " dir " + String.valueOf(sFVector3) + (bl ? " mode view" : " mode crosshair-level"));
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AEGIS_HURLED"));
        return true;
    }

    private SFGUID[] aba(cux cux2) {
        SFGUID sFGUID = cux2.gdz().getGUID();
        if (SFDarkfallConfig.sah()) {
            if (SFDarkfallConfig.bpkz) {
                return new SFGUID[]{cux2.gdz().gau(), net.acu(sFGUID, this.cicg.axt()), net.acu(sFGUID, 7000)};
            }
            return new SFGUID[]{cux2.gdz().gau(), net.acu(sFGUID, this.cicg.axt())};
        }
        return new SFGUID[]{cux2.gdz().gau()};
    }

    public void aaa(rai rai2) {
        if (rai2 == null || rai2.ckpq == null) {
            return;
        }
        this.ckok = new nir(rai2.ckpq);
        this.ckol = System.currentTimeMillis();
    }

    public void aac(gbc gbc2) {
        if (gbc2 == null || this.ckog == null) {
            return;
        }
        if (gbc2.hjo != this.ckoi) {
            return;
        }
        fnp fnp2 = this.ckog;
        this.ckog = null;
        if (System.currentTimeMillis() >= this.ckoh) {
            this.cge("aegis: riposte bolt reported after the hold expired, spell dropped");
            return;
        }
        if (gbc2.agbd == 1) {
            this.cge("aegis: riposte bolt could not be created, spell lost");
            return;
        }
        if (gbc2.agbd != 2) {
            this.cge("aegis: riposte bolt flew its full range and hit nothing, spell lost");
            return;
        }
        if (gbc2.nla == null || !SFResourceConstants.emt(gbc2.ResourceType)) {
            if (gbc2.TargetPosition != null && this.ckof != null) {
                this.aaf(this.ckof, new SFVector3(gbc2.TargetPosition));
            }
            this.cge("aegis: riposte bolt fizzled on a non-monster (resource " + gbc2.ResourceType + ") at " + String.valueOf(gbc2.TargetPosition) + ", spell lost");
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        fnp2.TargetObjectGUID = gbc2.nla;
        if (gbc2.TargetPosition != null) {
            fnp2.TargetPosition = new SFVector3(gbc2.TargetPosition);
        }
        cux2.getMessageDelegator().abd(fnp2);
        if (gbc2.TargetPosition != null && this.ckof != null) {
            this.aaf(this.ckof, new SFVector3(gbc2.TargetPosition));
        } else if (this.ckof == null) {
            this.cge("aegis: no authored impact for this spell - none shown, matching its real cast");
        }
        this.cge("aegis: riposte struck " + String.valueOf(gbc2.nla) + ", held spell delivered");
    }

    public void aac(SFGUID sFGUID, int n, String string) {
        int n2 = n / 1000;
        int n3 = n % 1000;
        if (n3 == 0) {
            this.abs(n2, sFGUID);
            return;
        }
        if (string == null) {
            return;
        }
        String[] stringArray = string.split(";");
        if (stringArray.length != 3) {
            return;
        }
        try {
            this.aaa(n2, sFGUID, n3, Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2]));
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
    }

    private void aaa(int n, SFGUID sFGUID, int n2, float f, float f2, float f3) {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.cicg.axp() == null || sFGUID == null) {
            return;
        }
        if (!qsz.elt(n) || n2 <= 0) {
            return;
        }
        if (this.aac(sFPveMasteryConfig)) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(f, f2, f3);
        if (SFVector3.distance(sFVector3, cux2.gdz().gav()) > 20.0f) {
            this.abs(n, sFGUID);
            return;
        }
        if (this.cojy.aaa(n, sFGUID, n2, System.currentTimeMillis() + 2500L, f, f2, f3)) {
            this.acq(n, true);
        }
    }

    private void abs(int n, SFGUID sFGUID) {
        if (this.cojy.abr(n, sFGUID)) {
            this.acq(n, true);
        }
    }

    private void aog(int n, int n2) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        SFVector3 sFVector3 = cux2.gdz().gav();
        this.aaa(n, this.cicg.getGUID(), n2, sFVector3.x, sFVector3.y, sFVector3.z);
        SFGUID sFGUID = this.cicg.azj();
        if (sFGUID == null) {
            return;
        }
        this.aac(sFGUID, n, n2, sFVector3);
    }

    private void fco(int n) {
        if (!qsz.elt(n)) {
            return;
        }
        this.abs(n, this.cicg.getGUID());
        SFGUID sFGUID = this.cicg.azj();
        if (sFGUID == null || this.cicg.axi() == null || this.cicg.axi().gdz() == null) {
            return;
        }
        this.aac(sFGUID, n, 0, this.cicg.axi().gdz().gav());
    }

    private void aac(SFGUID sFGUID, int n, int n2, SFVector3 sFVector3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null || sFVector3 == null) {
            return;
        }
        feg feg2 = (feg)cux2.getMessageDelegator().aap(16645, this.cicg.getGUID(), sFGUID);
        feg2.rjq = 95;
        feg2.agzz = n * 1000 + n2;
        feg2.agzy = sFVector3.x + ";" + sFVector3.y + ";" + sFVector3.z;
        cux2.getMessageDelegator().abc(feg2);
    }

    private void afb(long l) {
        Object object;
        cux cux2 = this.cicg.axi();
        boolean bl = cux2 != null && cux2.gdz() != null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        if (bl) {
            object = cux2.gdz().gav();
            f = object.x;
            f2 = object.y;
            f3 = object.z;
        }
        object = qsz.xcu();
        for (int i = 0; i < ((int[])object).length; ++i) {
            if (!this.cojy.aaa(object[i], l, f, f2, f3, 20.0f, bl)) continue;
            this.acq(object[i], true);
        }
    }

    private void acq(int n, boolean bl) {
        int n2;
        if (!qsz.elt(n)) {
            return;
        }
        int n3 = this.cojy.diq(n);
        if (n3 == (n2 = this.cojz[n])) {
            return;
        }
        this.cojz[n] = n3;
        if (n == 3) {
            this.abp(7376, n3);
        }
        if (n == 5) {
            this.wjg();
        }
        if (n == 1) {
            this.cold = -1.0f;
            this.xef();
        }
        if (n2 == 0) {
            this.fcq(n);
            SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
            if (sFPveMasteryConfig != null && sFPveMasteryConfig.isDevKillFeedback()) {
                this.cicg.aaa("[Mastery] " + qsz.eli(n) + " aura reaches you (level " + n3 + ", " + qta.bcv(qsz.alm(n, n3)) + "%).", SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY);
            }
        } else if (n3 == 0) {
            this.fcr(n);
            if (bl) {
                this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_AURA_NO_LONGER_REACHES", new nlg[]{new nmc(qsz.elj(n))}));
            }
        }
    }

    public float wjf() {
        int n = this.cojz[5];
        if (n > 0) {
            return qsz.alm(5, n);
        }
        return 0.0f;
    }

    private void wjg() {
        if (this.cicg.axi() != null) {
            cuq.aap(this.cicg.axi());
        }
    }

    private void bxf(boolean bl) {
        int[] nArray = qsz.xcu();
        for (int i = 0; i < nArray.length; ++i) {
            this.acq(nArray[i], bl);
        }
    }

    private void bxg(boolean bl) {
        this.cojy.tpf();
        this.bxf(bl);
    }

    private void alz(int n, int n2) {
        String string;
        boolean bl;
        boolean bl2 = n == 3;
        boolean bl3 = n == 2;
        boolean bl4 = n == 5;
        boolean bl5 = bl = n == 1;
        String string2 = bl2 ? "Vanguard" : (bl3 ? "Cutthroat" : (bl4 ? "Oracle" : (string = bl ? "Berserker" : "Deadeye")));
        String string3 = bl2 ? "vanguard" : (bl3 ? "cutthroat" : (bl4 ? "oracle" : (bl ? "berserker" : "deadeye")));
        cux cux2 = this.cicg.axi();
        int n3 = SFGamelogicInfo.sbv().arm(string + " Aura");
        if (cux2 == null || cux2.gvz() == null || n3 <= 0) {
            return;
        }
        if (n2 <= 0) {
            return;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(n2);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(354);
        azz2.aoz(n3);
        azz2.setSpecialEffectType(SFSpecialEffectConstants.ago((String)(bl2 ? "se_pe_mastery_aura" : "se_pe_mastery_aura_" + string3)));
        azz2.ack(0.0f);
        azz2.acm(0.0f);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(0);
        azz2.apa(1);
        cux2.gvz().aaa((azx)azz2);
        this.cidn = azz2.cik();
    }

    public void xel() {
        this.bty(true);
        this.xeo();
        this.wat();
        this.xdh();
        if (this.cokg != null) {
            this.colf = true;
        }
        this.xdd();
    }

    public void vvf() {
        int n;
        cux cux2 = this.cicg.axi();
        if (this.cidn != null) {
            boolean bl = cux2 != null && cux2.gvz() != null && cux2.gvz().ans() != null && cux2.gvz().ans().abq(this.cidn);
            this.bty(bl);
        }
        this.xeo();
        this.wat();
        this.xdh();
        long l = System.currentTimeMillis();
        boolean bl = this.cokg != null || this.colf;
        this.colf = false;
        this.xdd();
        if (bl && this.aah(1, l)) {
            this.xdc();
        }
        int n2 = this.emp(4114);
        int n3 = n = !this.cidl && n2 > 0 ? this.xcy() : -1;
        if (!this.cidl && n2 > 0 && n < 0) {
            this.clu("aura hour NOT restored: " + n2 + "s saved with no paid tier beside them");
        } else if (!this.cidl && n2 > 0) {
            this.cidl = true;
            this.cidm = l + (long)n2 * 1000L;
            this.cjvh = n2;
            this.cojx = n;
            this.als(4843, this.cojx + 1);
            this.clu("aura hour restored onto a fresh session: " + n2 + "s left at tier " + (this.cojx + 1));
        }
        int n4 = this.emp(4103);
        boolean bl2 = qsz.elt(n4);
        if (this.cidl && l < this.cidm && bl2 && !qsz.fbh(this.elv(n4))) {
            this.cojw = true;
            this.xep();
            return;
        }
        this.cojw = false;
        if (this.cidl && l < this.cidm && bl2) {
            this.alz(n4, (int)((this.cidm - l) / 1000L));
            this.xep();
            return;
        }
        this.cidl = false;
        this.cidm = 0L;
        this.cojx = -1;
        this.als(4114, 0);
        this.als(4843, 0);
        this.bxg(false);
    }

    private void bty(boolean bl) {
        if (this.cidn == null) {
            return;
        }
        if (bl && this.cicg.axi() != null && this.cicg.axi().gvz() != null) {
            this.cicg.axi().gvz().abh(this.cidn);
        }
        this.cidn = null;
    }

    private void fcp(int n) {
        this.fco(n);
        this.xep();
    }

    private void acr(int n, boolean bl) {
        this.cidl = false;
        this.cojw = false;
        this.cidm = 0L;
        this.cjvh = 0;
        this.cojx = -1;
        this.als(4114, 0);
        this.als(4843, 0);
        this.bty(bl);
        this.fco(n);
        this.xep();
    }

    private void xem() {
        int n = this.emp(4103);
        this.acr(n, true);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AURA_ENDED_PVP"));
    }

    private void aca(int n, int n2, int n3) {
        this.acr(n, true);
        this.clu(qsz.eli(n2) + " Aura ended: mastery level " + n3 + " below 2");
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_AURA_ENDED_LOCKED", new nlg[]{new nmc(qsz.elj(n2)), new nly(String.valueOf(2))}));
    }

    private void aoh(int n, int n2) {
        if (!this.cidl || !qsz.elt(n2)) {
            return;
        }
        long l = System.currentTimeMillis();
        int n3 = (int)((this.cidm - l) / 1000L);
        if (n3 <= 0) {
            return;
        }
        int n4 = this.elv(n2);
        if (!qsz.fbh(n4)) {
            this.aca(n, n2, n4);
            return;
        }
        this.bty(true);
        this.alz(n2, n3);
        this.cojw = false;
        this.fcp(n);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_AURA_FOLLOWS", new nlg[]{new nmc(qsz.elj(n2)), new nly(String.valueOf(Math.max(1, n3 / 60)))}));
    }

    private void fcq(int n) {
        if (this.coka[n] != null) {
            return;
        }
        if (this.cidl && n == this.emp(4103)) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        Object object = n == 3 ? "se_pe_mastery_aura_recipient" : "se_pe_mastery_aura_" + qta.eue(n) + "_recipient";
        int n2 = SFSpecialEffectConstants.ago((String)object);
        if (n2 <= 0) {
            return;
        }
        this.cokb[n] = this.xen();
        this.coka[n] = cux2.getMessageDelegator().azx(net.bpfx);
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n2;
        gsk2.hjp = this.coka[n];
        gsk2.TargetObjectGUID = cux2.gdz().getGUID();
        gsk2.TargetPosition = cux2.gdz().gav();
        gsk2.PowerRadius = qta.ety(cux2.getResourceType()) * colg[this.cokb[n]];
        gsk2.ajtk |= 0x40;
        cux2.getMessageDelegator().abd(gsk2);
    }

    private int xen() {
        for (int i = 0; i < colg.length; ++i) {
            boolean bl = false;
            for (int j = 1; j <= 7; ++j) {
                if (this.coka[j] == null || this.cokb[j] != i) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            return i;
        }
        return colg.length - 1;
    }

    private void acm(int n, String string) {
        int n2;
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        if (n > 0 && cux2.hah() != null && cux2.hah().gme() != null) {
            cux2.hah().gme().bfg(n);
        }
        if ((n2 = SFSpecialEffectConstants.ago(string)) <= 0) {
            return;
        }
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = n2;
        gsk2.hjp = cux2.getMessageDelegator().azx(net.bpfx);
        gsk2.TargetObjectGUID = cux2.gdz().getGUID();
        gsk2.TargetPosition = cux2.gdz().gav();
        cux2.getMessageDelegator().abd(gsk2);
    }

    private static String eue(int n) {
        if (n == 3) {
            return "vanguard";
        }
        if (n == 2) {
            return "cutthroat";
        }
        if (n == 5) {
            return "oracle";
        }
        if (n == 1) {
            return "berserker";
        }
        return "deadeye";
    }

    public void euf(int n) {
        this.wjh();
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        this.clyx = this.aaa(cux2.gdz().getGUID(), "se_pe_mastery_swap_" + qta.eue(n), cux2.gdz().gav());
    }

    public void wjh() {
        if (this.clyx == null) {
            return;
        }
        SFGUID sFGUID = this.clyx;
        this.clyx = null;
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        gsm gsm2 = (gsm)cux2.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        cux2.getMessageDelegator().abd(gsm2);
    }

    private void fcr(int n) {
        if (this.coka[n] == null) {
            return;
        }
        SFGUID sFGUID = this.coka[n];
        this.coka[n] = null;
        this.cokb[n] = 0;
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            return;
        }
        gsm gsm2 = (gsm)cux2.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        cux2.getMessageDelegator().abd(gsm2);
    }

    private void xeo() {
        for (int i = 1; i <= 7; ++i) {
            this.fcr(i);
        }
    }

    private void xep() {
        for (int i = 1; i <= 7; ++i) {
            if (this.cojz[i] > 0) {
                this.fcq(i);
                continue;
            }
            this.fcr(i);
        }
    }

    public void vkr() {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        int n = this.emp(4103);
        int n2 = qsz.elf(n) ? this.elv(n) : -1;
        this.aaa(cux2, ciex, ciey, cifd, n == 3 ? n2 : -1);
        this.aaa(cux2, ciez, cifa, cife, n == 2 ? n2 : -1);
        this.aaa(cux2, cifb, cifc, ciff, n == 7 ? n2 : -1);
        this.aaa(cux2, clzh, clzi, clzj, n == 5 ? n2 : -1);
        this.aaa(cux2, colh, coli, colj, n == 1 ? n2 : -1);
    }

    private void aaa(cux cux2, String[] stringArray, int[] nArray, float[] fArray, int n) {
        for (int i = 0; i < stringArray.length; ++i) {
            boolean bl;
            int n2 = SFGamelogicInfo.sbz().arm(stringArray[i]);
            if (n2 <= 0) continue;
            boolean bl2 = bl = n >= nArray[i];
            if (bl) {
                ((djf)cux2.had()).abq(n2, fArray[i]);
            }
            this.aaa(cux2, n2, !bl);
        }
    }

    private void aaa(cux cux2, int n, boolean bl) {
        if (cux2.had() == null || !cux2.had().bzh(n)) {
            return;
        }
        int n2 = SFSkillConstants.wdk;
    }

    private void xeq() {
        if (this.coln) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || !(cux2.had() instanceof djf)) {
            return;
        }
        this.coln = true;
        ((djf)cux2.had()).xgn();
    }

    private void xer() {
        if (this.colo) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        this.colo = true;
        ((djf)cux2.had()).xgp();
    }

    private void xes() {
        if (this.colp) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        this.colp = true;
        ((djf)cux2.had()).xgq();
    }

    private void xet() {
        if (this.colq || this.cicg.axi() == null || this.cicg.uvx() == null) {
            return;
        }
        this.colq = true;
        this.cicg.uvx().xhs();
        this.cicg.uvx().xhf();
    }

    private void xeu() {
        if (this.colm) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        this.colm = true;
        ((djf)cux2.had()).xgo();
    }

    private void xev() {
        if (this.coll) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        djf djf2 = (djf)cux2.had();
        for (int i = 0; i < clzk.length; ++i) {
            String[] stringArray = clzk[i];
            for (int j = 0; j < stringArray.length; ++j) {
                int n = SFGamelogicInfo.sbz().arm(stringArray[j]);
                if (n <= 0) continue;
                djf2.abq(n, colk[i][j]);
            }
        }
        this.coll = true;
        this.vkr();
    }

    private void xew() {
        this.clzg = false;
        this.coll = false;
        this.colm = false;
        this.coln = false;
        this.colo = false;
        this.colp = false;
        this.colq = false;
    }

    public void vks() {
        this.btz(true);
    }

    public void vkt() {
        this.btz(false);
    }

    private void btz(boolean bl) {
        int n;
        String string;
        String string2;
        boolean bl2;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return;
        }
        if (this.cidl && !bl) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AURA_ALREADY_UP"));
            return;
        }
        if (this.cidl) {
            this.acr(this.emp(4103), true);
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AURA_TOGGLED_OFF"));
            return;
        }
        if (this.aac(sFPveMasteryConfig)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AURA_IN_PVP"));
            return;
        }
        int n2 = this.emp(4103);
        boolean bl3 = n2 == 3;
        boolean bl4 = n2 == 2;
        boolean bl5 = n2 == 7;
        boolean bl6 = n2 == 5;
        boolean bl7 = bl2 = n2 == 1;
        if (!(bl3 || bl4 || bl5 || bl6 || bl2)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_AURA_NOT_BUILT"));
            return;
        }
        String string3 = bl3 ? "Vanguard" : (bl4 ? "Cutthroat" : (bl6 ? "Oracle" : (string2 = bl2 ? "Berserker" : "Deadeye")));
        String string4 = bl3 ? "vanguard" : (bl4 ? "cutthroat" : (bl6 ? "oracle" : (string = bl2 ? "berserker" : "deadeye")));
        String string5 = bl3 ? "NOTIFICATION_PVE_MASTERY_AURA_BLURB_VANGUARD" : (bl4 ? "NOTIFICATION_PVE_MASTERY_AURA_BLURB_CUTTHROAT" : (bl6 ? "NOTIFICATION_PVE_MASTERY_AURA_BLURB_ORACLE" : (bl2 ? "NOTIFICATION_PVE_MASTERY_AURA_BLURB_BERSERKER" : "NOTIFICATION_PVE_MASTERY_AURA_BLURB_DEADEYE")));
        int n3 = this.elv(n2);
        if (!qsz.fbh(n3)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_AURA_LOCKED", new nlg[]{new nmc(qsz.elj(n2)), new nly(String.valueOf(2)), new nly(String.valueOf(n3))}));
            this.clu(string2 + " Aura refused: mastery level " + n3 + " below 2");
            return;
        }
        int n4 = Math.max(0, this.aoc(n2, 5));
        int n5 = qta.aaa(sFPveMasteryConfig, n4);
        int n6 = this.emp(4112);
        if (n5 > 0 && n6 < n5) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_AURA_CANNOT_AFFORD", new nlg[]{new nly(String.valueOf(n4 + 1)), new nly(String.valueOf(n5)), new nly(String.valueOf(n6))}));
            this.clu(string2 + " Aura refused: essence " + n6 + " below cost " + n5 + " at tier " + (n4 + 1));
            return;
        }
        if (n5 > 0) {
            this.als(4112, n6 - n5);
        }
        this.clu(string2 + " Aura lit at tier " + (n4 + 1) + ", essence " + n6 + " -> " + (n6 - n5));
        this.cojx = n4;
        this.cidl = true;
        this.cojw = false;
        if (this.cicg != null && this.cicg.uvx() != null) {
            this.cicg.uvx().xie();
        }
        if ((n = 3600 + Math.round(60.0f * this.fby(11))) < 1) {
            n = 3600;
        }
        this.cidm = System.currentTimeMillis() + (long)n * 1000L;
        this.als(4114, n);
        this.als(4843, n4 + 1);
        this.cjvh = n;
        this.fcr(n2);
        this.alz(n2, 3600);
        this.acm(83886246, "se_pe_mastery_aura_ignite_" + string);
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_AURA_IGNITED", new nlg[]{new nmc(qsz.elj(n2)), new nly(String.valueOf(n4 + 1)), new nly(String.valueOf(n5)), new nmc(string5)}));
    }

    public boolean wji() {
        if (this.cicg.axp() == null || this.emp(4103) != 5) {
            return false;
        }
        return this.wja();
    }

    public boolean xex() {
        if (this.chn("Healing Ward")) {
            return false;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig != null && this.aac(sFPveMasteryConfig)) {
            this.cge("healing ward: refused, marked by PvP combat");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_HEALING_WARD_PVP"));
            return false;
        }
        if (this.eto(SFSkillConstants.copy) <= 0.0f) {
            this.cge("healing ward: refused, Benediction is not paying (level " + this.aob(5, 3) + ")");
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_HEALING_WARD_LOCKED"));
            return false;
        }
        this.cge("healing ward: placing, Benediction +" + Math.round(this.eto(SFSkillConstants.copy) * 100.0f) + "%");
        return true;
    }

    public float wjj() {
        return qsz.fba(this.fbl(5));
    }

    public void aao(SFGUID sFGUID, SFVector3 sFVector3) {
        this.aac(sFGUID, sFVector3, false);
    }

    public void aac(SFGUID sFGUID, SFVector3 sFVector3, boolean bl) {
        this.clyr = sFGUID;
        this.cge("sanctuary: placed at " + String.valueOf(sFVector3));
        this.anb(sFVector3);
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig != null && this.aac(sFPveMasteryConfig)) {
            this.wjp();
            return;
        }
        if (!this.aah(5, System.currentTimeMillis())) {
            this.clu("Sanctuary dome " + String.valueOf(sFGUID) + " started with no open Oracle window - stopped");
            this.wjp();
            return;
        }
        if (!bl) {
            this.aac(sFVector3, null, -1);
        }
    }

    public void aaa(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, int n) {
        if (sFGUID == null || this.clyr == null || !this.clyr.equals(sFGUID)) {
            return;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig != null && this.aac(sFPveMasteryConfig)) {
            return;
        }
        if (!this.aah(5, System.currentTimeMillis())) {
            return;
        }
        this.aac(sFVector3, sFGUID2, n);
    }

    public void aar(SFGUID sFGUID, SFVector3 sFVector3) {
        if (sFGUID == null || sFVector3 == null || this.clyr == null || !this.clyr.equals(sFGUID) || this.cojv == null) {
            return;
        }
        this.anb(sFVector3);
    }

    private void aac(SFVector3 sFVector3, SFGUID sFGUID, int n) {
        cux cux2 = this.cicg.axi();
        long l = this.cidj - System.currentTimeMillis();
        int n2 = rmz.clw("se_pe_mastery_sanctuary_dome");
        if (cux2 == null || cux2.getMessageDelegator() == null || sFVector3 == null || n2 <= 0 || l <= 0L) {
            return;
        }
        gsk gsk2 = (gsk)cux2.getMessageDelegator().aap(13057, cux2.getGUID(), net.bpfx);
        if (gsk2 == null) {
            return;
        }
        gsk2.SpecialEffectType = n2;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = sFGUID != null ? sFGUID : net.bpgj;
        gsk2.TargetResourceType = sFGUID != null ? n : SFResourceConstants.ulj;
        gsk2.TargetPosition = new SFVector3(sFVector3);
        gsk2.SourcePosition = new SFVector3(sFVector3);
        gsk2.setDuration((float)l / 1000.0f);
        gsk2.ctm(42);
        cux2.getMessageDelegator().abd(gsk2);
        this.clu("Sanctuary dome visual at " + String.valueOf(sFVector3) + " for " + (float)l / 1000.0f + " s");
    }

    public void wjk() {
        if (this.clyr == null && this.cidj == 0L) {
            return;
        }
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_SANCTUARY_REFUSED"));
        this.vkf();
        this.wjp();
    }

    public void amn(SFVector3 sFVector3) {
        if (sFVector3 != null) {
            this.clyt = new SFVector3(sFVector3);
        }
        this.clys = System.currentTimeMillis() + 3000L;
        this.wjl();
    }

    private void wjl() {
        if (!this.clyu.isEmpty()) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gvz() == null) {
            return;
        }
        for (int i = 0; i < qsz.clxv.length; ++i) {
            int n = SFGamelogicInfo.sbv().arm(qsz.clxv[i]);
            if (n <= 0) continue;
            azz azz2 = new azz();
            azz2.aiu(cux2.getMessageDelegator().kbu());
            azz2.abc(-2.0);
            azz2.aou(1);
            azz2.aov(0);
            azz2.aow(0);
            azz2.acl(0.0f);
            azz2.aot(354);
            azz2.aoz(n);
            azz2.ack(0.0f);
            azz2.acm(0.0f);
            azz2.aiv(cux2.getGUID());
            azz2.aox(cux2.getResourceType());
            azz2.aoy(0);
            azz2.apa(1);
            cux2.gvz().aaa((azx)azz2);
            this.clyu.add(azz2.cik());
        }
        if (this.clyv == null && cux2.gdz() != null) {
            this.clyv = this.aaa(cux2.gdz().getGUID(), "se_pe_mastery_sanctuary_heal_loop", this.clyt != null ? this.clyt : cux2.gdz().gav());
        }
    }

    private void wjm() {
        cux cux2 = this.cicg.axi();
        if (!this.clyu.isEmpty()) {
            if (cux2 != null && cux2.gvz() != null) {
                int n = this.clyu.size();
                for (int i = 0; i < n; ++i) {
                    cux2.gvz().abh((SFGUID)this.clyu.get(i));
                }
            }
            this.clyu.clear();
        }
        if (this.clyv != null) {
            this.btq(this.clyv);
            this.clyv = null;
        }
        this.clys = 0L;
        this.clyt = null;
    }

    private void btq(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        gsm gsm2 = (gsm)cux2.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        cux2.getMessageDelegator().abd(gsm2);
    }

    public int eug(int n) {
        if (bsb.clwx <= 0 || SFSkillConstants.clzn <= 0 || n != SFSkillConstants.clzn) {
            return 0;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.aac(sFPveMasteryConfig) || this.vjk() != 5) {
            return 0;
        }
        if (!this.abb(this.cicg.axi())) {
            return 0;
        }
        return this.wjn() > 0.0f ? bsb.clwx : 0;
    }

    public int euh(int n) {
        if (!qsz.etp(n)) {
            return 0;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.aac(sFPveMasteryConfig) || this.vjk() != 5) {
            return 0;
        }
        if (!this.abb(this.cicg.axi())) {
            return 0;
        }
        int n2 = this.fce(this.elv(5));
        if (n2 <= 0) {
            return 0;
        }
        int n3 = SFGamelogicInfo.sbv().arm(qsz.clyf[n2 - 1]);
        return n3 > 0 ? n3 : 0;
    }

    public int ett(int n) {
        if (this.euh(n) <= 0) {
            return 0;
        }
        return qsz.ett(this.aob(5, 1));
    }

    public float etn(int n) {
        if (n <= 0 || n != SFSkillConstants.clzr) {
            return 0.0f;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.aac(sFPveMasteryConfig) || this.vjk() != 5) {
            return 0.0f;
        }
        if (!this.abb(this.cicg.axi())) {
            return 0.0f;
        }
        return qsz.etn(this.aob(5, 2));
    }

    public float aai(int n, int n2, float f) {
        float f2;
        if (f <= 0.0f) {
            return f;
        }
        if (n2 == 352 && this.etn(n) > 0.0f) {
            return 0.0f;
        }
        if (n2 == 384 && (f2 = this.eui(n)) > 0.0f) {
            return f * (1.0f + f2);
        }
        if (n2 == 400 && (f2 = this.fay(n)) > 0.0f) {
            return f * (1.0f - f2);
        }
        return f;
    }

    public float fay(int n) {
        if (!SFSkillConstants.emv(n)) {
            return 0.0f;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.aac(sFPveMasteryConfig) || this.vjk() != 7) {
            return 0.0f;
        }
        return qsz.fay(this.aob(7, 2));
    }

    public boolean abt(int n, float f) {
        if (f <= 0.0f) {
            return false;
        }
        float f2 = this.etn(n);
        if (f2 <= 0.0f) {
            return false;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null) {
            return false;
        }
        int n2 = SFGamelogicInfo.sbv().arm("Health Bonus");
        if (n2 <= 0) {
            nhv.aav(5, "SFPveMasteryManager", "applyBindingHeal() effect 'Health Bonus' is missing - paying the cost as normal");
            return false;
        }
        azz azz2 = new azz();
        azz2.aiu(cux2.getMessageDelegator().kbu());
        azz2.abc(-3.0);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.aot(352);
        azz2.aoz(n2);
        azz2.ack(f * f2);
        azz2.acm(f * f2);
        azz2.aiv(cux2.getGUID());
        azz2.aox(cux2.getResourceType());
        azz2.aoy(n);
        this.aab(cux2.getGUID(), azz2, null);
        return true;
    }

    public float eto(int n) {
        if (n <= 0 || n != SFSkillConstants.clzq && n != SFSkillConstants.copy) {
            return 0.0f;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || this.aac(sFPveMasteryConfig) || this.vjk() != 5) {
            return 0.0f;
        }
        if (!this.abb(this.cicg.axi())) {
            return 0.0f;
        }
        return qsz.eto(this.aob(5, 3));
    }

    public float eui(int n) {
        return this.eto(n) * 1.0f;
    }

    public float wjn() {
        float f = qsz.etm(this.aob(5, 0));
        if (f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(1.0f, f + this.xdz());
    }

    private void adv(long l) {
        if (this.clyu.isEmpty() && this.clyv == null) {
            return;
        }
        if (l >= this.clys) {
            this.wjm();
            return;
        }
        if (this.clyt == null) {
            return;
        }
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        if (SFVector3.distance(cux2.gdz().gav(), this.clyt) > qsz.wit()) {
            this.wjm();
        }
    }

    public void amo(SFVector3 sFVector3) {
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.gdz() == null) {
            return;
        }
        SFVector3 sFVector32 = this.aaz(sFVector3, cux2.gdz().gav());
        if (sFVector32 != null && rmz.xez()) {
            rmz.aac(cux2.getMessageDelegator(), cux2.getGUID(), sFVector32);
            return;
        }
        this.aaa(cux2.gdz().getGUID(), "se_pe_mastery_sanctuary_absorb", sFVector32 != null ? sFVector32 : cux2.gdz().gav());
    }

    private SFVector3 aaz(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null || sFVector32 == null || this.clyt == null) {
            return null;
        }
        float f = qsz.wit();
        if (f <= 0.0f) {
            return null;
        }
        float f2 = sFVector32.x - sFVector3.x;
        float f3 = sFVector32.y - sFVector3.y;
        float f4 = sFVector32.z - sFVector3.z;
        float f5 = sFVector3.x - this.clyt.x;
        float f6 = sFVector3.y - this.clyt.y;
        float f7 = sFVector3.z - this.clyt.z;
        float f8 = f2 * f2 + f3 * f3 + f4 * f4;
        float f9 = f5 * f5 + f6 * f6 + f7 * f7 - f * f;
        if (f8 <= 0.0f || f9 <= 0.0f) {
            return null;
        }
        float f10 = 2.0f * (f5 * f2 + f6 * f3 + f7 * f4);
        float f11 = f10 * f10 - 4.0f * f8 * f9;
        if (f11 < 0.0f) {
            return null;
        }
        float f12 = (float)(((double)(-f10) - Math.sqrt(f11)) / (double)(2.0f * f8));
        if (f12 < 0.0f || f12 > 1.0f) {
            return null;
        }
        return new SFVector3(sFVector3.x + f2 * f12, sFVector3.y + f3 * f12, sFVector3.z + f4 * f12);
    }

    public boolean ana(SFVector3 sFVector3) {
        return sFVector3 != null && this.clyt != null && SFVector3.distance(sFVector3, this.clyt) <= qsz.wit();
    }

    private void anb(SFVector3 sFVector3) {
        this.xey();
        int n = rmz.clw("se_pe_mastery_sanctuary_zone");
        if (n <= 0 || sFVector3 == null || this.cicg.getMessageDelegator() == null) {
            return;
        }
        gsk gsk2 = (gsk)this.cicg.getMessageDelegator().aap(13057, this.cicg.getGUID(), net.bpfx);
        if (gsk2 == null) {
            return;
        }
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.cicg.getMessageDelegator().azx(net.bpfx);
        gsk2.TargetObjectGUID = net.bpgj;
        gsk2.TargetResourceType = SFResourceConstants.ulj;
        gsk2.TargetPosition = new SFVector3(sFVector3);
        gsk2.SourceObjectGUID = null;
        gsk2.SourcePosition = new SFVector3(sFVector3);
        gsk2.abu(1.0f);
        gsk2.setPowerRadius(qsz.wit());
        gsk2.setDuration(-2.0);
        gsk2.ctm(58);
        this.cicg.getMessageDelegator().abd(gsk2);
        this.cojv = gsk2.hjp;
        this.cge("sanctuary: zone marker " + String.valueOf(this.cojv) + " at " + String.valueOf(sFVector3));
    }

    private void xey() {
        SFGUID sFGUID = this.cojv;
        this.cojv = null;
        if (sFGUID == null || this.cicg.getMessageDelegator() == null) {
            return;
        }
        gsm gsm2 = (gsm)this.cicg.getMessageDelegator().aap(13058, this.cicg.getGUID(), net.bpfx);
        if (gsm2 == null) {
            return;
        }
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.cicg.getMessageDelegator().abd(gsm2);
    }

    public boolean wjo() {
        return System.currentTimeMillis() < this.clys;
    }

    private void wjp() {
        this.xey();
        if (this.clyr == null) {
            return;
        }
        SFGUID sFGUID = this.clyr;
        this.clyr = null;
        cux cux2 = this.cicg.axi();
        if (cux2 == null || cux2.getMessageDelegator() == null) {
            return;
        }
        fop fop2 = (fop)cux2.getMessageDelegator().aap(9218, cux2.getGUID(), sFGUID);
        cux2.getMessageDelegator().abd(fop2);
    }

    public boolean wav() {
        if (this.cicg.axp() == null || this.emp(4103) != 3) {
            return false;
        }
        if (!this.wja()) {
            return false;
        }
        this.cge("unbroken line: accepted - the area sub-skill marks everything in radius");
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_UNBROKEN_TAUNTED"));
        return true;
    }

    public float waw() {
        if (this.emp(4103) != 3) {
            return 0.0f;
        }
        int n = this.elv(3);
        int n2 = qsz.abl(3, 0, this.aby(3, 0, n));
        return 7.5f * (1.0f + 0.1875f * (float)n2) + this.xdw();
    }

    public boolean wax() {
        long l;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            return false;
        }
        if (this.cgf("Provoke")) {
            return false;
        }
        if (this.emp(4103) != 3) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_TAUNT_NOT_BUILT"));
            return false;
        }
        int n = this.elv(3);
        if (n < qsz.ali(3, 0)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_PROVOKE_LEVEL_LOCKED", new nlg[]{new nly(String.valueOf(qsz.ali(3, 0))), new nly(String.valueOf(n))}));
            return false;
        }
        if (this.aac(sFPveMasteryConfig)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_TAUNT_PVP_SEALED"));
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (l2 - this.cicn < (l = 15000L)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_TAUNT_COOLDOWN", new nlg[]{new nly(String.valueOf((this.cicn + l - l2) / 1000L))}));
            return false;
        }
        this.cicn = l2;
        this.acm(83886255, "se_pe_mastery_provoke");
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_PROVOKE_TAUNTED"));
        this.cge("provoke: accepted - the area sub-skill marks whatever is in radius, on whatever node it lives");
        return true;
    }

    public void vku() {
        this.wax();
    }

    public void vkv() {
        this.cico = System.currentTimeMillis();
        this.aey(this.cico);
        this.acm(0, "se_pe_mastery_rain_of_arrows");
    }

    public void vkw() {
        long l;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || this.cicg.axp() == null) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_SYSTEM_DISABLED"));
            return;
        }
        if (this.aac(sFPveMasteryConfig)) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_ABILITIES_PVP_SEALED"));
            return;
        }
        long l2 = System.currentTimeMillis();
        if (l2 - this.cico < (l = (long)(qsz.ciac * 1000.0f))) {
            this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_RAIN_COOLDOWN", new nlg[]{new nly(String.valueOf((this.cico + l - l2) / 1000L))}));
            return;
        }
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmc("NOTIFICATION_PVE_MASTERY_RAIN_READY"));
        this.vkv();
    }

    private void vkx() {
        if (this.cidj == 0L) {
            return;
        }
        if (System.currentTimeMillis() >= this.cidj) {
            this.vkl();
            return;
        }
        String string = this.fcn(this.cojt);
        this.xda();
        this.abp(7312, 0.0f);
        this.wjp();
        if (this.cidk != null && this.cicg.axi() != null && this.cicg.axi().gvz() != null) {
            this.cicg.axi().gvz().abh(this.cidk);
            this.cidk = null;
        }
        this.cicg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_MASTERY, new nmd("NOTIFICATION_PVE_MASTERY_CAPSTONE_COLLAPSES_PVP", new nlg[]{new nly(string)}));
    }

    private String emn(int n) {
        if (n >= 3600) {
            return n / 3600 + "h " + n % 3600 / 60 + "m";
        }
        if (n >= 60) {
            return n / 60 + "m";
        }
        return n + "s";
    }

    private afu emo(int n) {
        afq afq2 = this.cicg.axp();
        if (afq2 == null) {
            return null;
        }
        afu afu2 = afq2.adb(n);
        if (afu2 == null) {
            afu2 = new afu();
            afu2.setType(n);
            afq2.aab(afu2);
        }
        return afu2;
    }

    private String fcs(int n) {
        afq afq2 = this.cicg.axp();
        if (afq2 == null) {
            return null;
        }
        agi agi2 = afq2.adl(n);
        return agi2 == null ? null : agi2.aqc();
    }

    private void acz(int n, String string) {
        agi agi2 = this.fct(n);
        if (agi2 == null) {
            return;
        }
        agi2.ach(string);
        this.fcu(n);
    }

    private agi fct(int n) {
        afq afq2 = this.cicg.axp();
        if (afq2 == null) {
            return null;
        }
        agi agi2 = afq2.adl(n);
        if (agi2 == null) {
            agi2 = new agi();
            agi2.setType(n);
            afq2.aab(agi2);
        }
        return agi2;
    }

    private void fcu(int n) {
        String string;
        afo afo2 = this.vjq();
        if (afo2 == null) {
            return;
        }
        agi agi2 = afo2.adl(n);
        if (agi2 == null) {
            agi2 = new agi();
            agi2.setType(n);
            afo2.aab(agi2);
        }
        agi2.ach((string = this.fcs(n)) == null ? "" : string);
    }

    private int emp(int n) {
        afq afq2 = this.cicg.axp();
        if (afq2 == null) {
            return 0;
        }
        afx afx2 = afq2.adi(n);
        return afx2 == null ? 0 : afx2.aop();
    }

    private void als(int n, int n2) {
        afx afx2 = this.emq(n);
        if (afx2 != null) {
            afx2.aet(n2);
        }
        this.ely(n);
    }

    private afx emq(int n) {
        afq afq2 = this.cicg.axp();
        if (afq2 == null) {
            return null;
        }
        afx afx2 = afq2.adi(n);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(n);
            afq2.aab(afx2);
        }
        return afx2;
    }
}

