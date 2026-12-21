// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler$Area;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler$LocationTransition;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;

public class SFAlignmentHandler {
    private nhw abk = new nhw("SFAlignmentHandler");
    private boolean czj = false;
    public static final int czk = 1;
    public static final int czl = 2;
    public static final int czm = 3;
    public static final int czn = 4;
    public static final int czo = 5;
    public static final int czp = 6;
    public static final int czq = 7;
    public static final int czr = 8;
    public static final int czs = 9;
    public static final int czt = 10;
    public static final int czu = 11;
    public static final int czv = 12;
    private static double czw = 30.0;
    private static double czx = 120.0;
    private static double czy = 30.0;
    private static double czz = 7.0;
    private static double daa = 5.0;
    private static double dab = 10.0;
    private static double dac = 20.0;
    private static float dad = -0.001f;
    private static float dae = 0.001f;
    private final long daf = 1200000L;
    private long dag = 604800000L;
    private int dah = 0;
    private final aiq dai;
    private double daj = 0.0;
    private int dak = 200;
    private float dal = 0.0f;
    private boolean dam = false;
    private boolean dan = false;
    private SFGUID dao;
    private int dap = 0;
    private double auw = 0.0;
    private SFGUID daq = null;
    private final List dar;
    private final List das;
    private boolean dat = true;
    private boolean dau = false;
    private final agl dav;
    private final agl daw;
    private final Map dax;
    private final Map day;
    private final Map daz;
    private final Map dba;
    private SFGamelogicInfo$TileRating dbb;
    private SFGamelogicInfo$TileRating dbc;
    private SFDarkfallConstants$PvpFlag dbd = SFDarkfallConstants$PvpFlag.red;
    private HashSet dbe = new HashSet();

    public boolean isLawful() {
        if (this.dai.axp() != null) {
            return this.dai.axp().ada(11120);
        }
        return this.czj;
    }

    public void aab(SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag) {
        if (this.dbd == sFDarkfallConstants$PvpFlag) {
            return;
        }
        this.dbd = sFDarkfallConstants$PvpFlag;
        this.abk.brm("notifyPvpFlagChanged() pvpFlag changed to=" + String.valueOf((Object)this.dbd));
        this.ard();
    }

    public SFAlignmentHandler(aiq aiq2) {
        this.dai = aiq2;
        this.dav = new agl(this);
        this.daw = new agl(this);
        this.dar = ner.rzo();
        this.das = ner.rzo();
        this.dax = ner.rzk();
        this.day = ner.rzk();
        this.daz = ner.rzk();
        this.dba = ner.rzk();
        this.ard();
    }

    public int aqf() {
        return this.dak;
    }

    public float aqg() {
        return this.dal;
    }

    private boolean aqh() {
        return this.dak < 0;
    }

    private boolean aqi() {
        return this.dak < 0;
    }

    private boolean aqj() {
        return !this.aqh();
    }

    private boolean aqk() {
        return this.dak == 1000;
    }

    private boolean aql() {
        return this.dak == -1000;
    }

    public agl aqm() {
        return this.daw;
    }

    @Deprecated
    public void aqn() {
    }

    @Deprecated
    public void aqo() {
    }

    public void abu(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
    }

    public void aaa(emj emj2) {
        nhv.acv(this.getClass().getSimpleName(), "handleClanAllianceKill() : player has killed a clan or ally member");
    }

    public void aab(emj emj2) {
        if (emj2.afox == this.dao) {
            return;
        }
        if (this.aql()) {
            return;
        }
        this.dan = emj2.afov;
        this.dao = emj2.afox;
        this.aam(emj2.afow);
        this.dan = false;
    }

    public void aad(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        boolean bl;
        this.dbc = this.dbb;
        this.dbb = sFGamelogicInfo$TileRating;
        boolean bl2 = bl = this.daw.dbk || this.daw.dbj;
        if (this.dbc != this.dbb || bl) {
            this.dai.bbh().aaa(this.dbc, this.dbb, bl);
        }
    }

