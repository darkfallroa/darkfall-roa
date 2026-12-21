// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationResult;
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jfp
extends esw {
    private static final boolean jyn = true;
    private static final boolean jyo = true;
    private static final boolean jyp = true;
    private static final boolean jyq = true;
    private static final int jyr = 20;
    private asd jM = null;
    private Set jys = kvs.cgA();
    private SFGUID jR;
    private Map jyt = kvs.cgz();
    private Map jyu = kvs.cgz();
    private int jV = 0;
    private Map jyv = kvs.cgz();
    private Map jyw = kvs.cgz();

    public jfp(asd asd2) {
        this.jM = asd2;
    }

    public boolean kO(SFGUID sFGUID) {
        return this.jys.contains(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13865: {
                this.a((jbx)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13867: {
                this.a((iyq)sFMessageBase);
                break;
            }
            case 13904: {
                this.a((fu)sFMessageBase);
                break;
            }
            case 18727: {
                this.a((kgs)sFMessageBase);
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

    public final void a(itj itj2) {
        itj2.L = this.jM.getGUID();
        itj2.jfW = this.jys.toArray(new SFGUID[this.jys.size()]);
    }

    private void a(asf asf2) {
        clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), asf2.cC());
        clz2.jR = asf2.jR;
        clz2.bu = asf2.bu;
        clz2.bT = this.getGUID();
        if (!(asf2.aH instanceof itj)) {
            dkh.c(5, "SFClanPlayerPoliticsManager", "handlePersistenceManagerApplyDataRequestMessage: Storable of wrong type: " + asf2.aH);
            clz2.fm = false;
            this.MessageDelegator.d(clz2);
            assert (false);
            return;
        }
        itj itj2 = (itj)asf2.aH;
        this.a(asf2.jR, itj2);
        clz2.fm = true;
        this.MessageDelegator.d(clz2);
    }

    private void a(SFGUID sFGUID, itj itj2) {
        if (!this.jys.isEmpty()) {
            dkh.c(5, "SFClanPlayerPoliticsManager", "restoreFromStorable: PlayerBindAllowList is not empty for " + this.jM);
            this.jys.clear();
            assert (false);
        }
        this.jR = sFGUID;
        for (SFGUID sFGUID2 : itj2.jfW) {
            this.jys.add(sFGUID2);
        }
    }

    private void a(fu fu2) {
        if (this.jyv.containsKey(fu2.ac())) {
            this.a(fu2, 21);
            return;
        }
        SFGUID sFGUID = fu2.eg();
        bxt bxt2 = this.jM.bQ(sFGUID);
        if (bxt2 == null) {
            this.a(fu2, 17);
            return;
        }
        if (!bxt2.YP().canManageBindedPlayers()) {
            this.a(fu2, 18);
            return;
        }
        SFGUID sFGUID2 = fu2.el();
        bbv bbv2 = this.jM.Da().di(sFGUID2);
        if (bbv2 == null) {
            this.a(fu2, 19);
            return;
        }
        SFGUID[] sFGUIDArray = fu2.eh();
        int[] nArray = fu2.ek();
        hir hir2 = new hir();
        hir2.fGI = new hir(fu2, bxt2, bbv2.pe());
        hir2.fGJ = 0;
        hir2.fGK = kvs.cgz();
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            bej bej2 = (bej)this.MessageDelegator.a(18711, this.jM.getGUID(), sFGUID2);
            bej2.cml = sFGUIDArray[i2];
            bej2.cmm = nArray[i2];
            bej2.cmn = true;
            bej2.j(fu2.ac());
            bej2.mP(true);
            this.MessageDelegator.w(bej2);
            hir2.fGJ = (Integer)hir2.fGJ + 1;
            ((Map)hir2.fGK).put(sFGUIDArray[i2], -1);
        }
        this.jyv.put(fu2.ac(), hir2);
    }

    private void a(kgs kgs2) {
        int n2 = kgs2.ac();
        hir hir2 = (hir)this.jyv.get(n2);
        if (hir2 == null) {
            dkh.c(5, "SFClanPlayerPoliticsManager", "handleCityClanAllowedSpawnListUpdateResponseMessage() MESSAGE TAG UNKNOWN " + n2);
            return;
        }
        SFGUID sFGUID = kgs2.oy();
        int n3 = kgs2.caA();
        if (n3 == 13) {
            this.a((bxt)((hir)hir2.fGI).fGJ, sFGUID, (String)((hir)hir2.fGI).fGK);
        }
        Map map2 = (Map)hir2.fGK;
        map2.put(sFGUID, n3);
        int n4 = (Integer)hir2.fGJ;
        hir2.fGJ = n4 - 1;
        if ((Integer)hir2.fGJ <= 0) {
            this.jyv.remove(n2);
            fu fu2 = (fu)((hir)hir2.fGI).fGI;
            int[] nArray = new int[map2.size()];
            SFGUID[] sFGUIDArray = new SFGUID[map2.size()];
            int n5 = 0;
            for (Map.Entry entry : map2.entrySet()) {
                sFGUIDArray[n5] = (SFGUID)entry.getKey();
                nArray[n5] = (Integer)entry.getValue();
                ++n5;
            }
            bms bms2 = (bms)this.MessageDelegator.a(13905, this.getGUID(), fu2.cC());
            this.MessageDelegator.a(fu2, bms2);
            bms2.dm(false);
            bms2.b(sFGUIDArray);
            bms2.m(nArray);
            this.MessageDelegator.w(bms2);
        }
    }

    private void a(fu fu2, int n2) {
        bms bms2 = (bms)this.MessageDelegator.a(13905, this.getGUID(), fu2.cC());
        this.MessageDelegator.a(fu2, bms2);
        bms2.dm(true);
        bms2.iy(n2);
        this.MessageDelegator.w(bms2);
    }

    private void a(jbx jbx2) {
        if (!SFClanPlayerBindManagementOperationType.isSafeOrdinal(jbx2.juE)) {
            this.a(jbx2, SFClanPlayerBindManagementOperationResult.ERROR_IN_PROCESSING);
            return;
        }
        if (!this.jM.bL(jbx2.eg())) {
            this.a(jbx2, SFClanPlayerBindManagementOperationResult.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN);
            return;
        }
        if (this.jM.aS(jbx2.oy())) {
            this.a(jbx2, SFClanPlayerBindManagementOperationResult.PLAYER_BANNED);
            return;
        }
        SFClanPlayerBindManagementOperationType sFClanPlayerBindManagementOperationType = SFClanPlayerBindManagementOperationType.getValueByOrdinal(jbx2.juE);
        bxt bxt2 = this.jM.bQ(jbx2.kc);
        if (!bxt2.YP().canPerformPlayerBindManagementOperation()) {
            this.a(jbx2, SFClanPlayerBindManagementOperationResult.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK);
            return;
        }
        switch (sFClanPlayerBindManagementOperationType) {
            case AddPlayerToAllowedBindList: {
                if (this.jys.size() >= 20) {
                    this.a(jbx2, SFClanPlayerBindManagementOperationResult.BIND_LIST_FULL);
                    return;
                }
                if (this.jys.contains(jbx2.oy())) {
                    this.a(jbx2, SFClanPlayerBindManagementOperationResult.PLAYER_ALREADY_ON_BINDLIST);
                    return;
                }
                if (this.jM.bL(jbx2.oy())) {
                    this.a(jbx2, SFClanPlayerBindManagementOperationResult.PLAYER_MEMBER_OF_CLAN);
                    return;
                }
                this.c(bxt2, jbx2.oy());
                this.a(jbx2, SFClanPlayerBindManagementOperationResult.OPERATION_SUCCESSFUL);
                break;
            }
            case RemovePlayerFromAllowedBindList: {
                if (!this.jys.contains(jbx2.oy())) {
                    this.a(jbx2, SFClanPlayerBindManagementOperationResult.PLAYER_NOT_IN_BINDLIST);
                    return;
                }
                this.d(bxt2, jbx2.oy());
                this.a(jbx2, SFClanPlayerBindManagementOperationResult.OPERATION_SUCCESSFUL);
                break;
            }
            default: {
                this.a(jbx2, SFClanPlayerBindManagementOperationResult.ERROR_IN_PROCESSING);
            }
        }
    }

    private void a(iyq iyq2) {
        izx izx2 = (izx)this.MessageDelegator.a(13857, this.getGUID(), iyq2.cC());
        this.MessageDelegator.a(iyq2, izx2);
        SFGUID[] sFGUIDArray = new SFGUID[this.jys.size()];
        this.jys.toArray(sFGUIDArray);
        izx2.jfW = sFGUIDArray;
        this.MessageDelegator.w(izx2);
    }

    private void kP(SFGUID sFGUID) {
        this.jys.add(sFGUID);
        this.jM.Da().dl(sFGUID);
    }

    private void kQ(SFGUID sFGUID) {
        this.jys.remove(sFGUID);
        this.jM.Da().dm(sFGUID);
    }

    private void c(bxt bxt2, SFGUID sFGUID) {
        this.b(sFGUID, this.jV);
        this.jyt.put(this.jV, bxt2);
        ++this.jV;
        this.kP(sFGUID);
    }

    private void d(bxt bxt2, SFGUID sFGUID) {
        this.b(sFGUID, this.jV);
        this.jyu.put(this.jV, bxt2);
        ++this.jV;
        this.kQ(sFGUID);
    }

    private void a(bxt bxt2, SFGUID sFGUID, String string) {
        this.b(sFGUID, this.jV);
        this.jyw.put(this.jV, new gms(bxt2, string));
        ++this.jV;
    }

    private void a(jbx jbx2, SFClanPlayerBindManagementOperationResult sFClanPlayerBindManagementOperationResult) {
        ang ang2 = (ang)this.MessageDelegator.a(13866, this.getGUID(), jbx2.cC());
        this.MessageDelegator.a(jbx2, ang2);
        ang2.eq(sFClanPlayerBindManagementOperationResult.ordinal());
        this.MessageDelegator.w(ang2);
    }

    private void b(SFGUID sFGUID, int n2) {
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        gmi2.j(n2);
        gmi2.mP(false);
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        bxt bxt2 = (bxt)this.jyt.remove(aem2.ac());
        if (bxt2 != null) {
            this.a(aem2, bxt2, 16, null);
            this.b(aem2, bxt2, 16, null);
            return;
        }
        bxt2 = (bxt)this.jyu.remove(aem2.ac());
        if (bxt2 != null) {
            this.a(aem2, bxt2, 15, null);
            this.b(aem2, bxt2, 15, null);
            return;
        }
        gms gms2 = (gms)this.jyw.remove(aem2.ac());
        if (gms2 != null) {
            bxt2 = (bxt)gms2.fGI;
            this.a(aem2, bxt2, 13, (String)gms2.fGJ);
            this.b(aem2, bxt2, 13, (String)gms2.fGJ);
        } else {
            dkh.c(5, "SFClanKOSManager", "handleCharacterNamedPropertiesResponseMessage() No recongized messagetag!");
        }
    }

    private void a(aem aem2, bxt bxt2, int n2, String string) {
        boolean bl2;
        if (n2 == 16) {
            // empty if block
        }
        if (n2 == 15) {
            // empty if block
        }
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(bxt2.YP().toString());
        fsj fsj4 = new fsj(bxt2.YR());
        fsj fsj5 = new fsj(string);
        fsj fsj6 = new fsj(aem2.us() + " " + aem2.ut());
        fsj fsj7 = null;
        fsj fsj8 = null;
        boolean bl3 = bl2 = aem2.nu() == null || aem2.oP() == null;
        if (!bl2) {
            fsj7 = new fsj(aem2.oP());
            fsj8 = new fsj(SFClanAccessLevelType.getValueByOrdinal(aem2.uB()).toString());
        } else {
            fsj7 = new fsj("");
            fsj8 = new fsj("");
        }
        switch (n2) {
            case 16: {
                if (bl2) {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_ADDED, fsj3, fsj4, fsj2, fsj6);
                    break;
                }
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_ADDED, fsj3, fsj4, fsj2, fsj8, fsj6, fsj7);
                break;
            }
            case 15: {
                if (bl2) {
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_REMOVED, fsj3, fsj4, fsj2, fsj6);
                    break;
                }
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_REMOVED, fsj3, fsj4, fsj2, fsj8, fsj6, fsj7);
                break;
            }
            case 13: {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_FROM_BINDSTONE, fsj3, fsj4, fsj2, fsj8, fsj6, fsj7, fsj5);
            }
        }
    }

    private void b(aem aem2, bxt bxt2, int n2, String string) {
        if (n2 == 16) {
            // empty if block
        }
        if (n2 == 15) {
            // empty if block
        }
        fsj fsj2 = new fsj(this.jM.oP());
        fsj fsj3 = new fsj(bxt2.YP().toString());
        fsj fsj4 = new fsj(bxt2.YR());
        fsj fsj5 = new fsj(string);
        switch (n2) {
            case 16: {
                this.jM.b(aem2.cC(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_ADDED, fsj3, fsj4, fsj2);
                break;
            }
            case 15: {
                this.jM.b(aem2.cC(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_REMOVED, fsj3, fsj4, fsj2);
                break;
            }
            case 13: {
                this.jM.b(aem2.cC(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDSTONE_KICKED, fsj5, fsj3, fsj4, fsj2);
            }
        }
    }

    public void a(bxt bxt2) {
        if (!this.jys.contains(bxt2.YO())) {
            return;
        }
        this.kQ(bxt2.YO());
        fsj fsj2 = new fsj(bxt2.YR());
        this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PLAYERBINDLIST_REMOVED_BECAUSE_OF_CLAN_JOIN, fsj2);
    }

    public void p(SFGUID sFGUID) {
        this.jR = sFGUID;
    }

    public SFGUID ed() {
        return this.jR;
    }
}

