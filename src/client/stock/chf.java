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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class chf
extends cgf
implements cgj {
    private boolean pbs = false;
    public static SFGUID pbt = null;
    public static SFGUID pbu = null;
    public static chf pbv = null;
    private exx[] pbw = null;
    private exx pbx = null;
    private Set pby = ner.rzl();
    private Map pbz = ner.rzk();
    private boolean pca = false;
    private boolean pcb = false;
    private eyc pcc = null;
    private eyi pcd = null;
    private SFGUID eiy = null;
    private int pce = -1;

    public chf() {
        pbv = this;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.pbs) {
            return;
        }
        if (this.pce > 0 && this.pce == this.MessageDelegator.fcs().TickCount) {
            if (this.pbx == null) {
                return;
            }
            this.aab(this.pbx.Position, this.pbx.Rotation, this.pbx.ResourceType);
            this.pce = -1;
        }
    }

    public void auo(SFGUID sFGUID) {
        assert (sFGUID != null);
        this.eiy = sFGUID;
        if (this.pbs) {
            this.fwm();
        }
    }

    private void fwm() {
        if (this.eiy == null) {
            nhv.aav(5, "SFPlayerCityManagement", "registerCreatureListener() Can not register creature listener, since PlayerObjectGUID == null");
            return;
        }
        fjb fjb2 = (fjb)this.MessageDelegator.aap(23558, this.GUID, this.eiy);
        nhv.aav(0, "SFPlayerCityManagement", "setupListener() Registering listener with " + String.valueOf(fjb2.ess()));
        this.MessageDelegator.abd(fjb2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18694: {
                this.aaa((exi)sFMessageBase);
                break;
            }
            case 18746: {
                this.aaa((exk)sFMessageBase);
                break;
            }
            case 18695: {
                this.aab((exq)sFMessageBase);
                break;
            }
            case 18749: {
                this.aab((exo)sFMessageBase);
                break;
            }
            case 22020: {
                this.aaa((exz)sFMessageBase);
                break;
            }
            case 22019: {
                this.aaa((eyf)sFMessageBase);
                break;
            }
            case 22027: {
                this.aaa((eyl)sFMessageBase);
                break;
            }
            case 22022: {
                this.aaa((eyc)sFMessageBase);
                break;
            }
            case 22028: {
                this.aaa((eyi)sFMessageBase);
                break;
            }
            case 23557: {
                this.aaa((fja)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fja fja2) {
        assert (this.eiy != null);
        if (!this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCreatureListenerNotifyMessage() We are not managing the city");
            return;
        }
        eye eye2 = (eye)this.MessageDelegator.aap(22018, this.getGUID(), net.bpct);
        this.fwp();
        this.MessageDelegator.abd(eye2);
        this.fwn();
    }

    private void fwn() {
        if (this.eiy == null) {
            return;
        }
        fjc fjc2 = (fjc)this.MessageDelegator.aap(23559, this.GUID, this.eiy);
        nhv.aav(0, "SFPlayerCityManagement", "handleCreatureListenerNotifyMessage() Unregistering listener");
        this.MessageDelegator.abd(fjc2);
    }

    private void aaa(exi exi2) {
        pbt = exi2.aej();
        this.aab(exi2);
        if (this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityStructureListResponseMessage() Already managing a city!");
            return;
        }
        if (exi2.ktq() == null) {
            nhv.aav(0, "SFPlayerCityManagement", "handleCityStructureListResponseMessage() Structure is null");
            return;
        }
        if (exi2.ktq().length <= 0) {
            nhv.aav(0, "SFPlayerCityManagement", "handleCityStructureListResponseMessage() Length is 0");
            return;
        }
        this.pbs = true;
        this.pbx = exi2.agim;
        this.pbw = exi2.agil;
        this.pce = -2;
        SFMessageBase sFMessageBase = (eqr)this.MessageDelegator.aap(2052, this.getGUID(), net.bpbh);
        sFMessageBase.afuq = SFCameraManager$CameraControllerTypes.SIMPLE_ANIMATED;
        sFMessageBase.ConfigType = 1;
        sFMessageBase.afur = false;
        this.MessageDelegator.abd(sFMessageBase);
        this.pce = this.MessageDelegator.fcs().TickCount + 2;
        sFMessageBase = (eyd)this.MessageDelegator.aap(22017, this.getGUID(), net.bpct);
        int[] nArray = this.fwo();
        ((eyd)sFMessageBase).agkx = nArray;
        this.MessageDelegator.abd(sFMessageBase);
        this.fwm();
    }

    private void aaa(exk exk2) {
        pbu = exk2.aej();
        if (this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityStructureListResponseMessage() Already managing a city!");
            return;
        }
        this.pbs = true;
        eyj eyj2 = (eyj)this.MessageDelegator.aap(22025, this.getGUID(), net.bpct);
        eyj2.kxr = exk2.kxr;
        eyj2.kxq = exk2.kxq;
        this.MessageDelegator.abd(eyj2);
    }

    private int[] fwo() {
        if (this.pbx == null || this.pbw == null) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() NULL!");
            return null;
        }
        String string = "r_Clan City Category_";
        int n = SFGamelogicInfo.sby().arm("r_Clan City Category_unknown");
        assert (n > 0);
        this.pby.clear();
        this.pbz.clear();
        for (exx exx2 : this.pbw) {
            int n2 = exx2.zhi;
            if (n2 == 0) {
                n2 = 2;
            }
            String string2 = "r_Clan City Category_" + n2;
            int n3 = SFGamelogicInfo.sby().arm(string2);
            if (n3 <= 0) {
                n3 = n;
            }
            this.pby.add(n3);
            this.pbz.put(n3, exx2.zhi);
        }
        int[] nArray = new int[this.pby.size()];
        int n4 = 0;
        for (Integer n5 : this.pby) {
            nArray[n4] = n5;
            ++n4;
        }
        return nArray;
    }

    private void aab(exq exq2) {
        this.aac(exq2);
        if (!this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() Not managing the city anymore");
            return;
        }
        boolean bl = false;
        if (exq2.kph() == 0) {
            bl = true;
        }
        nhv.aav(0, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() Received CityStructureModifyResponse!");
        if (bl) {
            this.pbx = exq2.agim;
            this.pbw = exq2.agil;
            assert (this.pbx != null);
            assert (this.pbw != null);
            int[] nArray = this.fwo();
        }
        if (this.pca && this.pcc != null) {
            if (!this.pbz.containsKey(this.pcc.agld)) {
                this.aup(this.pcc.aej());
            } else {
                this.abn(this.pcc.aej(), this.pcc.agld);
                this.aup(this.pcc.aej());
            }
            this.pca = false;
        }
    }

    private void aab(exo exo2) {
        this.aac(exo2);
        if (!this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() Not managing the city anymore");
            return;
        }
        boolean bl = false;
        if (exo2.kph() == 0) {
            bl = true;
        }
        nhv.aav(0, "SFPlayerCityManagement", "handleCityStructureListModifyResponseMessage() Received CityStructureModifyResponse!");
        if (this.pcb && this.pcd != null) {
            this.pca = false;
        }
    }

    private void aac(exq exq2) {
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = chf.aad(exq2);
        if (sFChatConstants$ChatNotificationType != null) {
            this.aah(sFChatConstants$ChatNotificationType);
        }
    }

    public static SFChatConstants$ChatNotificationType aad(exq exq2) {
        switch (exq2.kph()) {
            case 1: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_NOT_ENOUGH_CLAN_VAULT_RESOURCES;
            }
            case 2: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_RANK_NOT_SUFFICIENT;
            }
            case 3: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_STRCUTURE_ALREADY_AT_TARGET_LEVEL;
            }
            case 4: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_STRUCTURE_TIME_ERROR;
            }
            case 5: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_TARGET_LEVEL_WRONG;
            }
            case 6: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_STRUCTURE_BEING_UPGRADED;
            }
            case 7: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_UNKNOWN_STRUCTURE;
            }
            case 8: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_CLAN_UNKNOWN;
            }
            case 9: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ASSUMED_STRUCTURE_STATE_NOT_CORRECT;
            }
            case 10: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_NOT_ENOUGH_RESOURCES_IN_BACKPACK;
            }
            case 11: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_CAN_NOT_UPGRADE_STRUCTURE_IS_DISABLED;
            }
            case 12: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_UNKNOWN_ERROR;
            }
            case 13: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CITY_VULNERABLE_CAN_NOT_BUILD;
            }
            case 14: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_RACE_ALLIANCE_CITY_MODIFY_NOT_RACE_ALLIANCE_MEMBER;
            }
            case 15: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_RACE_ALLIANCE_CITY_MODIFY_ADD_ADDON_INSUFFICIENT_ALIGNMENT;
            }
            case 50: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ADD_ADD_ON_ALREADY_PRESENT;
            }
            case 51: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ADD_ADD_ON_STRUCTURE_DISABLED;
            }
            case 100: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ADD_ADD_ON_ALTAR_VULNERABLE;
            }
            case 101: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ADD_ADD_ON_ALTAR_RESTORING;
            }
            case 102: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ADD_ADD_ON_ALTAR_BEING_CHALLENGED;
            }
            case 103: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_BUILDING_ADD_ADD_ON_ALTAR_ALREADY_HAS_OBELISK;
            }
        }
        nhv.acy("SFPlayerCityManagement", String.format("mapCityStructureModifyResponseToChatNotificationType: Unhandled result type [%d]", exq2.kph()));
        return null;
    }

    private void aac(exo exo2) {
        switch (exo2.kph()) {
            case 4: {
                this.aah(SFChatConstants$ChatNotificationType.NOTIFICATION_CITY_MAINTENANCE_NOT_ENOUGH_RESOURCES_IN_BACKPACK);
            }
        }
    }

    private final void aah(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        SFGUID sFGUID = net.bpdb;
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = null;
        this.MessageDelegator.abd(euj2);
    }

    private final void aap(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        SFGUID sFGUID = net.bpdb;
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aup(SFGUID sFGUID) {
        exy exy2 = (exy)this.MessageDelegator.aap(22023, this.getGUID(), sFGUID);
        int[] nArray = this.fwo();
        exy2.agkx = nArray;
        this.MessageDelegator.abd(exy2);
    }

    private void abn(SFGUID sFGUID, int n) {
        int n2 = (Integer)this.pbz.get(n);
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        ArrayList arrayList4 = ner.rzj();
        this.aaa(n2, arrayList, arrayList2, arrayList3, arrayList4);
        eyb eyb2 = (eyb)this.MessageDelegator.aap(22024, this.getGUID(), sFGUID);
        eyb2.agld = n;
        eyb2.aglc = arrayList4;
        eyb2.agla = arrayList2;
        eyb2.aglb = arrayList3;
        eyb2.agkz = arrayList;
        this.MessageDelegator.abd(eyb2);
    }

    private void aaa(exz exz2) {
        if (!this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionCategoryRequestMessage() NOT managing a city!");
            return;
        }
        if (!this.pbz.containsKey(exz2.agky)) {
            this.aup(exz2.aej());
            return;
        }
        assert (this.pbz.containsKey(exz2.agky));
        assert (this.pbw != null);
        int n = (Integer)this.pbz.get(exz2.agky);
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        ArrayList arrayList4 = ner.rzj();
        this.aaa(n, arrayList, arrayList2, arrayList3, arrayList4);
        eya eya2 = (eya)this.MessageDelegator.aap(22021, this.getGUID(), exz2.aej());
        eya2.aglc = arrayList4;
        eya2.agla = arrayList2;
        eya2.aglb = arrayList3;
        eya2.agkz = arrayList;
        eya2.agld = exz2.agky;
        this.MessageDelegator.abd(eya2);
    }

    private void aaa(int n, List list, List list2, List list3, List list4) {
        boolean bl = false;
        for (exx exx2 : this.pbw) {
            if (exx2.zhi != n) continue;
            bl = true;
            break;
        }
        assert (bl) : "Could not find catgegory: " + n;
        for (exx exx2 : this.pbw) {
            if (exx2.zhi != n) continue;
            EnumSet<SFCityBuildingOperationType> enumSet = EnumSet.noneOf(SFCityBuildingOperationType.class);
            enumSet.add(SFCityBuildingOperationType.View);
            if (exx2.kwz == 1) {
                boolean bl2 = false;
            }
            if (exx2.kwz < 0) {
                enumSet.add(SFCityBuildingOperationType.Build);
            } else if (exx2.kwz == exx2.kwu) {
                enumSet.add(SFCityBuildingOperationType.Downgrade);
            } else {
                enumSet.add(SFCityBuildingOperationType.Upgrade);
                if (exx2.kwz > 0) {
                    enumSet.add(SFCityBuildingOperationType.Downgrade);
                } else {
                    enumSet.add(SFCityBuildingOperationType.Destroy);
                }
            }
            list.add(exx2.ResourceType);
            list2.add(exx2.kwz + 1);
            list4.add(exx2.kwd);
            list3.add(Collections.unmodifiableSet(enumSet));
        }
    }

    private void aaa(eyc eyc2) {
        if (!this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Not managing city");
            return;
        }
        if (this.pbw == null) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() CurrentStructureInfo == null");
            return;
        }
        exx exx2 = null;
        for (exx exx3 : this.pbw) {
            if (exx3.kwd != eyc2.agle) continue;
            exx2 = exx3;
            break;
        }
        if (exx2 == null) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Could not find Element: " + eyc2.agle);
            this.aup(eyc2.aej());
            return;
        }
        assert (this.pbz.containsKey(eyc2.agld));
        assert (this.pbw != null);
        int n = (Integer)this.pbz.get(eyc2.agld);
        if (eyc2.aglf == SFCityBuildingOperationType.View) {
            this.bds(eyc2.agle);
            this.abn(eyc2.aej(), eyc2.agld);
        } else {
            int n2 = 1;
            exl exl2 = (exl)this.MessageDelegator.aap(18714, this.getGUID(), net.dgh);
            exl2.ckl(exx2.kwd);
            exl2.als(pbt);
            switch (eyc2.aglf) {
                case Build: {
                    if (exx2.kwz >= 0) {
                        nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to BUILD a structure that's already built");
                        n2 = 0;
                        break;
                    }
                    exl2.ckm(0);
                    exl2.chy(4);
                    break;
                }
                case Upgrade: {
                    if (exx2.kwz < 0 || exx2.kwz == exx2.kwu) {
                        nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to UPGRADE a structure that can't be upgraded");
                        n2 = 0;
                        break;
                    }
                    exl2.ckm(exx2.kwz + 1);
                    exl2.chy(1);
                    break;
                }
                case Downgrade: {
                    if (exx2.kwz <= 0) {
                        nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to DOWNGRADE a structure that can't be downgraded");
                        n2 = 0;
                        break;
                    }
                    exl2.ckm(exx2.kwz - 1);
                    exl2.chy(2);
                    break;
                }
                case Destroy: {
                    if (exx2.kwz != 0) {
                        nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Trying to DESTROY a structure that can't be destroyed");
                        n2 = 0;
                        break;
                    }
                    exl2.ckm(-1);
                    exl2.chy(3);
                    break;
                }
                default: {
                    assert (false) : "Unknown operation";
                    break;
                }
            }
            if (n2 != 0) {
                this.pca = true;
                this.MessageDelegator.abd(exl2);
                this.pcc = eyc2;
            } else if (!this.pbz.containsKey(eyc2.agld)) {
                this.aup(eyc2.aej());
            } else {
                this.abn(eyc2.aej(), eyc2.agld);
            }
        }
    }

    private void aaa(eyf eyf2) {
        eye eye2 = (eye)this.MessageDelegator.aap(22018, this.getGUID(), eyf2.aej());
        this.MessageDelegator.abd(eye2);
        if (!this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionCategoryRequestMessage() NOT managing a city!");
            return;
        }
        this.fwn();
        this.fwp();
    }

    private void aaa(eyl eyl2) {
        eyk eyk2 = (eyk)this.MessageDelegator.aap(22026, this.getGUID(), eyl2.aej());
        this.MessageDelegator.abd(eyk2);
        this.pbs = false;
    }

    private void aaa(eyi eyi2) {
        nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Start ");
        if (!this.pbs) {
            nhv.aav(5, "SFPlayerCityManagement", "handleCityBuildingSessionObjectActivatedRequestMessage() Not managing city");
            return;
        }
        boolean bl = true;
        exm exm2 = (exm)this.MessageDelegator.aap(18747, this.getGUID(), net.dgh);
        exm2.als(pbu);
        switch (eyi2.aglf) {
            case MaintenanceHamlet: {
                exm2.chy(1);
                break;
            }
            case MaintenanceCity: {
                exm2.chy(2);
                break;
            }
            default: {
                assert (false) : "Unknown operation";
                break;
            }
        }
        if (bl) {
            this.pcb = true;
            this.MessageDelegator.abd(exm2);
            this.pcd = eyi2;
        }
    }

    private void aab(exi exi2) {
        nhv.aav(0, "SFPlayerCityManagement", "debugPrintStructureList() CityName:  " + exi2.dxa());
        if (exi2.ktq() == null) {
            nhv.aav(0, "SFPlayerCityManagement", "debugPrintStructureList() NO AVAILABLE BUILDS!");
            return;
        }
        nhv.aav(0, "SFPlayerCityManagement", "debugPrintStructureList() START PRINT");
        for (int i = 0; i < exi2.ktq().length; ++i) {
            exx exx2 = exi2.ktq()[i];
            String string = "Category: " + exx2.zhi + " ElementID: " + exx2.kwd + " ResourceType: " + SFGamelogicInfo.sby().dww(exx2.ResourceType) + " CurrentLevel: " + exx2.kwz + " MaxLevel: " + exx2.kwu + " Pos:" + String.valueOf(exx2.Position) + " Rot: " + String.valueOf(exx2.Rotation.shq());
            nhv.aav(0, "SFPlayerCityManagement", string);
        }
    }

    public void fwp() {
        this.pbs = false;
        eqr eqr2 = (eqr)this.MessageDelegator.aap(2052, this.getGUID(), net.bpbh);
        eqr2.ConfigType = 2;
        eqr2.afur = true;
        eqr2.afus = SFCameraManager$CameraControllerTypes.SIMPLE_ANIMATED;
        this.MessageDelegator.abd(eqr2);
        this.pbw = null;
        this.pbx = null;
    }

    public void bds(int n) {
        if (!this.pbs) {
            nhv.aav(0, "SFPlayerCityManagement", "goToStructure() NOT Managing a city");
            return;
        }
        assert (this.pbw != null);
        if (n < 0) {
            this.aab(this.pbx.Position, this.pbx.Rotation, this.pbx.ResourceType);
            return;
        }
        for (int i = 0; i < this.pbw.length; ++i) {
            exx exx2 = this.pbw[i];
            if (exx2.kwd != n) continue;
            this.aab(exx2.Position, exx2.Rotation, exx2.ResourceType);
            return;
        }
        nhv.aav(5, "SFPlayerCityManagement", "goToStructure() Could not find the ID: " + n);
    }

    private void aab(SFVector3 sFVector3, nir nir2, int n) {
        SFVector3 sFVector32 = this.bdt(n);
        sFVector32.add(sFVector3);
        sFVector32.y += 20.0f;
        SFVector3 sFVector33 = nir2.shq();
        sFVector33.x = 1.5607964f;
        sFVector33.z = 0.0f;
        mhg mhg2 = (mhg)this.MessageDelegator.aae(2058);
        mhg2.aob = net.bpbi;
        mhg2.bgk(net.bbr);
        mhg2.blu(this.getGUID());
        mhg2.avf(false);
        mhg2.bjk(false);
        mhg2.Position = sFVector32;
        mhg2.Rotation = new nir(sFVector33);
        mhg2.Acceleration = 20.0f;
        mhg2.bkpk = 0.0f;
        mhg2.puj = 30.0f;
        mhg2.bkpj = 30;
        this.MessageDelegator.aaa(mhg2);
    }

    private SFVector3 bdt(int n) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 25.0f, 0.0f);
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.urw)) {
            return new SFVector3(0.0f, 20.0f, 0.0f);
        }
        String string = SFResourceConstants.bsc(n);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            nhv.aav(5, "SFPlayerCityManagement", "getSpawnPos() Attmap == null for : " + string);
            return sFVector3;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Spawn Delta");
        if (afk2 == null) {
            nhv.aav(5, "SFPlayerCityManagement", "getSpawnPos() Attachpoint == null for :" + string);
            return sFVector3;
        }
        SFVector3 sFVector32 = new SFVector3(afk2.amy());
        sFVector32.z = 0.0f;
        sFVector32.x = 0.0f;
        return sFVector32;
    }
}

