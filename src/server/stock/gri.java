// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gri
extends esw
implements lct {
    private boolean hBP = false;
    public static SFGUID hBQ = null;
    public static gri hBR = null;
    private log[] hBS = null;
    private log hBT = null;
    private Set hBU = kvs.cgA();
    private Map hBV = kvs.cgz();
    private boolean hBW = false;
    private cet hBX = null;
    private SFGUID OB = null;
    private int hBY = -1;

    public gri() {
        hBR = this;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.hBP) {
            return;
        }
        if (this.hBY > 0 && this.hBY == this.MessageDelegator.yx().TickCount) {
            if (this.hBT == null) {
                return;
            }
            this.a(this.hBT.Position, this.hBT.Rotation, this.hBT.ResourceType);
            this.hBY = -1;
        }
    }

    public void id(SFGUID sFGUID) {
        assert (sFGUID != null);
        this.OB = sFGUID;
        if (this.hBP) {
            this.biJ();
        }
    }

    private void biJ() {
        if (this.OB == null) {
            dkh.c(5, "SFPlayerCityManagement", "registerCreatureListener() Can not register creature listener, since PlayerObjectGUID == null");
            return;
        }
        qf qf2 = (qf)this.MessageDelegator.a(23558, this.GUID, this.OB);
        dkh.c(0, "SFPlayerCityManagement", "setupListener() Registering listener with " + qf2.alC());
        this.MessageDelegator.w(qf2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18694: {
                this.b((dty)sFMessageBase);
                break;
            }
            case 18695: {
                this.b((dkf)sFMessageBase);
                break;
            }
            case 22020: {
                this.a((dsg)sFMessageBase);
                break;
            }
            case 22019: {
                this.a((bqr)sFMessageBase);
                break;
            }
            case 22022: {
                this.a((cet)sFMessageBase);
                break;
            }
            case 23557: {
                this.a((asz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(asz asz2) {
        assert (this.OB != null);
        if (!this.hBP) {
            dkh.c(5, "SFPlayerCityManagement", "handleCreatureListenerNotifyMessage() We are not managing the city");
            return;
        }
        lhu lhu2 = (lhu)this.MessageDelegator.a(22018, this.getGUID(), bvd.cXH);
        this.biM();
        this.MessageDelegator.w(lhu2);
        this.biK();
    }

    private void biK() {
        if (this.OB == null) {
            return;
        }
        hcd hcd2 = (hcd)this.MessageDelegator.a(23559, this.GUID, this.OB);
        dkh.c(0, "SFPlayerCityManagement", "handleCreatureListenerNotifyMessage() Unregistering listener");
        this.MessageDelegator.w(hcd2);
    }

    private void b(dty dty2) {
        hBQ = dty2.cC();
        this.c(dty2);
        if (this.hBP) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityStructureListResponseMessage() Already managing a city!");
            return;
        }
        if (dty2.aqt() == null) {
            dkh.c(0, "SFPlayerCityManagement", "handleCityStructureListResponseMessage() Structure is null");
            return;
        }
        if (dty2.aqt().length <= 0) {
            dkh.c(0, "SFPlayerCityManagement", "handleCityStructureListResponseMessage() Length is 0");
            return;
        }
        this.hBP = true;
        this.hBT = dty2.etr;
        this.hBS = dty2.etq;
        this.hBY = -2;
        SFMessageBase sFMessageBase = (ldd)this.MessageDelegator.a(2052, this.getGUID(), bvd.cWX);
        sFMessageBase.csm = SFCameraManager$CameraControllerTypes.SIMPLE_ANIMATED;
        sFMessageBase.ConfigType = 1;
        sFMessageBase.kVo = false;
        this.MessageDelegator.w(sFMessageBase);
        this.hBY = this.MessageDelegator.yx().TickCount + 2;
        sFMessageBase = (eja)this.MessageDelegator.a(22017, this.getGUID(), bvd.cXH);
        int[] nArray = this.biL();
        ((eja)sFMessageBase).foh = nArray;
        this.MessageDelegator.w(sFMessageBase);
        this.biJ();
    }

    private int[] biL() {
        if (this.hBT == null || this.hBS == null) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() NULL!");
            return null;
        }
        String string = "r_Clan City Category_";
        int n2 = hsj.bvJ().getType("r_Clan City Category_unknown");
        assert (n2 > 0);
        this.hBU.clear();
        this.hBV.clear();
        for (log log2 : this.hBS) {
            int n3 = log2.aF;
            if (n3 == 0) {
                n3 = 2;
            }
            String string2 = "r_Clan City Category_" + n3;
            int n4 = hsj.bvJ().getType(string2);
            if (n4 <= 0) {
                n4 = n2;
            }
            this.hBU.add(n4);
            this.hBV.put(n4, log2.aF);
        }
        int[] nArray = new int[this.hBU.size()];
        int n5 = 0;
        for (Integer n6 : this.hBU) {
            nArray[n5] = n6;
            ++n5;
        }
        return nArray;
    }

    private void b(dkf dkf2) {
        this.c(dkf2);
        if (!this.hBP) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() Not managing the city anymore");
            return;
        }
        boolean bl2 = false;
        if (dkf2.getResult() == 0) {
            bl2 = true;
        }
        dkh.c(0, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() Received CityStructureModifyResponse!");
        if (bl2) {
            this.hBT = dkf2.etr;
            this.hBS = dkf2.etq;
            assert (this.hBT != null);
            assert (this.hBS != null);
            int[] nArray = this.biL();
        }
        if (this.hBW && this.hBX != null) {
            if (!this.hBV.containsKey(this.hBX.dBy)) {
                this.ie(this.hBX.cC());
            } else {
                this.y(this.hBX.cC(), this.hBX.dBy);
                this.ie(this.hBX.cC());
            }
            this.hBW = false;
        }
    }

    private void c(dkf dkf2) {
        switch (dkf2.getResult()) {
            case 1: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_NOT_ENOUGH_CLAN_VAULT_RESOURCES);
                break;
            }
            case 2: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_RANK_NOT_SUFFICIENT);
                break;
            }
            case 3: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_STRCUTURE_ALREADY_AT_TARGET_LEVEL);
                break;
            }
            case 4: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_STRUCTURE_TIME_ERROR);
                break;
            }
            case 5: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_TARGET_LEVEL_WRONG);
                break;
            }
            case 6: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_STRUCTURE_BEING_UPGRADED);
                break;
            }
            case 7: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_UNKNOWN_STRUCTURE);
                break;
            }
            case 8: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_CLAN_UNKNOWN);
                break;
            }
            case 9: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ASSUMED_STRUCTURE_STATE_NOT_CORRECT);
                break;
            }
            case 10: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_NOT_ENOUGH_RESOURCES_IN_BACKPACK);
                break;
            }
            case 11: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_CAN_NOT_UPGRADE_STRUCTURE_IS_DISABLED);
                break;
            }
            case 12: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_UNKNOWN_ERROR);
                break;
            }
            case 13: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CITY_VULNERABLE_CAN_NOT_BUILD);
            }
        }
    }

    private final void e(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        SFGUID sFGUID = bvd.cXO;
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = null;
        this.MessageDelegator.w(heu2);
    }

    private final void d(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        SFGUID sFGUID = bvd.cXO;
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void ie(SFGUID sFGUID) {
        jfn jfn2 = (jfn)this.MessageDelegator.a(22023, this.getGUID(), sFGUID);
        int[] nArray = this.biL();
        jfn2.foh = nArray;
        this.MessageDelegator.w(jfn2);
    }

    private void y(SFGUID sFGUID, int n2) {
        int n3 = (Integer)this.hBV.get(n2);
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        ArrayList arrayList4 = kvs.cgy();
        this.a(n3, arrayList, arrayList2, arrayList3, arrayList4);
        diw diw2 = (diw)this.MessageDelegator.a(22024, this.getGUID(), sFGUID);
        diw2.dBy = n2;
        diw2.esy = arrayList4;
        diw2.esw = arrayList2;
        diw2.esx = arrayList3;
        diw2.esv = arrayList;
        this.MessageDelegator.w(diw2);
    }

    private void a(dsg dsg2) {
        if (!this.hBP) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionCategoryRequestMessage() NOT managing a city!");
            return;
        }
        if (!this.hBV.containsKey(dsg2.eCC)) {
            this.ie(dsg2.cC());
            return;
        }
        assert (this.hBV.containsKey(dsg2.eCC));
        assert (this.hBS != null);
        int n2 = (Integer)this.hBV.get(dsg2.eCC);
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        ArrayList arrayList4 = kvs.cgy();
        this.a(n2, arrayList, arrayList2, arrayList3, arrayList4);
        khh khh2 = (khh)this.MessageDelegator.a(22021, this.getGUID(), dsg2.cC());
        khh2.esy = arrayList4;
        khh2.esw = arrayList2;
        khh2.esx = arrayList3;
        khh2.esv = arrayList;
        khh2.dBy = dsg2.eCC;
        this.MessageDelegator.w(khh2);
    }

    private void a(int n2, List list, List list2, List list3, List list4) {
        boolean bl2 = false;
        for (log log2 : this.hBS) {
            if (log2.aF != n2) continue;
            bl2 = true;
            break;
        }
        assert (bl2) : "Could not find catgegory: " + n2;
        for (log log2 : this.hBS) {
            if (log2.aF != n2) continue;
            EnumSet<SFCityBuildingOperationType> enumSet = EnumSet.noneOf(SFCityBuildingOperationType.class);
            enumSet.add(SFCityBuildingOperationType.View);
            if (log2.dvo == 1) {
                boolean bl3 = false;
            }
            if (log2.dvo < 0) {
                enumSet.add(SFCityBuildingOperationType.Build);
            } else if (log2.dvo == log2.dvl) {
                enumSet.add(SFCityBuildingOperationType.Downgrade);
            } else {
                enumSet.add(SFCityBuildingOperationType.Upgrade);
                if (log2.dvo > 0) {
                    enumSet.add(SFCityBuildingOperationType.Downgrade);
                } else {
                    enumSet.add(SFCityBuildingOperationType.Destroy);
                }
            }
            list.add(log2.ResourceType);
            list2.add(log2.dvo + 1);
            list4.add(log2.kIe);
            list3.add(Collections.unmodifiableSet(enumSet));
        }
    }

    private void a(cet cet2) {
        if (!this.hBP) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Not managing city");
            return;
        }
        if (this.hBS == null) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() CurrentStructureInfo == null");
            return;
        }
        log log2 = null;
        for (log log3 : this.hBS) {
            if (log3.kIe != cet2.dBx) continue;
            log2 = log3;
            break;
        }
        if (log2 == null) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Could not find Element: " + cet2.dBx);
            this.ie(cet2.cC());
            return;
        }
        assert (this.hBV.containsKey(cet2.dBy));
        assert (this.hBS != null);
        int n2 = (Integer)this.hBV.get(cet2.dBy);
        if (cet2.dBz == SFCityBuildingOperationType.View) {
            this.xd(cet2.dBx);
            this.y(cet2.cC(), cet2.dBy);
        } else {
            int n3 = 1;
            epg epg2 = (epg)this.MessageDelegator.a(18714, this.getGUID(), bvd.my);
            epg2.pR(log2.kIe);
            epg2.r(hBQ);
            switch (cet2.dBz) {
                case Build: {
                    if (log2.dvo >= 0) {
                        dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to BUILD a structure that's already built");
                        n3 = 0;
                        break;
                    }
                    epg2.pS(0);
                    epg2.iY(4);
                    break;
                }
                case Upgrade: {
                    if (log2.dvo < 0 || log2.dvo == log2.dvl) {
                        dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to UPGRADE a structure that can't be upgraded");
                        n3 = 0;
                        break;
                    }
                    epg2.pS(log2.dvo + 1);
                    epg2.iY(1);
                    break;
                }
                case Downgrade: {
                    if (log2.dvo <= 0) {
                        dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to DOWNGRADE a structure that can't be downgraded");
                        n3 = 0;
                        break;
                    }
                    epg2.pS(log2.dvo - 1);
                    epg2.iY(2);
                    break;
                }
                case Destroy: {
                    if (log2.dvo != 0) {
                        dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to DESTROY a structure that can't be destroyed");
                        n3 = 0;
                        break;
                    }
                    epg2.pS(-1);
                    epg2.iY(3);
                    break;
                }
                default: {
                    assert (false) : "Unknown operation";
                    break;
                }
            }
            if (n3 != 0) {
                this.hBW = true;
                this.MessageDelegator.w(epg2);
                this.hBX = cet2;
            } else if (!this.hBV.containsKey(cet2.dBy)) {
                this.ie(cet2.cC());
            } else {
                this.y(cet2.cC(), cet2.dBy);
            }
        }
    }

    private void a(bqr bqr2) {
        lhu lhu2 = (lhu)this.MessageDelegator.a(22018, this.getGUID(), bqr2.cC());
        this.MessageDelegator.w(lhu2);
        if (!this.hBP) {
            dkh.c(5, "SFPlayerCityManagement", "handleCityBuildingSessionCategoryRequestMessage() NOT managing a city!");
            return;
        }
        this.biK();
        this.biM();
    }

    private void c(dty dty2) {
        dkh.c(0, "SFPlayerCityManagement", "debugPrintStructureList() CityName:  " + dty2.pe());
        if (dty2.aqt() == null) {
            dkh.c(0, "SFPlayerCityManagement", "debugPrintStructureList() NO AVAILABLE BUILDS!");
            return;
        }
        dkh.c(0, "SFPlayerCityManagement", "debugPrintStructureList() START PRINT");
        for (int i2 = 0; i2 < dty2.aqt().length; ++i2) {
            log log2 = dty2.aqt()[i2];
            String string = "Category: " + log2.aF + " ElementID: " + log2.kIe + " ResourceType: " + hsj.bvJ().getName(log2.ResourceType) + " CurrentLevel: " + log2.dvo + " MaxLevel: " + log2.dvl + " Pos:" + log2.Position + " Rot: " + log2.Rotation.bPb();
            dkh.c(0, "SFPlayerCityManagement", string);
        }
    }

    public void biM() {
        this.hBP = false;
        ldd ldd2 = (ldd)this.MessageDelegator.a(2052, this.getGUID(), bvd.cWX);
        ldd2.ConfigType = 2;
        ldd2.kVo = true;
        ldd2.kVp = SFCameraManager$CameraControllerTypes.SIMPLE_ANIMATED;
        this.MessageDelegator.w(ldd2);
        this.hBS = null;
        this.hBT = null;
    }

    public void xd(int n2) {
        if (!this.hBP) {
            dkh.c(0, "SFPlayerCityManagement", "goToStructure() NOT Managing a city");
            return;
        }
        assert (this.hBS != null);
        if (n2 < 0) {
            this.a(this.hBT.Position, this.hBT.Rotation, this.hBT.ResourceType);
            return;
        }
        for (int i2 = 0; i2 < this.hBS.length; ++i2) {
            log log2 = this.hBS[i2];
            if (log2.kIe != n2) continue;
            this.a(log2.Position, log2.Rotation, log2.ResourceType);
            return;
        }
        dkh.c(5, "SFPlayerCityManagement", "goToStructure() Could not find the ID: " + n2);
    }

    private void a(SFVector3 sFVector3, jei jei2, int n2) {
        SFVector3 sFVector32 = this.xe(n2);
        float f2 = sFVector32.y;
        sFVector32.add(sFVector3);
        sFVector32.y += f2 * 0.25f;
        SFVector3 sFVector33 = jei2.bPb();
        sFVector33.x = 1.5607964f;
        sFVector33.z = 0.0f;
        ion ion2 = (ion)this.MessageDelegator.ef(2058);
        ion2.wp = bvd.cWY;
        ion2.ba(bvd.cyr);
        ion2.i(this.getGUID());
        ion2.mP(false);
        ion2.ey(false);
        ion2.Position = sFVector32;
        ion2.Rotation = new jei(sFVector33);
        ion2.Acceleration = 20.0f;
        ion2.jaK = 0.0f;
        ion2.edO = 30.0f;
        ion2.jaJ = 30;
        this.MessageDelegator.a(ion2);
    }

    private SFVector3 xe(int n2) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 25.0f, 0.0f);
        if (hsj.bvJ().isDescendant(n2, lft.lcA)) {
            return new SFVector3(0.0f, 20.0f, 0.0f);
        }
        String string = lft.Jv(n2);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            dkh.c(5, "SFPlayerCityManagement", "getSpawnPos() Attmap == null for : " + string);
            return sFVector3;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint_Structure Spawn Delta");
        if (dqc2 == null) {
            dkh.c(5, "SFPlayerCityManagement", "getSpawnPos() Attachpoint == null for :" + string);
            return sFVector3;
        }
        SFVector3 sFVector32 = new SFVector3(dqc2.kD());
        sFVector32.z = 0.0f;
        sFVector32.x = 0.0f;
        return sFVector32;
    }
}

