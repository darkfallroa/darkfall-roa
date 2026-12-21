// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class fs
extends esw {
    private static final boolean jG = true;
    private static final boolean jH = true;
    private static final boolean jI = true;
    private static final boolean jJ = true;
    private static final boolean jK = true;
    private static final int jL = 100;
    private asd jM = null;
    private TreeSet jN = kvs.cgK();
    private SFGuardTowerKOSPolicy jO = SFGuardTowerKOSPolicy.KillOnlyEnemies;
    private Set jP = kvs.cgA();
    private Set jQ = kvs.cgA();
    private SFGUID jR;
    private Map jS = kvs.cgz();
    private Map jT = kvs.cgz();
    private int jV = 0;

    public fs(asd asd2) {
        this.jM = asd2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void a(fqc fqc2) {
        fqc2.L = this.jM.getGUID();
        fqc2.fqU = this.jO.ordinal();
        fqc2.gmL = this.jN.toArray(new SFGUID[this.jN.size()]);
    }

    private void a(asf asf2) {
        clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), asf2.cC());
        clz2.jR = asf2.jR;
        clz2.bu = asf2.bu;
        clz2.bT = this.getGUID();
        if (!(asf2.aH instanceof fqc)) {
            dkh.c(5, "SFClanKOSManager", "handlePersistenceManagerApplyDataRequestMessage: Storable of wrong type: " + asf2.aH);
            clz2.fm = false;
            this.MessageDelegator.d(clz2);
            assert (false);
            return;
        }
        fqc fqc2 = (fqc)asf2.aH;
        this.a(asf2.jR, fqc2);
        clz2.fm = true;
        this.MessageDelegator.d(clz2);
    }

    private void a(SFGUID sFGUID, fqc fqc2) {
        if (!this.jN.isEmpty()) {
            dkh.c(5, "SFClanKOSManager", "restoreFromStorable: Already have entries in PlayerKOSList for " + this.jM);
            this.jN.clear();
            assert (false);
        }
        for (Cloneable cloneable : fqc2.gmL) {
            this.jN.add(cloneable);
        }
        this.jR = sFGUID;
        this.jO = SFGuardTowerKOSPolicy.getValueByOrdinal(fqc2.fqU);
        if (!this.jN.isEmpty()) {
            for (SFGUID sFGUID2 : this.jN) {
                Cloneable cloneable;
                fxo fxo2 = new fxo();
                fxo2.gYP = sFGUID2.getObjectSpaceGUID();
                fxo2.gYN = 4;
                cloneable = (icx)this.MessageDelegator.a(26884, this.getGUID(), bvd.cWd);
                ((icx)cloneable).jse = true;
                ((icx)cloneable).dzq = fxo2;
                this.MessageDelegator.w((SFMessageBase)cloneable);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13861: {
                this.a((jco)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13863: {
                this.a((fgz)sFMessageBase);
                break;
            }
            case 13871: {
                this.a((jvd)sFMessageBase);
                break;
            }
            case 13873: {
                this.a((ewf)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            case 26885: {
                this.a((fgk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(jco jco2) {
        if (!SFClanKOSOperationType.isValidOrdinal(jco2.FO) || jco2.jvY == null) {
            this.a(jco2, SFClanKOSOperationResultType.ERROR_IN_PROCESSING);
            return;
        }
        if (!this.jM.bL(jco2.kc)) {
            this.a(jco2, SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN);
            return;
        }
        SFClanKOSOperationType sFClanKOSOperationType = SFClanKOSOperationType.getValueByOrdinal(jco2.FO);
        bxt bxt2 = this.jM.bQ(jco2.kc);
        if (!bxt2.YP().canPerformKillOnSightOperation()) {
            this.a(jco2, SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK);
            return;
        }
        switch (sFClanKOSOperationType) {
            case AddPlayer: {
                if (this.jN.size() >= 100) {
                    this.a(jco2, SFClanKOSOperationResultType.KOS_LIST_FULL);
                    break;
                }
                if (this.jN.contains(jco2.jvY)) {
                    this.a(jco2, SFClanKOSOperationResultType.PLAYER_ALREADY_ON_KOSLIST);
                    break;
                }
                if (this.jM.bL(jco2.jvY)) {
                    this.a(jco2, SFClanKOSOperationResultType.PLAYER_MEMBER_OF_CLAN);
                    break;
                }
                this.a(bxt2, jco2.jvY);
                this.a(jco2, SFClanKOSOperationResultType.PLAYER_ADDED_IN_KOS_LIST);
                break;
            }
            case RemovePlayer: {
                if (!this.jN.contains(jco2.jvY)) {
                    this.a(jco2, SFClanKOSOperationResultType.PLAYER_NOT_IN_KOS_LIST);
                    break;
                }
                this.b(bxt2, jco2.jvY);
                this.a(jco2, SFClanKOSOperationResultType.PLAYER_REMOVED_FROM_KOS_LIST);
                break;
            }
            default: {
                this.a(jco2, SFClanKOSOperationResultType.ERROR_IN_PROCESSING);
            }
        }
    }

    private void a(jvd jvd2) {
        ept ept2 = (ept)this.MessageDelegator.a(13872, this.jM.getGUID(), jvd2.cC());
        this.MessageDelegator.a(jvd2, ept2);
        if (!SFGuardTowerKOSPolicy.isSafeOrdinal(jvd2.bVd())) {
            ept2.rg(SFClanKOSOperationResultType.ERROR_IN_PROCESSING.ordinal());
            this.MessageDelegator.w(ept2);
            return;
        }
        SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy = SFGuardTowerKOSPolicy.getValueByOrdinal(jvd2.bVd());
        if (!this.jM.bL(jvd2.kc)) {
            ept2.rg(SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal());
            this.MessageDelegator.w(ept2);
            return;
        }
        bxt bxt2 = this.jM.bQ(jvd2.kc);
        if (!bxt2.YP().canChangeGuardPolicy()) {
            ept2.rg(SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal());
            this.MessageDelegator.w(ept2);
            return;
        }
        if (sFGuardTowerKOSPolicy == this.jO) {
            ept2.rg(SFClanKOSOperationResultType.GUARD_KOS_POLICY_CHANGED.ordinal());
            this.MessageDelegator.w(ept2);
            return;
        }
        this.jO = sFGuardTowerKOSPolicy;
        ept2.rg(SFClanKOSOperationResultType.GUARD_KOS_POLICY_CHANGED.ordinal());
        this.MessageDelegator.w(ept2);
        fsj fsj2 = new fsj(bxt2.YP().toString());
        fsj fsj3 = new fsj(bxt2.YR());
        fsj fsj4 = new fsj(this.jO.toString());
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GUARDTOWER_KOS_POLICY_CHANGED, fsj2, fsj3, fsj4);
        this.jM.Da().c(this.jO);
    }

    private void a(jco jco2, SFClanKOSOperationResultType sFClanKOSOperationResultType) {
        kdg kdg2 = (kdg)this.MessageDelegator.a(13862, this.getGUID(), jco2.cC());
        this.MessageDelegator.a(jco2, kdg2);
        kdg2.kkH = sFClanKOSOperationResultType.ordinal();
        this.MessageDelegator.w(kdg2);
    }

    private void n(SFGUID sFGUID) {
        this.jN.add(sFGUID);
        this.jM.Da().dn(sFGUID);
    }

    private void o(SFGUID sFGUID) {
        this.jN.remove(sFGUID);
        this.jM.Da().do(sFGUID);
    }

    private void a(bxt bxt2, SFGUID sFGUID) {
        this.b(sFGUID, this.jV);
        this.jS.put(this.jV, bxt2);
        ++this.jV;
        this.n(sFGUID);
    }

    private void b(bxt bxt2, SFGUID sFGUID) {
        this.b(sFGUID, this.jV);
        this.jT.put(this.jV, bxt2);
        ++this.jV;
        this.o(sFGUID);
    }

    public void a(bxt bxt2) {
        if (!this.jN.contains(bxt2.YO())) {
            return;
        }
        this.o(bxt2.YO());
        fsj fsj2 = new fsj(bxt2.YR());
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_KOSLIST_REMOVED_BECAUSE_OF_CLAN_JOIN, fsj2);
    }

    private void b(SFGUID sFGUID, int n2) {
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        gmi2.j(n2);
        gmi2.mP(false);
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        bxt bxt2 = (bxt)this.jS.remove(aem2.ac());
        if (bxt2 != null) {
            this.b(aem2, bxt2, true);
            this.a(aem2, bxt2, true);
            return;
        }
        bxt2 = (bxt)this.jT.remove(aem2.ac());
        if (bxt2 != null) {
            this.b(aem2, bxt2, false);
            this.a(aem2, bxt2, false);
        }
    }

    private void a(fgz fgz2) {
        SFGUID sFGUID = fgz2.oy();
        assert (sFGUID != null);
        bx bx2 = (bx)this.MessageDelegator.a(13864, this.jM.getGUID(), fgz2.cC());
        this.MessageDelegator.a(fgz2, bx2);
        if (!this.jM.bL(sFGUID)) {
            bx2.cW = SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal();
            this.MessageDelegator.w(bx2);
            return;
        }
        bxt bxt2 = this.jM.bQ(sFGUID);
        if (!bxt2.YP().canSeeKillOnSight()) {
            bx2.cW = SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal();
            this.MessageDelegator.w(bx2);
            return;
        }
        if (this.jN.isEmpty()) {
            bx2.cW = SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal();
            this.MessageDelegator.w(bx2);
            return;
        }
        int n2 = fgz2.SU;
        if (n2 > this.jN.size() || n2 < 0) {
            n2 = 0;
        }
        int n3 = 0;
        n3 = fgz2.SV + n2 <= this.jN.size() ? fgz2.SV : fgz2.SV - (fgz2.SV - (this.jN.size() - n2));
        SFGUID[] sFGUIDArray = new SFGUID[n3];
        SFGUID[] sFGUIDArray2 = new SFGUID[this.jN.size()];
        int n4 = 0;
        Iterator iterator = this.jN.iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID2;
            sFGUIDArray2[n4] = sFGUID2 = (SFGUID)iterator.next();
            ++n4;
        }
        System.arraycopy(sFGUIDArray2, n2, sFGUIDArray, 0, sFGUIDArray.length);
        bx2.cX = sFGUIDArray;
        bx2.cW = SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal();
        bx2.cY = this.jN.size();
        this.MessageDelegator.w(bx2);
    }

    private void a(ewf ewf2) {
        elk elk2 = (elk)this.MessageDelegator.a(13874, this.jM.getGUID(), ewf2.cC());
        this.MessageDelegator.a(ewf2, elk2);
        elk2.qE(this.jO.ordinal());
        this.MessageDelegator.w(elk2);
    }

    private void a(aem aem2, bxt bxt2, boolean bl2) {
        if (bl2) {
            // empty if block
        }
        if (!bl2) {
            // empty if block
        }
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(bxt2.YP().toString());
        fsj fsj4 = new fsj(bxt2.YR());
        if (bl2) {
            this.jM.b(aem2.cC(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_ADDED, fsj3, fsj4, fsj2);
        } else {
            this.jM.b(aem2.cC(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_REMOVED, fsj3, fsj4, fsj2);
        }
    }

    private void b(aem aem2, bxt bxt2, boolean bl2) {
        boolean bl3;
        if (bl2) {
            // empty if block
        }
        if (!bl2) {
            // empty if block
        }
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(bxt2.YP().toString());
        fsj fsj4 = new fsj(bxt2.YR());
        fsj fsj5 = new fsj(aem2.us() + " " + aem2.ut());
        fsj fsj6 = null;
        fsj fsj7 = null;
        boolean bl4 = bl3 = aem2.nu() == null || aem2.oP() == null;
        if (!bl3) {
            fsj6 = new fsj(aem2.oP());
            fsj7 = new fsj(SFClanAccessLevelType.getValueByOrdinal(aem2.uB()).toString());
        }
        if (bl2) {
            if (bl3) {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NOCLAN_PLAYER_ADDED, fsj3, fsj4, fsj2, fsj5);
            } else {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_ADDED, fsj3, fsj4, fsj2, fsj7, fsj5, fsj6);
            }
        } else if (bl3) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NONCLAN_PLAYER_REMOVED, fsj3, fsj4, fsj2, fsj5);
        } else {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_REMOVED, fsj3, fsj4, fsj2, fsj7, fsj5, fsj6);
        }
    }

    private void a(fgk fgk2) {
        gtk[] gtkArray = fgk2.gbP;
        fxo fxo2 = fgk2.dzq;
        if (fxo2 == null) {
            dkh.c(5, "SFClanKOSManager", "handleObjectInfoManagerLookupPlayerResponseMessage  KEY IS NULL!");
            assert (false);
            return;
        }
        int n2 = fxo2.gYP;
        SFGUID sFGUID = bvd.jH(n2);
        if (gtkArray == null || gtkArray.length == 0 || gtkArray[0] == null) {
            boolean bl2 = this.jN.remove(sFGUID);
            if (bl2) {
                dkh.c(5, "SFClanKOSManager", "handleObjectInfoManagerLookupPlayerResponseMessage  PSOGUID " + sFGUID + " removed from clan kos list cause has been expired.");
            }
            return;
        }
    }

    public TreeSet dZ() {
        return this.jN;
    }

    public void a(SFGUID sFGUID, SFClanPoliticsTypes sFClanPoliticsTypes) {
        if (sFClanPoliticsTypes == SFClanPoliticsTypes.ENEMY || sFClanPoliticsTypes == SFClanPoliticsTypes.PEACE_TREATY_OFFER) {
            if (this.jP.remove(sFGUID)) {
                this.jM.Da().dq(sFGUID);
            }
            if (!this.jQ.contains(sFGUID)) {
                this.jQ.add(sFGUID);
                this.jM.Da().dr(sFGUID);
            }
            return;
        }
        if (sFClanPoliticsTypes == SFClanPoliticsTypes.ALLIED) {
            if (this.jQ.remove(sFGUID)) {
                this.jM.Da().ds(sFGUID);
            }
            this.jQ.remove(sFGUID);
            this.jP.add(sFGUID);
            this.jM.Da().dp(sFGUID);
            return;
        }
        if (this.jP.remove(sFGUID)) {
            this.jM.Da().dq(sFGUID);
        }
        if (this.jQ.remove(sFGUID)) {
            this.jM.Da().ds(sFGUID);
        }
    }

    public Set ea() {
        return this.jQ;
    }

    public Set eb() {
        return this.jP;
    }

    public SFGuardTowerKOSPolicy ec() {
        return this.jO;
    }

    public void a(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        this.jO = sFGuardTowerKOSPolicy;
    }

    public void p(SFGUID sFGUID) {
        this.jR = sFGUID;
    }

    public SFGUID ed() {
        return this.jR;
    }

    public void ee() {
    }
}

