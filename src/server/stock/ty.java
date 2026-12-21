// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.webgate.Filters$PoliticFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ty
extends esw {
    private TreeMap Rl = kvs.cgJ();
    private TreeMap Rm = kvs.cgJ();
    private TreeMap Rn = kvs.cgJ();
    private TreeMap Ro = kvs.cgJ();
    private double tt = -1.0;
    private double tu = -1200000.0;
    private Map Rp = kvs.cgz();
    private Map Rq = kvs.cgz();
    private SFGUID jR = null;
    private asd jM = null;
    private SFGUID Rr = null;
    private Map Rt = kvs.cgz();
    private Map Ru = kvs.cgz();
    private Map Rv = kvs.cgz();
    private Map Rw = kvs.cgz();
    private Map Rx = kvs.cgz();
    private List jU = kvs.cgy();
    private int jV = 0;
    private boolean RA = false;
    private Map RD = kvs.cgz();
    private double RE = 0.0;
    private Map RF = kvs.cgz();

    public ty(asd asd2) {
        this.jM = asd2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.RA && ezt.aLm().aLn()) {
            this.nN();
            this.RA = false;
        }
        if (!ezt.aLm().aLn()) {
            return;
        }
        double d2 = sFGameTime.TotalTime;
        if (d2 - this.RE >= 1.0) {
            this.RE = d2;
            if (!this.RD.isEmpty()) {
                this.nB();
            }
            if (!this.Rl.isEmpty()) {
                this.bVJ();
            }
        }
    }

    private void nB() {
        Iterator iterator = this.RD.values().iterator();
        while (iterator.hasNext()) {
            Object object;
            SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.ENEMY;
            hir hir2 = (hir)iterator.next();
            iay iay2 = (iay)hir2.fGI;
            long l2 = (Long)hir2.fGJ;
            bxt bxt2 = (bxt)hir2.fGK;
            if (this.getMessageDelegator().aKo().getTimeInMillis() - l2 < 300000L) continue;
            boolean bl2 = false;
            azo azo2 = (azo)this.Rl.get(iay2.nu());
            if (azo2 != null) {
                bl2 = azo2.Ha() == SFClanPoliticsTypes.ALLIED;
            } else {
                azo2 = new azo();
            }
            if (bl2 && (object = (String)this.Rp.remove(iay2.nu())) != null) {
                this.aX((String)object);
            }
            this.c(iay2.nu(), -100);
            this.tt = this.MessageDelegator.aKo().getTimeInMillis();
            this.tu = this.MessageDelegator.aKo().getTimeInMillis();
            azo2.a(sFClanPoliticsTypes);
            azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
            this.Rl.put(iay2.nu(), azo2);
            object = new azo();
            ((azo)object).brE = this.MessageDelegator.aKo().getTimeInMillis();
            ((azo)object).brD = sFClanPoliticsTypes;
            this.Rm.put(iay2.nu(), object);
            this.a(sFClanPoliticsTypes, iay2.nu(), bxt2);
            this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
            this.a(iay2.nu(), iay2.eg(), false);
            this.a(iay2.nu(), sFClanPoliticsTypes);
            this.a(iay2, SFClanOperationsResult.CLAN_SET_AS_ENEMY);
            iterator.remove();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13838: {
                this.a((iay)sFMessageBase);
                break;
            }
            case 13843: {
                this.a((gvd)sFMessageBase);
                break;
            }
            case 13840: {
                this.a((dbw)sFMessageBase);
                break;
            }
            case 13927: {
                this.a((llz)sFMessageBase);
                break;
            }
            case 13826: {
                this.a((iiy)sFMessageBase);
                break;
            }
            case 13869: {
                this.a((kst)sFMessageBase);
                break;
            }
            case 13886: {
                this.a((ako)sFMessageBase);
                break;
            }
            case 13922: {
                this.a((btf)sFMessageBase);
                break;
            }
            case 13929: {
                this.a((axs)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(asf asf2) {
        clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), asf2.cC());
        clz2.jR = asf2.jR;
        clz2.bu = asf2.bu;
        clz2.bT = this.getGUID();
        if (!(asf2.aH instanceof mb)) {
            dkh.c(5, "SFClanPoliticsManager", "handlePersistenceManagerApplyDataRequestMessage: Storable of wrong type: " + asf2.aH);
            clz2.fm = false;
            this.MessageDelegator.d(clz2);
            assert (false);
            return;
        }
        mb mb2 = (mb)asf2.aH;
        this.a(asf2.jR, mb2);
        clz2.fm = true;
        this.MessageDelegator.d(clz2);
    }

    private void a(SFGUID sFGUID, mb mb2) {
        int n2;
        this.jR = sFGUID;
        if (!this.Rl.isEmpty()) {
            dkh.c(5, "SFClanPoliticsManager", "restoreFromStorable: ThisClanPoliticsMap is not empty for " + this.jM);
            this.Rl.clear();
            assert (false);
        }
        if (!this.Rm.isEmpty()) {
            dkh.c(5, "SFClanPoliticsManager", "restoreFromStorable: OtherClanPoliticsMap is not empty for " + this.jM);
            this.Rm.clear();
            assert (false);
        }
        if (!this.Rn.isEmpty()) {
            dkh.c(5, "SFClanPoliticsManager", "restoreFromStorable: ThisClanTreatyMap is not empty for " + this.jM);
            this.Rn.clear();
            assert (false);
        }
        if (!this.Ro.isEmpty()) {
            dkh.c(5, "SFClanPoliticsManager", "restoreFromStorable: OtherClanTreatyMap is not empty for " + this.jM);
            this.Ro.clear();
            assert (false);
        }
        Random random = new Random();
        for (n2 = 0; n2 < mb2.tl.length; ++n2) {
            azo azo2 = mb2.tm[n2].cqC();
            this.Rl.put(mb2.tl[n2], azo2);
            this.a(mb2.tl[n2], azo2.brD);
        }
        for (n2 = 0; n2 < mb2.tn.length; ++n2) {
            this.Rm.put(mb2.tn[n2], mb2.to[n2].cqC());
        }
        for (n2 = 0; n2 < mb2.tp.length; ++n2) {
            this.Rn.put(mb2.tp[n2], mb2.tq[n2]);
        }
        for (n2 = 0; n2 < mb2.tr.length; ++n2) {
            this.Ro.put(mb2.tr[n2], mb2.ts[n2]);
        }
        this.tt = mb2.tt;
        this.tu = mb2.tu;
        this.nL();
        this.nM();
        this.RA = true;
    }

    private void a(ako ako2) {
        iwd iwd2 = (iwd)this.MessageDelegator.a(13887, this.jM.getGUID(), ako2.cC());
        this.MessageDelegator.a(ako2, iwd2);
        iwd2.jjR = SFClanPoliticsTypes.NEUTRAL.ordinal();
        azo azo2 = (azo)this.Rl.get(ako2.L);
        if (azo2 != null) {
            iwd2.jjR = azo2.brD.ordinal();
        }
        this.MessageDelegator.w(iwd2);
    }

    public final void a(mb mb2) {
        SFGUID[] sFGUIDArray = new SFGUID[this.Rl.size()];
        lrx[] lrxArray = new lrx[this.Rl.size()];
        int n2 = 0;
        for (Map.Entry iterator : this.Rl.entrySet()) {
            sFGUIDArray[n2] = (SFGUID)iterator.getKey();
            lrxArray[n2] = new lrx((azo)iterator.getValue());
            ++n2;
        }
        mb2.tl = sFGUIDArray;
        mb2.tm = lrxArray;
        sFGUIDArray = new SFGUID[this.Rm.size()];
        lrxArray = new lrx[this.Rm.size()];
        n2 = 0;
        for (Map.Entry entry : this.Rm.entrySet()) {
            sFGUIDArray[n2] = (SFGUID)entry.getKey();
            lrxArray[n2] = new lrx((azo)entry.getValue());
            ++n2;
        }
        mb2.tn = sFGUIDArray;
        mb2.to = lrxArray;
        sFGUIDArray = new SFGUID[this.Rn.size()];
        Object object = new double[this.Rn.size()];
        n2 = 0;
        for (Map.Entry entry : this.Rn.entrySet()) {
            sFGUIDArray[n2] = (SFGUID)entry.getKey();
            object[n2] = (Double)entry.getValue();
            ++n2;
        }
        mb2.tp = sFGUIDArray;
        mb2.tq = (double[])object;
        sFGUIDArray = new SFGUID[this.Ro.size()];
        object = new double[this.Ro.size()];
        n2 = 0;
        for (Map.Entry entry : this.Ro.entrySet()) {
            sFGUIDArray[n2] = (SFGUID)entry.getKey();
            object[n2] = (Double)entry.getValue();
            ++n2;
        }
        mb2.tr = sFGUIDArray;
        mb2.ts = (double[])object;
        mb2.tu = this.tu;
        mb2.tt = this.tt;
        mb2.L = this.jM.getGUID();
    }

    private SFClanOperationsResult aT(SFGUID sFGUID) {
        bxt bxt2 = this.jM.bQ(sFGUID);
        if (bxt2 == null) {
            return SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER;
        }
        if (bxt2.YP().canPerformPoliticsOperation()) {
            return SFClanOperationsResult.OPERATION_SUCCESSFULL;
        }
        return SFClanOperationsResult.INVALID_ACCESS_LEVEL;
    }

    private boolean a(azo azo2) {
        double d2 = (double)this.MessageDelegator.aKo().getTimeInMillis() - azo2.GZ();
        return d2 > 1200000.0;
    }

    private void a(SFClanPoliticsTypes sFClanPoliticsTypes, SFGUID sFGUID, bxt bxt2) {
        dbw dbw2 = (dbw)this.MessageDelegator.a(13840, this.getGUID(), sFGUID);
        dbw2.nl(sFClanPoliticsTypes.ordinal());
        dbw2.ai(this.jM.getGUID());
        dbw2.bM(this.jM.oP());
        dbw2.fH(this.jM.Dg());
        dbw2.nm(this.jM.Dh());
        dbw2.np(this.jM.Df());
        dbw2.nn(this.jM.Da().Qm());
        dbw2.no(this.jM.CS());
        if (bxt2 != null) {
            dbw2.nq(bxt2.YP().ordinal());
            dbw2.gp(bxt2.YR());
        } else {
            dbw2.nq(SFClanAccessLevelType.Recruit.ordinal());
            dbw2.gp("");
        }
        this.MessageDelegator.w(dbw2);
    }

    private void a(SFGUID sFGUID, bxt bxt2) {
        llz llz2 = (llz)this.MessageDelegator.a(13927, this.getGUID(), sFGUID);
        llz2.ai(this.jM.getGUID());
        llz2.bM(this.jM.oP());
        llz2.fH(this.jM.Dg());
        llz2.nm(this.jM.Dh());
        llz2.np(this.jM.Df());
        llz2.nn(this.jM.Da().Qm());
        llz2.no(this.jM.CS());
        llz2.nq(bxt2.YP().ordinal());
        llz2.gp(bxt2.YR());
        llz2.B(this.MessageDelegator.aKo().getTimeInMillis());
        llz2.C(300000L);
        this.MessageDelegator.w(llz2);
    }

    private void a(iay iay2, SFClanOperationsResult sFClanOperationsResult) {
        bjk bjk2 = (bjk)this.MessageDelegator.a(13839, this.getGUID(), iay2.cC());
        this.MessageDelegator.a(iay2, bjk2);
        bjk2.hW(sFClanOperationsResult.ordinal());
        this.MessageDelegator.w(bjk2);
    }

    private SFClanOperationsResult ak(SFGUID sFGUID) {
        bxt bxt2 = this.jM.bQ(sFGUID);
        if (bxt2 == null) {
            return SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER;
        }
        if (bxt2.YP().ordinal() < SFClanAccessLevelType.getRequiredRankToSeeDiplomacy().ordinal()) {
            return SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK;
        }
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    private void a(gvd gvd2, SFClanOperationsResult sFClanOperationsResult) {
        ktm ktm2 = (ktm)this.MessageDelegator.a(13844, this.getGUID(), gvd2.cC());
        this.MessageDelegator.a(gvd2, ktm2);
        ktm2.cvJ = sFClanOperationsResult.ordinal();
        this.MessageDelegator.w(ktm2);
    }

    public boolean al(SFGUID sFGUID) {
        azo azo2 = (azo)this.Rl.get(sFGUID);
        if (azo2 == null) {
            return false;
        }
        return azo2.Ha().isAtWar();
    }

    public void aU(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        azo azo2 = (azo)this.Rl.get(sFGUID);
        if (azo2 == null) {
            return;
        }
        if (!azo2.brD.isAtWar()) {
            return;
        }
        double d2 = azo2.brE;
        double d3 = d2 + 6.048E8;
        if (d3 - (double)this.MessageDelegator.aKo().getTimeInMillis() < 3600000.0) {
            azo2.brE = (double)this.MessageDelegator.aKo().getTimeInMillis() - 6.048E8 + 3600000.0;
        }
    }

    private void a(iay iay2) {
        if (iay2.nu() == null) {
            dkh.c(5, "SFClanPoliticsManager", "handleClanPoliticsManagementRequestMessage() Clan GUID is NULL!!");
            assert (false);
            this.a(iay2, SFClanOperationsResult.INVALID_OPERATION);
            return;
        }
        if (iay2.nu().equals(this.jM.getGUID())) {
            this.a(iay2, SFClanOperationsResult.INVALID_OPERATION);
            return;
        }
        if (!SFClanPoliticsTypes.isValidOrdinal(iay2.bAI())) {
            this.a(iay2, SFClanOperationsResult.INVALID_OPERATION);
            return;
        }
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.values()[iay2.bAI()];
        SFClanOperationsResult sFClanOperationsResult = this.aT(iay2.eg());
        if (!sFClanOperationsResult.isSuccessFull()) {
            this.a(iay2, sFClanOperationsResult);
            return;
        }
        if (this.RD.containsKey(iay2.nu())) {
            this.a(iay2, SFClanOperationsResult.WAR_ALREADY_REQUESTED);
            return;
        }
        bxt bxt2 = this.jM.bQ(iay2.eg());
        boolean bl2 = false;
        boolean bl3 = this.Rl.containsKey(iay2.nu());
        boolean bl4 = false;
        azo azo2 = null;
        if (bl3) {
            azo2 = (azo)this.Rl.get(iay2.nu());
            if (!this.a(azo2)) {
                sFClanOperationsResult = SFClanOperationsResult.TIME_STILL_FROZEN;
                this.a(iay2, sFClanOperationsResult);
                return;
            }
            bl2 = azo2.Ha() == SFClanPoliticsTypes.ENEMY;
            bl4 = azo2.Ha() == SFClanPoliticsTypes.ALLIED;
        } else {
            azo2 = new azo();
            if (sFClanPoliticsTypes == SFClanPoliticsTypes.NEUTRAL && !this.Rm.containsKey(iay2.nu())) {
                sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                this.a(iay2, sFClanOperationsResult);
                return;
            }
            this.Rl.put(iay2.nu(), azo2);
        }
        if (azo2.Ha() == sFClanPoliticsTypes) {
            sFClanOperationsResult = SFClanOperationsResult.STATE_ALREADY_SET;
            this.a(iay2, sFClanOperationsResult);
            return;
        }
        switch (sFClanPoliticsTypes) {
            case ALLIED: {
                if (bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                azo2.a(sFClanPoliticsTypes);
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                this.a(sFClanPoliticsTypes, iay2.nu(), bxt2);
                this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
                this.c(iay2.nu(), -100);
                this.a(iay2.nu(), iay2.eg(), false);
                this.a(iay2.nu(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_ALLY;
                azo azo3 = (azo)this.Rm.get(iay2.nu());
                if (azo3 != null) break;
                azo3 = new azo();
                azo3.brE = this.MessageDelegator.aKo().getTimeInMillis();
                azo3.brD = SFClanPoliticsTypes.NEUTRAL;
                this.Rm.put(iay2.nu(), azo3);
                break;
            }
            case FRIEND: {
                Object object;
                if (bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (bl4) {
                    object = (String)this.Rp.remove(iay2.nu());
                    if (object != null) {
                        this.aX((String)object);
                    }
                    this.jM.Z(iay2.nu(), 26);
                }
                azo2.a(sFClanPoliticsTypes);
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                this.a(sFClanPoliticsTypes, iay2.nu(), bxt2);
                this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
                this.a(iay2.nu(), iay2.eg(), false);
                this.a(iay2.nu(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_FRIEND;
                object = (azo)this.Rm.get(iay2.nu());
                if (object != null) break;
                object = new azo();
                ((azo)object).brE = this.MessageDelegator.aKo().getTimeInMillis();
                ((azo)object).brD = SFClanPoliticsTypes.NEUTRAL;
                this.Rm.put(iay2.nu(), object);
                break;
            }
            case WARY: {
                Object object;
                if (bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (bl4) {
                    object = (String)this.Rp.remove(iay2.nu());
                    if (object != null) {
                        this.aX((String)object);
                    }
                    this.jM.Z(iay2.nu(), 26);
                }
                azo2.a(sFClanPoliticsTypes);
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                this.a(sFClanPoliticsTypes, iay2.nu(), bxt2);
                this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
                this.a(iay2.nu(), iay2.eg(), false);
                this.a(iay2.nu(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_WEARY;
                object = (azo)this.Rm.get(iay2.nu());
                if (object != null) break;
                object = new azo();
                ((azo)object).brE = this.MessageDelegator.aKo().getTimeInMillis();
                ((azo)object).brD = SFClanPoliticsTypes.NEUTRAL;
                this.Rm.put(iay2.nu(), object);
                break;
            }
            case NEUTRAL: {
                if (bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (bl4) {
                    String string = (String)this.Rp.remove(iay2.nu());
                    if (string != null) {
                        this.aX(string);
                    }
                    this.jM.Z(iay2.nu(), 26);
                }
                if (this.Rm.containsKey(iay2.nu()) && ((azo)this.Rm.get((Object)iay2.nu())).brD == SFClanPoliticsTypes.NEUTRAL) {
                    this.Rm.remove(iay2.nu());
                    this.Rl.remove(iay2.nu());
                } else if (!this.Rm.containsKey(iay2.nu())) {
                    this.Rl.remove(iay2.nu());
                } else {
                    azo2.a(SFClanPoliticsTypes.NEUTRAL);
                    azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                }
                this.a(sFClanPoliticsTypes, iay2.nu(), bxt2);
                this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
                this.a(iay2.nu(), iay2.eg(), false);
                this.a(iay2.nu(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_NEUTRAL;
                break;
            }
            case ENEMY: {
                Object object;
                if (!this.RD.isEmpty()) {
                    sFClanOperationsResult = SFClanOperationsResult.ANOTHER_WAR_ALREADY_REQUESTED;
                    break;
                }
                if (this.RF.containsKey(iay2.nu())) {
                    sFClanOperationsResult = SFClanOperationsResult.PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN;
                    break;
                }
                double d2 = 8.64E7 - ((double)this.MessageDelegator.aKo().getTimeInMillis() - this.tt);
                if (d2 > 0.0) {
                    sFClanOperationsResult = SFClanOperationsResult.CAN_NOT_START_ANOTHER_WAR;
                    break;
                }
                if (!this.jM.w(lft.las, 2000)) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_ENOUGH_GOLD_TO_START_A_WAR;
                    break;
                }
                jot[] jotArray = new jot[]{new jot(lft.las, 2000, false)};
                aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
                aaa2.L = this.jM.getGUID();
                aaa2.ObjectType = 5;
                aaa2.abF = jotArray;
                aaa2.abE = iay2.nu();
                this.MessageDelegator.w(aaa2);
                this.RD.put(iay2.nu(), new hir(iay2, this.getMessageDelegator().aKo().getTimeInMillis(), bxt2));
                if (bl4) {
                    object = (String)this.Rp.remove(iay2.nu());
                    if (object != null) {
                        this.aX((String)object);
                    }
                    this.jM.Z(iay2.nu(), 22);
                }
                if (azo2.Ha() != SFClanPoliticsTypes.WARY) {
                    azo2.a(SFClanPoliticsTypes.WARY);
                    this.a(SFClanPoliticsTypes.WARY, iay2.nu(), bxt2);
                    this.a(iay2.nu(), iay2.eg(), SFClanPoliticsTypes.WARY);
                    this.a(iay2.nu(), iay2.eg(), true);
                    this.a(iay2.nu(), SFClanPoliticsTypes.WARY);
                    object = (azo)this.Rm.get(iay2.nu());
                    if (object == null) {
                        object = new azo();
                        ((azo)object).brE = this.MessageDelegator.aKo().getTimeInMillis();
                        ((azo)object).brD = SFClanPoliticsTypes.NEUTRAL;
                        this.Rm.put(iay2.nu(), object);
                    }
                } else {
                    object = this.F(300000L);
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_THISCLAN, new hbe[]{bxt2.YQ(), bxt2.YU(), new fsj(iay2.oP()), object});
                    this.a(iay2.nu(), bxt2);
                }
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                this.a(iay2, SFClanOperationsResult.WAR_TIMER_STARTED);
                return;
            }
            case PEACE_TREATY_OFFER: {
                if (this.Rn.containsKey(iay2.nu())) {
                    sFClanOperationsResult = SFClanOperationsResult.STATE_ALREADY_SET;
                    break;
                }
                if (!bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (this.an(iay2.nu())) {
                    sFClanOperationsResult = SFClanOperationsResult.CLAN_LOCKED_FOR_CONQUEST;
                    break;
                }
                if (this.Ro.containsKey(iay2.nu())) {
                    this.Ro.remove(iay2.nu());
                    azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                    azo2.a(SFClanPoliticsTypes.WARY);
                    this.a(iay2.nu(), SFClanPoliticsTypes.WARY);
                    azo azo4 = (azo)this.Rm.get(iay2.nu());
                    if (azo4 == null) {
                        azo4 = new azo();
                        azo4.a(SFClanPoliticsTypes.WARY);
                        azo4.G(this.MessageDelegator.aKo().getTimeInMillis());
                        this.Rm.put(iay2.nu(), azo4);
                    }
                    azo4.a(SFClanPoliticsTypes.WARY);
                    azo4.G(this.MessageDelegator.aKo().getTimeInMillis());
                    this.k(iay2.nu(), iay2.eg());
                    this.a(SFClanPoliticsTypes.PEACE_TREATY_ACCEPT, iay2.nu(), bxt2);
                    sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_ACCEPTED;
                    this.Rq.remove(iay2.nu());
                } else {
                    this.Rn.put(iay2.nu(), new Double(this.MessageDelegator.aKo().getTimeInMillis()));
                    this.a(SFClanPoliticsTypes.PEACE_TREATY_OFFER, iay2.nu(), bxt2);
                    this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
                    this.h(iay2.nu(), iay2.eg());
                    this.a(iay2.nu(), SFClanPoliticsTypes.PEACE_TREATY_OFFER);
                    sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_SENT;
                }
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                break;
            }
            case PEACE_TREATY_ACCEPT: {
                if (!bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (this.an(iay2.nu())) {
                    sFClanOperationsResult = SFClanOperationsResult.CLAN_LOCKED_FOR_CONQUEST;
                    break;
                }
                if (!this.Ro.containsKey(iay2.nu())) {
                    sFClanOperationsResult = SFClanOperationsResult.NO_PEACE_OFFER_FROM;
                    break;
                }
                String string = (String)this.Rq.remove(iay2.nu());
                if (string != null) {
                    this.aZ(string);
                }
                this.Ro.remove(iay2.nu());
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                azo2.a(SFClanPoliticsTypes.WARY);
                azo azo5 = new azo();
                azo5.brE = this.MessageDelegator.aKo().getTimeInMillis();
                azo5.brD = SFClanPoliticsTypes.WARY;
                this.Rm.put(iay2.nu(), azo5);
                this.a(iay2.nu(), SFClanPoliticsTypes.WARY);
                this.k(iay2.nu(), iay2.eg());
                this.a(SFClanPoliticsTypes.PEACE_TREATY_ACCEPT, iay2.nu(), bxt2);
                sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_ACCEPTED;
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                break;
            }
            case PEACE_TREATY_CANCEL: {
                if (!this.Rn.containsKey(iay2.nu())) {
                    sFClanOperationsResult = SFClanOperationsResult.NO_PEACE_OFFER_TO;
                    break;
                }
                if (!bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                this.Rn.remove(iay2.nu());
                this.a(SFClanPoliticsTypes.PEACE_TREATY_CANCEL, iay2.nu(), bxt2);
                this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
                this.i(iay2.nu(), iay2.eg());
                this.a(iay2.nu(), SFClanPoliticsTypes.PEACE_TREATY_CANCEL);
                sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_CANCELED;
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                break;
            }
            case PEACE_TREATY_REJECT: {
                if (!this.Ro.containsKey(iay2.nu())) {
                    sFClanOperationsResult = SFClanOperationsResult.NO_PEACE_OFFER_FROM;
                    break;
                }
                if (!bl2) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                this.Ro.remove(iay2.nu());
                this.a(SFClanPoliticsTypes.PEACE_TREATY_REJECT, iay2.nu(), bxt2);
                this.a(iay2.nu(), iay2.eg(), sFClanPoliticsTypes);
                this.j(iay2.nu(), iay2.eg());
                this.a(iay2.nu(), SFClanPoliticsTypes.PEACE_TREATY_REJECT);
                sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_REJECTED;
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        switch (sFClanOperationsResult) {
            case NOT_CORRECT_PREVIOUS_STATE: 
            case NO_PEACE_OFFER_TO: 
            case NO_PEACE_OFFER_FROM: 
            case STATE_ALREADY_SET: 
            case CLAN_LOCKED_FOR_CONQUEST: 
            case ANOTHER_WAR_ALREADY_REQUESTED: 
            case PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN: 
            case CAN_NOT_START_ANOTHER_WAR: 
            case NOT_ENOUGH_GOLD_TO_START_A_WAR: {
                break;
            }
            default: {
                this.tu = this.MessageDelegator.aKo().getTimeInMillis();
                this.nM();
            }
        }
        this.a(iay2, sFClanOperationsResult);
    }

    private void a(dbw dbw2) {
        if (dbw2.nu().equals(this.jM.getGUID())) {
            return;
        }
        if (!SFClanPoliticsTypes.isValidOrdinal(dbw2.anM())) {
            assert (false);
            return;
        }
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.values()[dbw2.anM()];
        azo azo2 = (azo)this.Rl.get(dbw2.nu());
        azo azo3 = (azo)this.Rm.get(dbw2.nu());
        if (azo3 == null) {
            azo3 = new azo();
            azo3.a(sFClanPoliticsTypes);
            this.Rm.put(dbw2.nu(), azo3);
        }
        switch (sFClanPoliticsTypes) {
            case ENEMY: {
                if (this.RF.remove(dbw2.nu()) == null) {
                    assert (false) : "Cannot happen";
                    return;
                }
                if (azo2 == null) {
                    azo2 = new azo();
                    azo2.a(sFClanPoliticsTypes);
                    azo2.G(-1.0);
                    this.Rl.put(dbw2.nu(), azo2);
                }
                if (this.Rp.containsKey(dbw2.nu())) {
                    String string = (String)this.Rp.remove(dbw2.nu());
                    this.aX(string);
                    this.jM.Z(dbw2.nu(), 22);
                }
                azo2.a(sFClanPoliticsTypes);
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                azo3.a(sFClanPoliticsTypes);
                azo3.G(this.MessageDelegator.aKo().getTimeInMillis());
                this.a(dbw2, SFClanPoliticsTypes.ENEMY);
                this.a(dbw2.nu(), SFClanPoliticsTypes.ENEMY);
                this.c(dbw2.nu(), -100);
                break;
            }
            case ALLIED: 
            case FRIEND: 
            case WARY: {
                if (azo2 == null) {
                    azo2 = new azo();
                    azo2.a(SFClanPoliticsTypes.NEUTRAL);
                    azo2.G(-1.0);
                    this.Rl.put(dbw2.nu(), azo2);
                }
                azo3.a(sFClanPoliticsTypes);
                azo3.G(this.MessageDelegator.aKo().getTimeInMillis());
                this.a(dbw2, sFClanPoliticsTypes);
                break;
            }
            case NEUTRAL: {
                if (azo2 == null) {
                    this.Rm.remove(dbw2.nu());
                } else if (azo2.Ha() == SFClanPoliticsTypes.NEUTRAL) {
                    this.Rl.remove(dbw2.nu());
                    this.Rm.remove(dbw2.nu());
                } else {
                    azo3.a(SFClanPoliticsTypes.NEUTRAL);
                    azo3.G(this.MessageDelegator.aKo().getTimeInMillis());
                }
                this.a(dbw2, sFClanPoliticsTypes);
                break;
            }
            case WAR_EXPIRED: {
                Double d2;
                Double d3;
                Object object;
                azo azo4 = (azo)this.Rl.get(dbw2.nu());
                if (azo4 == null) {
                    dkh.c(5, "SFClanPoliticsManager", "handleClanPoliticsManagementSystemMessage() [War Expired] No entry for OtherClanGUID :" + dbw2.nu());
                    assert (false) : "Can not happen";
                    return;
                }
                assert (azo4.brD == SFClanPoliticsTypes.ENEMY);
                if (azo4.brD != SFClanPoliticsTypes.ENEMY) break;
                if (this.jM.Dj().kl(dbw2.nu())) {
                    assert (false) : "Could not happen";
                    return;
                }
                azo4.brD = SFClanPoliticsTypes.WARY;
                azo4.brE = this.MessageDelegator.aKo().getTimeInMillis();
                azo azo5 = (azo)this.Rm.get(dbw2.nu());
                if (azo5 == null) {
                    assert (false);
                    object = new azo();
                    ((azo)object).brD = SFClanPoliticsTypes.WARY;
                    ((azo)object).brE = this.MessageDelegator.aKo().getTimeInMillis();
                    this.Rm.put(dbw2.nu(), object);
                } else {
                    azo5.brD = SFClanPoliticsTypes.WARY;
                    azo5.brE = this.MessageDelegator.aKo().getTimeInMillis();
                }
                object = (String)this.Rq.remove(dbw2.nu());
                if (object != null) {
                    this.aZ((String)object);
                }
                if ((d3 = (Double)this.Rn.remove(dbw2.nu())) != null) {
                    // empty if block
                }
                if ((d2 = (Double)this.Ro.remove(dbw2.nu())) != null) {
                    // empty if block
                }
                this.a(dbw2.nu(), SFClanPoliticsTypes.WAR_EXPIRED);
                this.a(dbw2, sFClanPoliticsTypes);
                break;
            }
            case PEACE_TREATY_OFFER: {
                if (this.Ro.containsKey(dbw2.nu())) {
                    this.Ro.remove(dbw2.nu());
                }
                this.Ro.put(dbw2.nu(), new Double(this.MessageDelegator.aKo().getTimeInMillis()));
                if (this.Rn.containsKey(dbw2.nu())) {
                    dkh.c(0, "SFClanPoliticsManager", "handleClanPoliticsManagementSystemMessage() 2 clans happened to call peace treaty at the same time");
                    if (this.getGUID().getGUID() < dbw2.nu().getGUID()) {
                        this.Ro.remove(dbw2.nu());
                        azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                        azo2.a(SFClanPoliticsTypes.WARY);
                        azo3.G(this.MessageDelegator.aKo().getTimeInMillis());
                        azo3.a(SFClanPoliticsTypes.WARY);
                        dbw dbw3 = (dbw)this.MessageDelegator.a(13840, this.getGUID(), dbw2.nu());
                        dbw3.nl(SFClanPoliticsTypes.WARY.ordinal());
                        this.MessageDelegator.w(dbw3);
                        this.Rq.remove(dbw2.nu());
                    }
                    this.Rn.remove(dbw2.nu());
                }
                this.a(dbw2, sFClanPoliticsTypes);
                break;
            }
            case PEACE_TREATY_ACCEPT: {
                if (!this.Rn.containsKey(dbw2.nu())) break;
                this.Rn.remove(dbw2.nu());
                azo2.G(this.MessageDelegator.aKo().getTimeInMillis());
                azo2.a(SFClanPoliticsTypes.WARY);
                azo azo6 = new azo();
                azo6.G(this.MessageDelegator.aKo().getTimeInMillis());
                azo6.brD = SFClanPoliticsTypes.WARY;
                this.Rm.put(dbw2.nu(), azo6);
                this.a(dbw2, SFClanPoliticsTypes.PEACE_TREATY_ACCEPT);
                if (this.Rq.containsKey(dbw2.nu())) {
                    String string = (String)this.Rq.get(dbw2.nu());
                    this.aZ(string);
                    this.Rq.remove(dbw2.nu());
                }
                this.jM.Dj().be(dbw2.nu());
                this.a(dbw2.nu(), SFClanPoliticsTypes.PEACE_TREATY_ACCEPT);
                break;
            }
            case PEACE_TREATY_REJECT: {
                if (!this.Rn.containsKey(dbw2.nu())) break;
                this.Rn.remove(dbw2.nu());
                this.a(dbw2, sFClanPoliticsTypes);
                break;
            }
            case PEACE_TREATY_CANCEL: {
                if (!this.Ro.containsKey(dbw2.nu())) break;
                this.Ro.remove(dbw2.nu());
                this.a(dbw2, sFClanPoliticsTypes);
                break;
            }
            default: {
                dkh.c(5, "SFClanPoliticsManager", "handleClanPoliticsManagementSystemMessage() UNKNOWN PoliticsType: " + (Object)((Object)sFClanPoliticsTypes));
                assert (false);
                break;
            }
        }
        this.nL();
    }

    private void a(llz llz2) {
        if (this.RF.containsKey(llz2.nu())) {
            assert (false) : "War already initiated";
            return;
        }
        this.b(llz2);
        this.RF.put(llz2.nu(), llz2);
    }

    public void b(bxt bxt2) {
        fsj fsj2;
        fsj fsj3;
        Object object;
        Comparable comparable;
        Object object2;
        if (!this.RF.isEmpty()) {
            for (Object object3 : this.RF.values()) {
                object2 = SFClanAccessLevelType.getValueByOrdinal(((llz)object3).anQ());
                comparable = new fsj(((llz)object3).oP());
                object = new fsj(((llz)object3).anR());
                fsj3 = new fsj(((SFClanAccessLevelType)((Object)object2)).toString());
                long l2 = this.MessageDelegator.aKo().getTimeInMillis() - ((llz)object3).cno();
                long l3 = ((llz)object3).cnp() - l2;
                fsj2 = this.F(l3);
                this.jM.b(bxt2.YO(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_OTHERCLAN, new hbe[]{fsj3, object, comparable, fsj2});
            }
        }
        if (!this.RD.isEmpty()) {
            for (Object object3 : this.RD.values()) {
                object2 = (iay)((hir)object3).fGI;
                comparable = (Long)((hir)object3).fGJ;
                object = (bxt)((hir)object3).fGK;
                fsj3 = new fsj(((iay)object2).oP());
                fsj fsj4 = new fsj(Integer.toString(this.jM.CS()));
                fsj fsj5 = new fsj(Integer.toString(this.jM.Df()));
                fsj fsj6 = new fsj(Integer.toString(this.jM.Dg()));
                fsj fsj7 = new fsj(Integer.toString(this.jM.Dh()));
                fsj2 = new fsj(Integer.toString(this.jM.Da().Qm()));
                fsj fsj8 = ((bxt)object).YU();
                fsj fsj9 = ((bxt)object).YP().getAccessLevelNameUtterance();
                long l4 = this.MessageDelegator.aKo().getTimeInMillis() - (Long)comparable;
                long l5 = 300000L - l4;
                fsj fsj10 = this.F(l5);
                this.jM.b(bxt2.YO(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_THISCLAN, fsj9, fsj8, fsj3, fsj4, fsj5, fsj6, fsj7, fsj2, fsj10);
            }
        }
    }

    private void a(gvd gvd2) {
        SFGUID sFGUID = gvd2.Uk;
        SFClanOperationsResult sFClanOperationsResult = this.ak(sFGUID);
        if (!sFClanOperationsResult.isSuccessFull()) {
            this.a(gvd2, sFClanOperationsResult);
            return;
        }
        boolean bl2 = gvd2.hJT;
        int n2 = gvd2.hJS;
        TreeMap treeMap = null;
        boolean bl3 = n2 == Filters$PoliticFilters.PEACE_TREATIES.ordinal();
        int n3 = 0;
        treeMap = bl2 ? (bl3 ? this.Rn : this.Rl) : (bl3 ? this.Ro : this.Rm);
        SFGUID[] sFGUIDArray = null;
        int[] nArray = null;
        int[] nArray2 = null;
        int[] nArray3 = null;
        ktm ktm2 = (ktm)this.MessageDelegator.a(13844, this.getGUID(), gvd2.cC());
        if (treeMap.size() != 0) {
            SFGUID[] sFGUIDArray2 = new SFGUID[treeMap.size()];
            int[] nArray4 = new int[treeMap.size()];
            int[] nArray5 = new int[treeMap.size()];
            int[] nArray6 = new int[treeMap.size()];
            for (Object k2 : treeMap.keySet()) {
                azo azo2;
                SFGUID sFGUID2 = (SFGUID)k2;
                if (bl3) {
                    sFGUIDArray2[n3] = sFGUID2;
                    nArray4[n3] = SFClanPoliticsTypes.ENEMY.ordinal();
                    nArray5[n3] = SFClanPoliticsTypes.ENEMY.ordinal();
                    nArray6[n3] = bl2 ? 0 : 1;
                    ++n3;
                    continue;
                }
                azo azo3 = azo2 = bl2 ? (azo)this.Rl.get(sFGUID2) : (azo)this.Rm.get(sFGUID2);
                if (azo2.brD.ordinal() != n2) continue;
                sFGUIDArray2[n3] = sFGUID2;
                nArray4[n3] = this.Rl.containsKey(sFGUID2) ? ((azo)this.Rl.get((Object)sFGUID2)).brD.ordinal() : SFClanPoliticsTypes.NEUTRAL.ordinal();
                nArray5[n3] = this.Rm.containsKey(sFGUID2) ? ((azo)this.Rm.get((Object)sFGUID2)).brD.ordinal() : SFClanPoliticsTypes.NEUTRAL.ordinal();
                if (azo2.brD == SFClanPoliticsTypes.ENEMY) {
                    nArray6[n3] = this.Rn.containsKey(sFGUID2) ? 0 : (this.Ro.containsKey(sFGUID2) ? 1 : 2);
                }
                ++n3;
            }
            int n4 = gvd2.SU;
            if (n4 > n3 || n4 < 0) {
                n4 = 0;
            }
            int n5 = 0;
            n5 = gvd2.SV + n4 <= n3 ? gvd2.SV : gvd2.SV - (gvd2.SV - (n3 - n4));
            sFGUIDArray = new SFGUID[n5];
            nArray = new int[n5];
            nArray2 = new int[n5];
            nArray3 = new int[n5];
            try {
                System.arraycopy(nArray4, n4, nArray, 0, n5);
                System.arraycopy(nArray5, n4, nArray2, 0, n5);
                System.arraycopy(sFGUIDArray2, n4, sFGUIDArray, 0, n5);
                System.arraycopy(nArray6, n4, nArray3, 0, n5);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                dkh.c(5, "SFClanPoliticsManager", "handleClanPoliticsRequestMessage() Out of Range StartFromIndex[" + n4 + "] Counter[" + n3 + "] ArraySize[" + n5 + "]");
                assert (false);
                sFGUIDArray = null;
                nArray = null;
                nArray2 = null;
                nArray3 = null;
            }
            double d2 = 8.64E7 - ((double)this.MessageDelegator.aKo().getTimeInMillis() - this.tt);
            double d3 = 1200000.0 - ((double)this.MessageDelegator.aKo().getTimeInMillis() - this.tu);
            if (d3 > 0.0 && d3 != -1200000.0) {
                ktm2.kKq = d3;
            }
            if (d2 > 0.0 && this.tt != -1.0) {
                ktm2.kKr = d2;
            }
        }
        ktm2.kKs = sFGUIDArray;
        ktm2.kKt = nArray;
        ktm2.kKu = nArray2;
        ktm2.kKv = nArray3;
        ktm2.cvJ = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
        ktm2.kKp = n3;
        this.MessageDelegator.a(gvd2, ktm2);
        this.MessageDelegator.w(ktm2);
    }

    private void a(axs axs2) {
        Object object;
        if (this.Rl.isEmpty()) {
            hby hby2 = (hby)this.MessageDelegator.a(13930, this.getGUID(), axs2.cC());
            this.MessageDelegator.a(axs2, hby2);
            this.MessageDelegator.w(hby2);
            return;
        }
        boolean bl2 = axs2.boo != null && axs2.boo.length > 0;
        boolean bl3 = axs2.bop != null && axs2.bop.length > 0;
        ArrayList arrayList = kvs.Il(0);
        if (bl3) {
            for (int i2 = 0; i2 < axs2.bop.length; ++i2) {
                arrayList.add(axs2.bop[i2]);
            }
        }
        ArrayList arrayList2 = kvs.Il(0);
        if (bl2) {
            for (int i3 = 0; i3 < axs2.boo.length; ++i3) {
                arrayList2.add(axs2.boo[i3]);
            }
        }
        ArrayList arrayList3 = kvs.cgy();
        for (Map.Entry entry : this.Rl.entrySet()) {
            object = (azo)entry.getValue();
            if (bl3 && !arrayList.contains(object.brD.ordinal()) || bl2 && !arrayList2.contains(entry.getKey())) continue;
            arrayList3.add(new gms(entry.getKey(), object));
        }
        int n2 = arrayList3.size();
        if (n2 == 0) {
            object = (hby)this.MessageDelegator.a(13930, this.getGUID(), axs2.cC());
            this.MessageDelegator.a(axs2, (SFMessageBase)object);
            this.MessageDelegator.w((SFMessageBase)object);
            return;
        }
        if (!bl2 && !axs2.boq) {
            List list;
            int n3;
            block14: {
                int n4 = axs2.SU;
                if (n4 > n2 || n4 < 0) {
                    n4 = 0;
                }
                n3 = 0;
                n3 = axs2.SV + n4 <= n2 ? axs2.SV : axs2.SV - (axs2.SV - (n2 - n4));
                list = kvs.cgy();
                try {
                    list = arrayList3.subList(n4, n3);
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    dkh.c(5, "SFClanPoliticsManager", "handleClanPoliticsRelationsRequestMessage() Out of Range StartFromIndex[" + n4 + "] Counter[" + n2 + "] ArraySize[" + n3 + "]");
                    if (s) break block14;
                    throw new AssertionError();
                }
            }
            SFGUID[] sFGUIDArray = new SFGUID[n3];
            int[] nArray = new int[n3];
            int n5 = 0;
            for (gms gms2 : list) {
                sFGUIDArray[n5] = (SFGUID)gms2.fGI;
                nArray[n5] = ((azo)gms2.fGJ).brD.ordinal();
                ++n5;
            }
            hby hby3 = (hby)this.MessageDelegator.a(13930, this.getGUID(), axs2.cC());
            this.MessageDelegator.a(axs2, hby3);
            hby3.boo = sFGUIDArray;
            hby3.bop = nArray;
            hby3.hRQ = list.size();
            this.MessageDelegator.w(hby3);
            return;
        }
        if (axs2.SU != -1 || axs2.SV != 0) {
            dkh.c(5, "SFClanPoliticsManager", "handleClanPoliticsRelationsRequestMessage() Searching for specific clans does not needs paging");
            object = (hby)this.MessageDelegator.a(13930, this.getGUID(), axs2.cC());
            this.MessageDelegator.a(axs2, (SFMessageBase)object);
            this.MessageDelegator.w((SFMessageBase)object);
            return;
        }
        object = new SFGUID[arrayList3.size()];
        int[] nArray = new int[arrayList3.size()];
        int n6 = 0;
        for (gms gms3 : arrayList3) {
            object[n6] = (SFGUID)gms3.fGI;
            nArray[n6] = ((azo)gms3.fGJ).brD.ordinal();
            ++n6;
        }
        hby hby4 = (hby)this.MessageDelegator.a(13930, this.getGUID(), axs2.cC());
        this.MessageDelegator.a(axs2, hby4);
        hby4.boo = object;
        hby4.bop = nArray;
        this.MessageDelegator.w(hby4);
    }

    private void a(kst kst2) {
        int n2;
        SFGUID sFGUID = kst2.kc;
        SFClanOperationsResult sFClanOperationsResult = this.ak(sFGUID);
        if (!sFClanOperationsResult.isSuccessFull()) {
            this.a(kst2, sFClanOperationsResult, null, null, 0);
            return;
        }
        SFGUID[] sFGUIDArray = this.nC();
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.a(kst2, SFClanOperationsResult.OPERATION_SUCCESSFULL, null, null, 0);
            return;
        }
        int n3 = kst2.SU;
        if (n3 > sFGUIDArray.length || n3 < 0) {
            n3 = 0;
        }
        int n4 = 0;
        n4 = 20 + n3 <= sFGUIDArray.length ? 20 : 20 - (20 - (sFGUIDArray.length - n3));
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        for (n2 = n3; n2 < n4; ++n2) {
            SFGUID sFGUID2 = sFGUIDArray[n2];
            if (this.Rn.containsKey(sFGUID2)) {
                arrayList.add(sFGUID2);
                arrayList2.add(Boolean.TRUE);
                continue;
            }
            if (!this.Ro.containsKey(sFGUID2)) continue;
            arrayList.add(sFGUID2);
            arrayList2.add(Boolean.FALSE);
        }
        n2 = this.Rn.size() + this.Ro.size();
        this.a(kst2, SFClanOperationsResult.OPERATION_SUCCESSFULL, arrayList, arrayList2, n2);
    }

    private SFGUID[] nC() {
        if (this.Rl.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (SFGUID sFGUID : this.Rl.keySet()) {
            azo azo2 = (azo)this.Rl.get(sFGUID);
            if (azo2.brD != SFClanPoliticsTypes.ENEMY) continue;
            arrayList.add(sFGUID);
        }
        return arrayList.toArray(new SFGUID[arrayList.size()]);
    }

    private void a(kst kst2, SFClanOperationsResult sFClanOperationsResult, List list, List list2, int n2) {
        ivi ivi2 = (ivi)this.MessageDelegator.a(13870, this.jM.getGUID(), kst2.cC());
        boolean[] blArray = null;
        if (list != null) {
            blArray = new boolean[list2.size()];
            for (int i2 = 0; i2 < list2.size(); ++i2) {
                blArray[i2] = (Boolean)list2.get(i2);
            }
            ivi2.boo = list.toArray(new SFGUID[list.size()]);
        } else {
            ivi2.boo = null;
        }
        ivi2.jiT = blArray;
        ivi2.cW = sFClanOperationsResult.ordinal();
        ivi2.jiS = n2;
        this.MessageDelegator.a(kst2, ivi2);
        this.MessageDelegator.w(ivi2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFClanPoliticsTypes sFClanPoliticsTypes) {
        ipp ipp2 = (ipp)this.MessageDelegator.a(3587, this.getGUID(), bvd.cZm);
        ipp2.jbu = this.jM.getGUID();
        ipp2.jbv = sFGUID;
        ipp2.jbw = sFGUID2;
        ipp2.emM = sFClanPoliticsTypes.ordinal();
        this.MessageDelegator.w(ipp2);
    }

    private void a(SFGUID sFGUID, SFClanPoliticsTypes sFClanPoliticsTypes) {
        this.jM.Dd().a(sFGUID, sFClanPoliticsTypes);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, boolean bl2) {
        this.c(sFGUID, this.jV);
        this.Rt.put(this.jV, new gms(sFGUID2, bl2));
        ++this.jV;
    }

    private void h(SFGUID sFGUID, SFGUID sFGUID2) {
        this.c(sFGUID, this.jV);
        this.Ru.put(this.jV, sFGUID2);
        ++this.jV;
    }

    private void i(SFGUID sFGUID, SFGUID sFGUID2) {
        this.c(sFGUID, this.jV);
        this.Rw.put(this.jV, sFGUID2);
        ++this.jV;
    }

    private void j(SFGUID sFGUID, SFGUID sFGUID2) {
        this.c(sFGUID, this.jV);
        this.Rx.put(this.jV, sFGUID2);
        ++this.jV;
    }

    private void k(SFGUID sFGUID, SFGUID sFGUID2) {
        this.c(sFGUID, this.jV);
        this.Rv.put(this.jV, sFGUID2);
        ++this.jV;
    }

    private void aV(SFGUID sFGUID) {
        this.c(sFGUID, this.jV);
        this.jU.add(this.jV);
        ++this.jV;
    }

    private void c(SFGUID sFGUID, int n2) {
        aul aul2 = (aul)this.MessageDelegator.a(13825, this.getGUID(), sFGUID);
        aul2.j(n2);
        this.MessageDelegator.w(aul2);
    }

    private void a(dbw dbw2, SFClanPoliticsTypes sFClanPoliticsTypes) {
        Enum enum_;
        if (!SFClanAccessLevelType.isValidOrdinal(dbw2.anQ())) {
            dbw2.nq(SFClanAccessLevelType.NoMember.ordinal());
        }
        fsj fsj2 = new fsj(dbw2.oP());
        fsj fsj3 = new fsj(Integer.toString(dbw2.anP()));
        fsj fsj4 = new fsj(Integer.toString(dbw2.Df()));
        fsj fsj5 = new fsj(Integer.toString(dbw2.Dg()));
        fsj fsj6 = new fsj(Integer.toString(dbw2.anN()));
        fsj fsj7 = new fsj(Integer.toString(dbw2.anO()));
        fsj fsj8 = new fsj("");
        fsj fsj9 = new fsj("");
        if (dbw2.anQ() != -1 && dbw2.anR() != null) {
            enum_ = SFClanAccessLevelType.getValueByOrdinal(dbw2.anQ());
            fsj8 = new fsj(dbw2.anR());
            fsj9 = new fsj(((SFClanAccessLevelType)enum_).toString());
        }
        switch (sFClanPoliticsTypes) {
            case ALLIED: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_OTHERCLAN;
                break;
            }
            case ENEMY: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_OTHERCLAN;
                break;
            }
            case FRIEND: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_OTHERCLAN;
                break;
            }
            case NEUTRAL: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_OTHERCLAN;
                break;
            }
            case WARY: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_OFFER: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_ACCEPT: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_CANCEL: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_REJECT: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED_OTHERCLAN;
                break;
            }
            case WAR_EXPIRED: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_WAR_EXPIRED;
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_WAR_EXPIRED, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
                return;
            }
            default: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_OTHERCLAN;
                assert (false);
                break;
            }
        }
        this.jM.a((SFChatConstants$ChatNotificationType)enum_, fsj9, fsj8, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
    }

    private void b(llz llz2) {
        if (!SFClanAccessLevelType.isValidOrdinal(llz2.anQ())) {
            llz2.nq(SFClanAccessLevelType.NoMember.ordinal());
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(llz2.anQ());
        fsj fsj2 = new fsj(llz2.oP());
        fsj fsj3 = new fsj(llz2.anR());
        fsj fsj4 = new fsj(sFClanAccessLevelType.toString());
        long l2 = this.MessageDelegator.aKo().getTimeInMillis() - llz2.cno();
        long l3 = llz2.cnp() - l2;
        fsj fsj5 = this.F(l3);
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_OTHERCLAN, fsj4, fsj3, fsj2, fsj5);
    }

    private void a(iiy iiy2) {
        if (iiy2.ac() == -100) {
            this.b(iiy2);
            return;
        }
        fsj fsj2 = new fsj(iiy2.oP());
        fsj fsj3 = new fsj(Integer.toString(iiy2.bEY()));
        fsj fsj4 = new fsj(Integer.toString(iiy2.Df()));
        fsj fsj5 = new fsj(Integer.toString(iiy2.Dg()));
        fsj fsj6 = new fsj(Integer.toString(iiy2.Dh()));
        fsj fsj7 = new fsj(Integer.toString(iiy2.bEZ()));
        gms gms2 = (gms)this.Rt.remove(iiy2.ac());
        if (gms2 != null) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType;
            fsj fsj8;
            fsj fsj9;
            SFGUID sFGUID = (SFGUID)gms2.fGI;
            bxt bxt2 = this.jM.bQ(sFGUID);
            if (bxt2 != null) {
                fsj9 = new fsj(bxt2.YR());
                fsj8 = new fsj(bxt2.YP().toString());
            } else {
                fsj9 = new fsj("Unknown Name");
                fsj8 = new fsj("Unknown Rank");
            }
            azo azo2 = (azo)this.Rl.get(iiy2.nu());
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2 = null;
            if (azo2 != null) {
                switch (azo2.Ha()) {
                    case ALLIED: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_GLOBAL;
                        break;
                    }
                    case ENEMY: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_GLOBAL;
                        break;
                    }
                    case FRIEND: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_GLOBAL;
                        break;
                    }
                    case WARY: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_GLOBAL;
                        break;
                    }
                    case PEACE_TREATY_OFFER: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED;
                        break;
                    }
                    default: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_GLOBAL;
                        break;
                    }
                }
            } else {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL;
            }
            this.jM.a(sFChatConstants$ChatNotificationType, fsj8, fsj9, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
            if (sFChatConstants$ChatNotificationType2 != null) {
                fsj fsj10 = new fsj(this.jM.oP());
                this.jM.b(sFChatConstants$ChatNotificationType2, fsj10, fsj2);
                if (((Boolean)gms2.fGJ).booleanValue()) {
                    fsj fsj11 = this.F(300000L);
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_THISCLAN, fsj8, fsj9, new fsj(iiy2.oP()), fsj11);
                    this.a(iiy2.nu(), bxt2);
                }
            }
            return;
        }
        SFGUID sFGUID = (SFGUID)this.Ru.remove(iiy2.ac());
        if (sFGUID != null) {
            fsj fsj12;
            fsj fsj13;
            bxt bxt3 = this.jM.bQ(sFGUID);
            if (bxt3 != null) {
                fsj13 = new fsj(bxt3.YR());
                fsj12 = new fsj(bxt3.YP().toString());
            } else {
                fsj13 = new fsj("Unknown Name");
                fsj12 = new fsj("Unknown Rank");
            }
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED, fsj12, fsj13, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
            return;
        }
        sFGUID = (SFGUID)this.Rv.remove(iiy2.ac());
        if (sFGUID != null) {
            fsj fsj14;
            fsj fsj15;
            bxt bxt4 = this.jM.bQ(sFGUID);
            if (bxt4 != null) {
                fsj15 = new fsj(bxt4.YR());
                fsj14 = new fsj(bxt4.YP().toString());
            } else {
                fsj15 = new fsj("Unknown Name");
                fsj14 = new fsj("Unknown Rank");
            }
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED, fsj14, fsj15, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
            this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_GLOBAL, new fsj(this.jM.oP()), fsj2);
            return;
        }
        sFGUID = (SFGUID)this.Rw.remove(iiy2.ac());
        if (sFGUID != null) {
            fsj fsj16;
            fsj fsj17;
            bxt bxt5 = this.jM.bQ(sFGUID);
            if (bxt5 != null) {
                fsj17 = new fsj(bxt5.YR());
                fsj16 = new fsj(bxt5.YP().toString());
            } else {
                fsj17 = new fsj("Unknown Name");
                fsj16 = new fsj("Unknown Rank");
            }
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED, fsj16, fsj17, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
            return;
        }
        sFGUID = (SFGUID)this.Rx.remove(iiy2.ac());
        if (sFGUID != null) {
            fsj fsj18;
            fsj fsj19;
            bxt bxt6 = this.jM.bQ(sFGUID);
            if (bxt6 != null) {
                fsj19 = new fsj(bxt6.YR());
                fsj18 = new fsj(bxt6.YP().toString());
            } else {
                fsj19 = new fsj("Unknown Name");
                fsj18 = new fsj("Unknown Rank");
            }
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED, fsj18, fsj19, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
            return;
        }
        boolean bl2 = this.jU.remove((Object)iiy2.ac());
        if (bl2) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_WAR_EXPIRED, fsj2, fsj3, fsj4, fsj5, fsj6, fsj7);
            return;
        }
    }

    public void am(SFGUID sFGUID) {
        this.Rr = sFGUID;
    }

    public boolean an(SFGUID sFGUID) {
        if (this.Rr == null) {
            return false;
        }
        return this.Rr.equals(sFGUID);
    }

    public void nD() {
        this.Rr = null;
    }

    public SFGUID nE() {
        return this.Rr;
    }

    public void ao(SFGUID sFGUID) {
        this.Rr = sFGUID;
    }

    public double nF() {
        return this.tu;
    }

    public void q(double d2) {
        this.tu = d2;
    }

    public double nG() {
        return this.tt;
    }

    public void r(double d2) {
        this.tt = d2;
    }

    public TreeMap nH() {
        return this.Rm;
    }

    public Map nI() {
        return this.Ro;
    }

    public TreeMap nJ() {
        return this.Rl;
    }

    public Map nK() {
        return this.Rn;
    }

    private void nL() {
        int n2 = 0;
        for (azo azo2 : this.Rm.values()) {
            assert (azo2 != null);
            n2 += azo2.Ha().getScore();
        }
        this.jM.fH(n2);
    }

    private void nM() {
        int n2 = 0;
        for (azo azo2 : this.Rl.values()) {
            assert (azo2 != null);
            n2 += azo2.Ha().getScore();
        }
        this.jM.fI(n2);
    }

    public SFGUID ed() {
        return this.jR;
    }

    public void p(SFGUID sFGUID) {
        this.jR = sFGUID;
    }

    public void c(bxt bxt2) {
        if (bxt2.uC() && bxt2.uD() > 0) {
            this.f(bxt2);
        }
    }

    public void d(bxt bxt2) {
        if (bxt2.uC() && bxt2.uD() > 0) {
            this.e(bxt2);
        }
    }

    public void a(bxt bxt2) {
        if (bxt2.uC() && bxt2.uD() > 0) {
            this.f(bxt2);
        }
    }

    private void nN() {
        if (this.Rl.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.Rl.entrySet()) {
            if (((azo)entry.getValue()).brD == null || !((azo)entry.getValue()).brD.equals((Object)SFClanPoliticsTypes.ALLIED) && !((azo)entry.getValue()).brD.equals((Object)SFClanPoliticsTypes.ENEMY)) continue;
            this.c((SFGUID)entry.getKey(), -100);
        }
    }

    private void b(iiy iiy2) {
        if (iiy2.nu() == null) {
            dkh.c(5, "SFClanPoliticsManager", "handleClanNameResponse() ClanGUID == null");
            return;
        }
        if (iiy2.oP() == null) {
            dkh.c(5, "SFClanPoliticsManager", "handleClanNameResponse() Clan Name == null");
            return;
        }
        if (iiy2.oP().isEmpty()) {
            dkh.c(5, "SFClanPoliticsManager", "handleClanNameResponse() Clan Name is empty");
            return;
        }
        azo azo2 = (azo)this.Rl.get(iiy2.nu());
        if (azo2 == null) {
            dkh.c(5, "SFClanPoliticsManager", "handleClanNameResponse() Could not find key for this: " + iiy2.oP());
            return;
        }
        if (azo2.brD == SFClanPoliticsTypes.ALLIED) {
            if (this.Rp.containsKey(iiy2.nu())) {
                assert (false);
            } else {
                this.Rp.put(iiy2.nu(), iiy2.oP());
                this.aY(iiy2.oP());
            }
        } else if (azo2.brD == SFClanPoliticsTypes.ENEMY) {
            if (this.Rq.containsKey(iiy2.nu())) {
                assert (false);
            } else {
                this.Rq.put(iiy2.nu(), iiy2.oP());
                this.ba(iiy2.oP());
            }
        }
    }

    private void e(bxt bxt2) {
        SFGUID sFGUID = new SFGUID(bxt2.uD(), bvd.cXf.getObjectSpaceGUID(), bvd.cXf.getObjectGUID());
        aeu aeu2 = (aeu)this.MessageDelegator.a(13906, this.getGUID(), sFGUID);
        aeu2.anE = null;
        aeu2.RV = 5;
        this.MessageDelegator.w(aeu2);
    }

    private void f(bxt bxt2) {
        aeu aeu2;
        SFGUID sFGUID;
        int n2;
        int n3;
        Iterator iterator;
        if (this.Rl.isEmpty()) {
            return;
        }
        String[] stringArray = null;
        if (!this.Rq.isEmpty()) {
            iterator = this.Rq.values().iterator();
            n3 = 0;
            do {
                n2 = n3 + 100 < this.Rq.size() ? 100 : this.Rq.size() - n3;
                n3 += n2;
                stringArray = new String[n2];
                assert (iterator.hasNext());
                for (int i2 = 0; i2 < n2; ++i2) {
                    stringArray[i2] = (String)iterator.next();
                }
                sFGUID = new SFGUID(bxt2.uD(), bvd.cXf.getObjectSpaceGUID(), bvd.cXf.getObjectGUID());
                aeu2 = (aeu)this.MessageDelegator.a(13906, this.getGUID(), sFGUID);
                aeu2.anE = stringArray;
                aeu2.RV = 1;
                this.MessageDelegator.w(aeu2);
            } while (n3 < this.Rq.size());
        }
        if (!this.Rp.isEmpty()) {
            iterator = this.Rp.values().iterator();
            n3 = 0;
            do {
                n2 = n3 + 100 < this.Rp.size() ? 100 : this.Rp.size() - n3;
                n3 += n2;
                stringArray = new String[n2];
                assert (iterator.hasNext());
                for (int i3 = 0; i3 < n2; ++i3) {
                    stringArray[i3] = (String)iterator.next();
                }
                sFGUID = new SFGUID(bxt2.uD(), bvd.cXf.getObjectSpaceGUID(), bvd.cXf.getObjectGUID());
                aeu2 = (aeu)this.MessageDelegator.a(13906, this.getGUID(), sFGUID);
                aeu2.anE = stringArray;
                aeu2.RV = 3;
                this.MessageDelegator.w(aeu2);
            } while (n3 < this.Rp.size());
        }
    }

    private void aX(String string) {
        String[] stringArray = new String[]{string};
        aeu aeu2 = (aeu)this.MessageDelegator.a(13906, this.getGUID(), bvd.cXf);
        aeu2.anE = stringArray;
        aeu2.RV = 4;
        this.jM.n(aeu2);
    }

    private void aY(String string) {
        String[] stringArray = new String[]{string};
        aeu aeu2 = (aeu)this.MessageDelegator.a(13906, this.getGUID(), bvd.cXf);
        aeu2.anE = stringArray;
        aeu2.RV = 3;
        this.jM.n(aeu2);
    }

    private void aZ(String string) {
        String[] stringArray = new String[]{string};
        aeu aeu2 = (aeu)this.MessageDelegator.a(13906, this.getGUID(), bvd.cXf);
        aeu2.anE = stringArray;
        aeu2.RV = 2;
        this.jM.n(aeu2);
    }

    private void ba(String string) {
        String[] stringArray = new String[]{string};
        aeu aeu2 = (aeu)this.MessageDelegator.a(13906, this.getGUID(), bvd.cXf);
        aeu2.anE = stringArray;
        aeu2.RV = 1;
        this.jM.n(aeu2);
    }

    public void ee() {
        btf btf2;
        for (SFGUID sFGUID : this.Rl.keySet()) {
            btf2 = (btf)this.MessageDelegator.a(13922, this.getGUID(), sFGUID);
            btf2.L = this.jM.getGUID();
            this.MessageDelegator.w(btf2);
        }
        for (SFGUID sFGUID : this.Rm.keySet()) {
            btf2 = (btf)this.MessageDelegator.a(13922, this.getGUID(), sFGUID);
            btf2.L = this.jM.getGUID();
            this.MessageDelegator.w(btf2);
        }
        for (SFGUID sFGUID : this.Rn.keySet()) {
            if (this.Rl.containsKey(sFGUID) || this.Rm.containsKey(sFGUID)) continue;
            btf2 = (btf)this.MessageDelegator.a(13922, this.getGUID(), sFGUID);
            btf2.L = this.jM.getGUID();
            this.MessageDelegator.w(btf2);
        }
        for (SFGUID sFGUID : this.Ro.keySet()) {
            if (this.Rl.containsKey(sFGUID) || this.Rm.containsKey(sFGUID) || this.Rn.containsKey(sFGUID)) continue;
            btf2 = (btf)this.MessageDelegator.a(13922, this.getGUID(), sFGUID);
            btf2.L = this.jM.getGUID();
            this.MessageDelegator.w(btf2);
        }
    }

    private void a(btf btf2) {
        String string;
        this.Rl.remove(btf2.L);
        this.Rm.remove(btf2.L);
        String string2 = (String)this.Rp.remove(btf2.L);
        if (string2 != null) {
            this.aX(string2);
        }
        if ((string = (String)this.Rq.remove(btf2.L)) != null) {
            this.aZ(string);
        }
        this.Rn.remove(btf2.L);
        this.Ro.remove(btf2.L);
    }

    private fsj F(long l2) {
        long l3 = TimeUnit.MILLISECONDS.toMinutes(l2);
        long l4 = TimeUnit.MILLISECONDS.toSeconds(l2);
        long l5 = l4 - TimeUnit.MINUTES.toSeconds(l3);
        String string = String.format("%d min, %d sec", l3, l5);
        return new fsj(string);
    }

    private void bVJ() {
        for (Map.Entry entry : this.Rl.entrySet()) {
            Double d2;
            Double d3;
            Object object;
            azo azo2 = (azo)entry.getValue();
            if (azo2.brD != SFClanPoliticsTypes.ENEMY) continue;
            SFGUID sFGUID = (SFGUID)entry.getKey();
            if (this.jM.getGUID().getGUID() <= sFGUID.getGUID()) continue;
            long l2 = (long)azo2.brE;
            if (this.jM.Dj().kl(sFGUID) || this.MessageDelegator.aKo().getTimeInMillis() < l2 + 604800000L) continue;
            this.tu = this.MessageDelegator.aKo().getTimeInMillis();
            azo2.brD = SFClanPoliticsTypes.WARY;
            azo2.brE = this.MessageDelegator.aKo().getTimeInMillis();
            azo azo3 = (azo)this.Rm.get(sFGUID);
            if (azo3 == null) {
                assert (false);
                object = new azo();
                ((azo)object).brD = SFClanPoliticsTypes.WARY;
                ((azo)object).brE = this.MessageDelegator.aKo().getTimeInMillis();
                this.Rm.put(sFGUID, object);
            } else {
                azo3.brD = SFClanPoliticsTypes.WARY;
                azo3.brE = this.MessageDelegator.aKo().getTimeInMillis();
            }
            object = (String)this.Rq.remove(sFGUID);
            if (object != null) {
                this.aZ((String)object);
            }
            if ((d3 = (Double)this.Rn.remove(sFGUID)) != null) {
                // empty if block
            }
            if ((d2 = (Double)this.Ro.remove(sFGUID)) != null) {
                // empty if block
            }
            this.aV(sFGUID);
            this.a(sFGUID, SFClanPoliticsTypes.WAR_EXPIRED);
            this.a(sFGUID, bvd.cVR, SFClanPoliticsTypes.WAR_EXPIRED);
            this.a(SFClanPoliticsTypes.WAR_EXPIRED, sFGUID, null);
        }
    }
}