    public void acf(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.Lawless;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void acg(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.Capital;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void ach(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.Capital;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void aci(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.Lawful;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void acj(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.LawfulDungeon;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void ack(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.Lesser;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void acl(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.LawlessDungeon;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void acm(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.Lawful;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void acn(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.LawfulPlayerCity;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void aco(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.LawlessPlayerCity;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void acp(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.LawfulVillage;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void acq(boolean bl) {
        this.daw.dbi = SFAlignmentHandler$Area.LawlessVillage;
        this.daw.dbi.setWelcome(bl);
        if (this.daj <= 0.0) {
            this.aqx();
        }
    }

    public void aqp() {
        this.dav.aaa(this.daw);
        this.dat = true;
    }

    public void aqq() {
        this.dat = false;
        this.daw.dbk = true;
        if (this.daj <= 0.0) {
            this.daj = daa;
        }
    }

    public void aqr() {
        this.dav.aaa(this.daw);
        this.dau = true;
        if (this.dai == null) {
            return;
        }
        ait ait2 = this.dai.bbh();
        if (ait2 != null) {
            ait2.bbx();
        }
        if (this.dai.ayx() != null) {
            this.dai.ayx().wlp();
        }
    }

    public void aqs() {
        this.dau = false;
        this.daw.dbj = true;
        if (this.daj <= 0.0) {
            this.daj = daa;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        this.aqu();
        if (this.dat || this.dau) {
            return;
        }
        if (this.daj > 0.0) {
            this.daj -= sFGameTime.FrameTime;
            if (this.daj <= 0.0) {
                this.aqx();
            }
        }
        if (!this.dar.isEmpty()) {
            Iterator iterator = this.dar.iterator();
            while (iterator.hasNext()) {
                if (!(((agk)iterator.next()).dbh + czz < sFGameTime.TotalTime)) continue;
                iterator.remove();
            }
        }
    }

    public void aao(int n, int n2) {
        if (n > 1000) {
            nhv.aav(5, this.getClass().getSimpleName(), "setInitialAlignment() : Alignment for '" + this.dai.awb() + "' " + String.valueOf(this.dai.getGUID()) + " is too high!... Alignment = " + n);
            n = 1000;
        } else if (n < -1000) {
            nhv.aav(5, this.getClass().getSimpleName(), "setInitialAlignment() : Alignment for '" + this.dai.awb() + "' " + String.valueOf(this.dai.getGUID()) + " is too low!... Alignment = " + n);
            n = -1000;
        }
        this.dak = n;
        this.dbd = SFDarkfallConstants$PvpFlag.getFlag(n2);
        this.ard();
        this.aqw();
        if (this.dai.auz() == null || this.dai.auz().equals(net.boys)) {
            return;
        }
        if (this.dai.getMessageDelegator() == null) {
            return;
        }
        fbc fbc2 = (fbc)this.dai.getMessageDelegator().aap(13900, this.dai.getGUID(), this.dai.auz());
        fbc2.dak = this.dak;
        this.dai.getMessageDelegator().abd(fbc2);
    }

    public void aqt() {
        boolean bl = this.aqh();
        this.dam = true;
        this.afa(20);
        if (bl && this.aqj() && (this.daw.dbi == SFAlignmentHandler$Area.Lawless || this.daw.dbi == SFAlignmentHandler$Area.LawlessDungeon)) {
            if (this.dai.azx().isGM() && this.arf()) {
                return;
            }
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA_AFTER_PRAYING, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA_AFTER_PRAYING_FLUFF, 20);
        }
        this.dam = false;
    }

    private void aqu() {
        long l;
        if (this.dbd.isLawless()) {
            return;
        }
        long l2 = System.currentTimeMillis() - this.dai.awh();
        if (l2 >= 1200000L) {
            this.dan = true;
            this.afa(1);
            this.dai.aab(System.currentTimeMillis());
            this.dan = false;
        }
        if ((l = System.currentTimeMillis() - this.dai.awi()) >= this.dag) {
            afx afx2;
            if (this.dai.awj() > 0) {
                this.dai.age(this.dai.awj() - 1);
            }
            if (this.dai.axp() != null && (afx2 = this.dai.axp().adi(4101)) != null) {
                afx2.aet(this.dai.awj());
            }
            this.dai.aac(System.currentTimeMillis());
        }
    }

    public void aqv() {
        if (this.dak >= 0) {
            return;
        }
        this.dan = true;
        this.afa(0 - this.dak);
        this.dan = false;
    }

    private void afa(int n) {
        if (n >= 0 && !this.dam && !this.dan) {
            nhv.aav(5, this.getClass().getSimpleName(), "modifyAlignment() : Positive alignment modification message received for '" + this.dai.awb() + "' " + String.valueOf(this.dai.getGUID()) + ", but it is not from a temple, or AI!");
            assert (false);
            return;
        }
        if (n == 0) {
            return;
        }
        int n2 = this.dak + n;
        if (n2 > 1000) {
            n2 = 1000;
        } else if (n2 < -1000) {
            n2 = -1000;
        }
        if (SFGamelogicServerStatus.atr().ats()) {
            this.dai.dqj.afb(n2);
        }
        this.afb(n2);
    }

    private void aam(float f) {
        this.dal += f;
        while (this.dal > 1.0f) {
            this.afa(1);
            this.dal -= 1.0f;
        }
    }

    private void afb(int n) {
        boolean bl;
        if (this.dak == n) {
            return;
        }
        boolean bl2 = this.aqj();
        boolean bl3 = n < this.dak;
        boolean bl4 = this.aqk();
        boolean bl5 = this.aql();
        boolean bl6 = n >= 1000;
        boolean bl7 = bl = n <= -1000;
        if (bl3) {
            this.dai.awk();
            this.dai.aaa(System.currentTimeMillis());
            this.dai.aab(System.currentTimeMillis());
        }
        if (this.dak > n && bl4 || this.dak < n && bl5) {
            this.dai.aad(0L);
        } else if (this.dak < n && bl6 || this.dak > n && bl) {
            long l = this.dai.getMessageDelegator().kbz().getTimeInMillis();
            this.dai.aad(l);
        }
        this.dak = n;
        this.aqw();
        if (this.dai.axi() != null) {
            this.dai.axi().gvx().aam(1296, this.dak);
        }
        if (bl2 && this.aqh()) {
            this.dar.clear();
            this.ard();
        } else if (!bl2 && this.aqj()) {
            this.dar.clear();
            this.daw.dbk = true;
            this.aqx();
            this.ard();
        } else if (this.aqj() && bl3) {
            this.dar.clear();
        }
        this.dai.bbe();
        if (this.dai.auz() == null || this.dai.auz().equals(net.boys)) {
            return;
        }
        fbc fbc2 = (fbc)this.dai.getMessageDelegator().aap(13900, this.dai.getGUID(), this.dai.auz());
        fbc2.dak = n;
        this.dai.getMessageDelegator().abd(fbc2);
    }

    private void aqw() {
        int n = this.dai.azk().ath("saint");
        int n2 = this.dai.azk().ath("villain");
        if (this.dak == 1000) {
            this.dai.aaa((Integer)n, "Saint");
            this.dai.aae((Integer)n2);
            if (this.dai.awd() == n2) {
                this.dai.agd(n);
            }
        } else if (this.dak == -1000) {
            this.dai.aaa((Integer)n2, "Villain");
            this.dai.aae((Integer)n);
            if (this.dai.awd() == n) {
                this.dai.agd(n2);
            }
        } else {
            if (this.dai.awd() == n || this.dai.awd() == n2) {
                this.dai.agd(0);
            }
            this.dai.aae((Integer)n);
            this.dai.aae((Integer)n2);
        }
    }

    private void aqx() {
        if (this.daw.equals(this.dav)) {
            return;
        }
        if (this.aqh() || this.dbd.isLawless()) {
            this.aqy();
        } else if (this.dai.ayv()) {
            this.aqz();
        } else {
            this.ara();
        }
        this.dav.aaa(this.daw);
    }

    private void aqy() {
        if (this.daw.dbk || this.daw.dbj) {
            switch (this.daw.dbi.ordinal()) {
                case 2: 
                case 9: {
                    if (this.daw.dbi.isWelcome()) {
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                        break;
                    }
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME);
                    break;
                }
                case 3: 
                case 8: {
                    if (this.daw.dbi.isWelcome()) {
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_VILLAGE);
                        break;
                    }
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_VILLAGE);
                    break;
                }
                case 6: 
                case 7: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA);
                    break;
                }
                default: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA);
                }
            }
            return;
        }
        SFAlignmentHandler$LocationTransition sFAlignmentHandler$LocationTransition = this.dav.aab(this.daw);
        if (sFAlignmentHandler$LocationTransition == null) {
            return;
        }
        switch (this.daw.dbi.ordinal()) {
            case 2: 
            case 9: {
                if (this.daw.dbi.isWelcome()) {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF);
                    break;
                }
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                break;
            }
            case 3: 
            case 8: {
                if (this.daw.dbi.isWelcome()) {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_VILLAGE_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_VILLAGE_AREA_FLUFF);
                    break;
                }
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_VILLAGE_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWLESS_VILLAGE_AREA_FLUFF);
            }
        }
        switch (sFAlignmentHandler$LocationTransition.ordinal()) {
            case 0: 
            case 3: {
                break;
            }
            case 1: 
            case 7: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWLESS_AREA_FLUFF);
                break;
            }
            case 5: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA);
                break;
            }
            case 2: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_AREA_FLUFF);
                break;
            }
            case 4: 
            case 6: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_CAPITAL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_RED_ENTERING_LAWFUL_AREA_FLUFF);
            }
        }
    }

    private void aqz() {
        if (this.daw.dbk || this.daw.dbj) {
            switch (this.daw.dbi.ordinal()) {
                case 2: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                    break;
                }
                case 9: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                    break;
                }
                case 8: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_VILLAGE);
                    break;
                }
                case 3: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_VILLAGE, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_VILLAGE_AREA_FLUFF);
                    break;
                }
                case 6: 
                case 7: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_AREA_FLUFF);
                    break;
                }
                case 0: 
                case 1: 
                case 4: 
                case 5: {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA);
                }
            }
            return;
        }
        switch (this.daw.dbi.ordinal()) {
            case 3: 
            case 8: {
                if (this.daw.dbi.isWelcome()) {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_VILLAGE);
                    break;
                }
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_VILLAGE, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_VILLAGE_AREA_FLUFF);
                break;
            }
            case 2: {
                if (this.daw.dbi.isWelcome()) {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME_FLUFF, (int)czx);
                    break;
                }
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
                break;
            }
            case 9: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF);
            }
        }
        SFAlignmentHandler$LocationTransition sFAlignmentHandler$LocationTransition = this.dav.aab(this.daw);
        if (sFAlignmentHandler$LocationTransition == null) {
            return;
        }
        switch (sFAlignmentHandler$LocationTransition.ordinal()) {
            case 0: 
            case 3: {
                break;
            }
            case 1: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWLESS_AREA_FLUFF);
                break;
            }
            case 2: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ROGUE_ENTERING_LAWFUL_AREA_FLUFF, 120);
            }
        }
    }

    private void ara() {
        if (this.daw.dbk || this.daw.dbj) {
            this.arc();
        } else {
            this.arb();
        }
    }

    private void arb() {
        SFAlignmentHandler$LocationTransition sFAlignmentHandler$LocationTransition = this.dav.aab(this.daw);
        if (sFAlignmentHandler$LocationTransition == null) {
            return;
        }
        switch (sFAlignmentHandler$LocationTransition.ordinal()) {
            case 0: {
                switch (this.daw.dbi.ordinal()) {
                    case 3: {
                        if (this.daw.dbi.isWelcome()) {
                            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_VILLAGE_AREA);
                            break;
                        }
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_VILLAGE_AREA);
                        break;
                    }
                    case 2: {
                        if (this.daw.dbi.isWelcome()) {
                            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                            break;
                        }
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF, 20);
                    }
                }
            }
            case 1: 
            case 3: {
                switch (this.daw.dbi.ordinal()) {
                    case 8: {
                        if (this.daw.dbi.isWelcome()) {
                            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_VILLAGE_AREA);
                            break;
                        }
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_VILLAGE_AREA);
                        break;
                    }
                    case 9: {
                        if (this.daw.dbi.isWelcome()) {
                            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                            break;
                        }
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME);
                    }
                }
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWLESS_AREA_FLUFF, 20);
                break;
            }
            case 2: {
                switch (this.daw.dbi.ordinal()) {
                    case 8: {
                        if (this.daw.dbi.isWelcome()) {
                            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_VILLAGE_AREA);
                            break;
                        }
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWLESS_VILLAGE_AREA);
                        break;
                    }
                    case 9: {
                        if (this.daw.dbi.isWelcome()) {
                            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                            break;
                        }
                        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME);
                    }
                }
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_ENTERING_LAWFUL_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_FLUFF);
            }
        }
    }

    private void arc() {
        switch (this.daw.dbi.ordinal()) {
            case 2: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_WELCOME);
                break;
            }
            case 9: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWFUL_AREA_OWNED_BY_PLAYERS_UNWELCOME_FLUFF, 20);
                break;
            }
            case 8: {
                if (this.daw.dbi.isWelcome()) {
                    this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_VILLAGE);
                    break;
                }
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_VILLAGE);
                break;
            }
            case 3: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_VILLAGE, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWLESS_VILLAGE_AREA_FLUFF, 20);
                break;
            }
            case 6: 
            case 7: {
                if (this.dam) break;
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWLESS_AREA, SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_BLUE_ENTERING_LAWLESS_AREA_FLUFF, 20);
                break;
            }
            case 0: 
            case 1: 
            case 4: 
            case 5: {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AREA_ALIGNMENT_IN_LAWFUL_AREA);
            }
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23298: {
                this.aac((emj)sFMessageBase);
                break;
            }
            case 23299: {
                this.aaa((emc)sFMessageBase);
                break;
            }
            case 23301: {
                this.aaa((emn)sFMessageBase);
                break;
            }
            case 23302: {
                this.aaa((emo)sFMessageBase);
                break;
            }
            case 23303: {
                this.aaa((emb)sFMessageBase);
                break;
            }
            case 23310: {
                this.aaa((emf)sFMessageBase);
                break;
            }
            case 23313: {
                this.aaa((eme)sFMessageBase);
                break;
            }
            case 23305: {
                this.aaa((emp)sFMessageBase);
                break;
            }
            case 23306: {
                this.aaa((emq)sFMessageBase);
                break;
            }
            case 23307: {
                this.aaa((eml)sFMessageBase);
                break;
            }
            case 23308: {
                this.aaa((emm)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled message received!... Message = " + String.valueOf(sFMessageBase));
                return;
            }
        }
    }

    private void aaa(eme eme2) {
        if (this.dbe.contains(eme2.afop)) {
            return;
        }
        this.dbe.add(eme2.afop);
        ait ait2 = this.dai.bbh();
        if (ait2 == null) {
            return;
        }
        ait2.bby();
    }

    private void aac(emj emj2) {
        if (emj2.afou) {
            this.aaa(emj2);
            return;
        }
        if (emj2.afov) {
            this.aab(emj2);
            return;
        }
        this.afa(emj2.jjx);
    }

    private void aaa(emc emc2) {
        emd emd2 = this.abv(emc2.aej());
        this.dai.getMessageDelegator().aab(emc2, emd2);
        this.dai.getMessageDelegator().abd(emd2);
    }

    public emd abv(SFGUID sFGUID) {
        emd emd2 = (emd)this.dai.getMessageDelegator().aap(23300, this.dai.getGUID(), sFGUID);
        emd2.esz = this.dai.auz();
        emd2.fxx = this.dai.isLawful();
        emd2.drp = this.dai.axs();
        if (this.dai.azz().bdd()) {
            emd2.jik = this.dai.azj();
        }
        emd2.afol = this.avu();
        if (this.dai.asi() != null) {
            emd2.dcl = this.dai.asi().getNodeID();
        }
        emd2.dak = this.aqf();
        emd2.izm = this.dai.ayv();
        emd2.dqz = this.dai.avw();
        emd2.dra = this.dai.avy();
        emd2.afom = this.dai.bbf();
        return emd2;
    }

    private int avu() {
        if (this.dai.ayx() == null) {
            return SFGamelogicInfo$TileRating.MIDDLE.ordinal();
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = this.dai.ayx().adf();
        if (sFGamelogicInfo$TileRating == null) {
            return SFGamelogicInfo$TileRating.MIDDLE.ordinal();
        }
        return sFGamelogicInfo$TileRating.ordinal();
    }

    private void aaa(emf emf2) {
        this.abu(emf2.afon);
    }

    private void aaa(emb emb2) {
    }

    private void aaa(emn emn2) {
        if (!this.dai.azx().hasAlignmentPropertyPrintAccess(emn2)) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleAlignmentPropertySetMessage() : Alignment print request received from an unauthorised player! Message = " + String.valueOf(emn2));
            this.acj("You do not have a high-enough access level to print the value of alignment properties!");
            return;
        }
        if (emn2.pti == 12) {
            if (emn2.dqb == null || emn2.dqb.length() == 0) {
                this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Invalid Tile Names!"));
                return;
            }
            String[] stringArray = emn2.dqb.split(",");
            if (stringArray.length == 0) {
                this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Invalid Tile Names!"));
                return;
            }
            for (String string : stringArray) {
                if (SFDarkfallConfig.bqq(string.toLowerCase()) == null) {
                    this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + " is not a valid tile ID!"));
                    continue;
                }
                this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Tile " + string + " is " + (SFGamelogicInfo.seu().getLawLessTiles().contains(string) ? "lawless!" : "lawful")));
            }
            return;
        }
        if (emn2.dqb != null) {
            if (this.dax.containsKey(emn2.dqb.toLowerCase())) {
                return;
            }
            this.dax.put(emn2.dqb.toLowerCase(), emn2);
            this.aci(emn2.dqb);
            return;
        }
        this.aac(emn2.pti, false);
    }

    private void aaa(emo emo2) {
        if (!this.dai.azx().hasAlignmentPropertySetAccess(emo2)) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleAlignmentPropertySetMessage() : Alignment set request received from an unauthorised player! Message = " + String.valueOf(emo2));
            this.acj("You don't have a high-enough access level to set the value of alignment properties!");
            return;
        }
        if (emo2.pti == 12) {
            this.acj("Cannot set a global alignment property on the live game!... Commands are for DEBUG builds only!");
            return;
        }
        if (emo2.dqb != null) {
            if (this.daz.containsKey(emo2.dqb.toLowerCase())) {
                return;
            }
            this.daz.put(emo2.dqb.toLowerCase(), emo2);
            this.aci(emo2.dqb);
            return;
        }
        switch (emo2.pti) {
            case 1: {
                if (emo2.afpb > 1000) {
                    this.acj("Alignment cannot be set to " + emo2.afpb + ", that value is too high!... Maximum value is 1000!");
                    return;
                }
                if (emo2.afpb < -1000) {
                    this.acj("Alignment cannot be set to " + emo2.afpb + ", that value is too low!... Minimum value is -1000!");
                    return;
                }
                if (this.dak == emo2.afpb) {
                    this.acj("Alignment cannot be set to " + emo2.afpb + ", it already is " + emo2.afpb + "!");
                    return;
                }
                this.afb(emo2.afpb);
                break;
            }
            case 2: {
                this.dai.bbh().adh(emo2.afpc);
                break;
            }
            case 3: {
                this.abk.bro("handleAlignmentPropertySetMessage() PROPERTY_ALIGNMENT_SUSPICIOUS_PERMANENT is no longer supported.");
                break;
            }
            case 4: {
                if (emo2.afpd <= 0.0) {
                    this.acj("Cannot set a timer length to a negative value!");
                    return;
                }
                this.acj("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 5: {
                if (emo2.afpd <= 0.0) {
                    this.acj("Cannot set a timer length to a negative value!");
                    return;
                }
                this.acj("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 6: {
                if (emo2.afpd <= 0.0) {
                    this.acj("Cannot set a timer length to a negative value!");
                    return;
                }
                this.acj("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 7: {
                if (emo2.afpd <= 0.0) {
                    return;
                }
                this.acj("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 8: {
                if (emo2.afpd <= 0.0) {
                    return;
                }
                this.acj("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 9: {
                if (emo2.afpd <= 0.0) {
                    return;
                }
                this.acj("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 10: {
                this.acj("Cannot set a server-node-global alignment property on the live game!... Commands are for DEBUG builds only!");
                return;
            }
            case 11: {
                this.dai.bbh().adi(emo2.afpc);
                break;
            }
            default: {
                this.acj("Unrecognised property type received, cannot process property set request!");
                return;
            }
        }
        this.aac(emo2.pti, true);
    }

    private void aaa(gee gee2) {
        String string;
        emn emn2 = (emn)this.dax.remove(gee2.dpi.fah.toLowerCase());
        emo emo2 = (emo)this.daz.remove(gee2.dpi.fah.toLowerCase());
        if (emn2 == null && emo2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleObjectInfoManagerLookupPlayerResponseMessage() : Player look-up response received, but no request could be found! Response Key = " + String.valueOf(gee2.dpi));
            assert (false);
            return;
        }
        String string2 = string = emo2 == null ? emn2.dqb : emo2.dqb;
        if (gee2.aiww == null || gee2.aiww.length == 0) {
            this.acj("No player could be found with the name '" + string + "'!");
            return;
        }
        if (gee2.aiww.length > 1) {
            this.acj("Multiple players found matching the name '" + string + "'!... Re-issue the command with using the player's FULL name!");
            return;
        }
        if (emn2 != null) {
            this.aaa(gee2.aiww[0].dbz, emn2);
        }
        if (emo2 != null) {
            this.aaa(gee2.aiww[0].dbz, emo2);
        }
    }

    private void aaa(eml eml2) {
        if (!eml2.kpd().hasAlignmentPropertyPrintAccess(null)) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleAlignmentPrintRequestMessage() : Alignment print request received from an unauthorised player! Message = " + String.valueOf(eml2));
            this.aaa(eml2, false);
            return;
        }
        this.aaa(eml2, true);
    }

    private void aaa(emm emm2) {
        emn emn2 = (emn)this.day.remove(emm2.hqo());
        if (emn2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleAlignmentPrintResponseMessage() : Alignment print response received, but no matching request could be found!... Received Response = " + String.valueOf(emm2));
            assert (false);
            return;
        }
        this.aaa(emn2, emm2);
    }

    private void aaa(emp emp2) {
        switch (emp2.kpe()) {
            case 1: {
                if (emp2.aqf() < -1000 || emp2.aqf() > 1000) {
                    this.aaa(emp2, false);
                    return;
                }
                this.afb(emp2.aqf());
                break;
            }
            case 2: {
                this.dai.bbh().adh(emp2.kpg());
                break;
            }
            case 3: {
                this.abk.bro("handleAlignmentSetRequestMessage() PROPERTY_ALIGNMENT_SUSPICIOUS_PERMANENT is no longer supported.");
                break;
            }
            default: {
                this.aaa(emp2, false);
                return;
            }
        }
        this.aaa(emp2, true);
    }

    private void aaa(emq emq2) {
        emo emo2 = (emo)this.dba.remove(emq2.hqo());
        if (emo2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleAlignmentSetResponseMessage() : Alignment set response received, but no matching request could be found! Response Message = " + String.valueOf(emq2));
            assert (false);
            return;
        }
        this.aaa(emo2, emq2.kpf());
    }

    private void aci(String string) {
        amm amm2 = new amm();
        amm2.ehv = 3;
        amm2.fah = string;
        ged ged2 = (ged)this.dai.getMessageDelegator().aap(26884, this.dai.getGUID(), net.bozf);
        ged2.blt(0x7FFFFFFE);
        ged2.dpi = amm2;
        this.dai.getMessageDelegator().abd(ged2);
    }

    private void aaa(SFGUID sFGUID, emn emn2) {
        eml eml2 = (eml)this.dai.getMessageDelegator().aap(23307, this.dai.getGUID(), sFGUID);
        eml2.blt(this.dah++);
        eml2.aae(this.dai.azx());
        eml2.cia(emn2.pti);
        this.dai.getMessageDelegator().abd(eml2);
        this.day.put(eml2.hqo(), emn2);
    }

    private void aaa(eml eml2, boolean bl) {
        emm emm2 = (emm)this.dai.getMessageDelegator().aap(23308, this.dai.getGUID(), eml2.aej());
        this.dai.getMessageDelegator().aab(eml2, emm2);
        emm2.avg(bl);
        if (bl) {
            switch (eml2.kpe()) {
                case 1: {
                    emm2.afb(this.dak);
                    break;
                }
                case 2: 
                case 3: {
                    emm2.avh(this.dai.ayv());
                    break;
                }
                default: {
                    emm2.avg(false);
                }
            }
        }
        this.dai.getMessageDelegator().abd(emm2);
    }

    private void aaa(SFGUID sFGUID, emo emo2) {
        emp emp2 = (emp)this.dai.getMessageDelegator().aap(23305, this.dai.getGUID(), sFGUID);
        emp2.blt(this.dah++);
        emp2.aae(this.dai.azx());
        emp2.cia(emo2.pti);
        emp2.afb(emo2.afpb);
        emp2.avh(emo2.afpc);
        this.dai.getMessageDelegator().abd(emp2);
        this.dba.put(emp2.hqo(), emo2);
    }

    private void aaa(emp emp2, boolean bl) {
        emq emq2 = (emq)this.dai.getMessageDelegator().aap(23306, this.dai.getGUID(), emp2.aej());
        this.dai.getMessageDelegator().aab(emp2, emq2);
        emq2.avg(bl);
        this.dai.getMessageDelegator().abd(emq2);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.dai.aac(sFChatConstants$ChatNotificationType);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2) {
        boolean bl = !this.dai.azx().isGM() || !this.arf();
        this.dai.aac(sFChatConstants$ChatNotificationType);
        if (bl) {
            this.dai.aac(sFChatConstants$ChatNotificationType2);
        }
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2, int n) {
        boolean bl = !this.dai.azx().isGM() || !this.arf();
        this.dai.aac(sFChatConstants$ChatNotificationType);
        if (bl) {
            this.dai.aac(sFChatConstants$ChatNotificationType2, new nmc(Integer.toString(n)));
        }
    }

    private void aac(int n, boolean bl) {
        nmc nmc2 = null;
        switch (n) {
            case 1: {
                String string = "Good";
                if (this.dak < 0) {
                    string = "Evil";
                }
                nmc2 = new nmc("Your alignment value " + (bl ? "has been set to " : "is ") + Integer.toString(this.dak) + " (" + string + ")");
                break;
            }
            case 2: 
            case 3: {
                nmc2 = new nmc("Your alignment-suspicious status " + (bl ? "has been set to " : "is ") + Boolean.toString(this.dai.ayv()));
                break;
            }
            case 4: {
                nmc2 = new nmc("The server-node-global alignment-suspicious initial timer length " + (bl ? "has been set to " : "is ") + Double.toString(czw) + " seconds" + (String)(bl ? "... This setting affects all players on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 5: {
                nmc2 = new nmc("The server-node-global alignment-suspicious timer length " + (bl ? "has been set to " : "is ") + Double.toString(czx) + " seconds" + (String)(bl ? "... This setting affects all players on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 6: {
                nmc2 = new nmc("The server-node-global alignment-suspicious out-of-area timer length " + (bl ? "has been set to " : "is ") + Double.toString(czy) + " seconds" + (String)(bl ? "... This setting affects all players on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 7: {
                nmc2 = new nmc("The server-node-global damage information expiration timer length " + (bl ? "has been set to " : "is ") + Double.toString(czz) + " seconds" + (String)(bl ? "... This setting affects all players on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 8: {
                nmc2 = new nmc("The server-node-global in lawless area grace period timer length " + (bl ? "has been set to " : "is ") + Double.toString(dac) + " seconds" + (String)(bl ? "... This setting affects all players on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 9: {
                nmc2 = new nmc("The server-node-global action-to-response delay timer length " + (bl ? "has been set to " : "is ") + Double.toString(daa) + " seconds" + (String)(bl ? "... This setting affects all players on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 10: {
                nmc2 = new nmc("The server-node-global maximum damage before rogue thrshold " + (bl ? "has been set to " : "is ") + Float.toString(dad) + (String)(bl ? "... This setting affects all players on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            case 11: {
                nmc2 = new nmc("The server-node-global game-master rogue exemption status " + (bl ? "has been set to " : "is ") + Boolean.toString(this.arf()) + (String)(bl ? "... This setting affects all game-masters on server-node: " + this.dai.getGUID().getNodeID() + "!" : ""));
                break;
            }
            default: {
                return;
            }
        }
        this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nmc2);
    }

    private void aaa(emn emn2, emm emm2) {
        if (!emm2.kpf()) {
            this.acj("Your request to print an alignment property of " + emn2.dqb + " failed to be completed successfully!");
            return;
        }
        nmc nmc2 = null;
        switch (emn2.pti) {
            case 1: {
                nmc2 = new nmc("The alignment value, of '" + emn2.dqb + "', is " + Integer.toString(emm2.aqf()));
                break;
            }
            case 2: {
                nmc2 = new nmc("The alignment suspicious status, of '" + emn2.dqb + "', is " + Boolean.toString(emm2.kpg()));
                break;
            }
            case 3: {
                nmc2 = new nmc("The permanent alignment suspicious status, of '" + emn2.dqb + "', is " + Boolean.toString(emm2.kpg()));
                break;
            }
            default: {
                return;
            }
        }
        this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nmc2);
    }

    private void aaa(emo emo2, boolean bl) {
        if (bl) {
            this.acj("Your request to set an alignment property of " + emo2.dqb + " completed successfully!");
            return;
        }
        nmc nmc2 = null;
        switch (emo2.pti) {
            case 1: {
                nmc2 = new nmc("The alignment value, of '" + emo2.dqb + "', has been set to " + Integer.toString(emo2.afpb));
                break;
            }
            case 2: {
                nmc2 = new nmc("The alignment suspicious status, of '" + emo2.dqb + "', has been set to " + Boolean.toString(emo2.afpc));
                break;
            }
            case 3: {
                nmc2 = new nmc("The permanent alignment suspicious status, of '" + emo2.dqb + "', has been set to " + Boolean.toString(emo2.afpc));
                break;
            }
            default: {
                return;
            }
        }
        this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nmc2);
    }

    private void acj(String string) {
        this.dai.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string));
    }

    private void ard() {
        boolean bl = SFDarkfallAlignmentRules.aaa(this.dai.ayv(), this.aqf(), this.dbd);
        if (bl != this.isLawful()) {
            this.czj = bl;
            this.are();
            this.dai.bbb();
        }
    }

    public void are() {
        if (this.dai.axp() == null) {
            return;
        }
        this.dai.axp().aab(11120, this.czj);
    }

    private boolean arf() {
        return this.dai.bbh().arf();
    }
}

