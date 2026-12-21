// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dqg {
    final dqj yue;
    private int dah = 0;
    private Map yuf = null;
    private boolean yug = false;
    private Map yuh = ner.rzk();

    public dqg(dqj dqj2) {
        this.yue = dqj2;
        this.yuf = ner.rzk();
    }

    public void abb(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24582: {
                this.aaa((hbb)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13887: {
                this.aaa((fcm)sFMessageBase);
                break;
            }
            case 7965: {
                this.aab((fwr)sFMessageBase);
                break;
            }
            case 18703: {
                this.aaa((ewm)sFMessageBase);
                break;
            }
            case 18736: {
                this.aaa((ewj)sFMessageBase);
                break;
            }
            case 11107: {
                this.aac((gwc)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            case 9251: {
                this.aab((fov)sFMessageBase);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void aaa(hbb hbb2) {
        if (hbb2.akfn == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleTeleporterAccessRequestMessage(): Message.TeleportationChamberGUID is null");
            assert (false);
            return;
        }
        if (hbb2.mvx == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleTeleporterAccessRequestMessage(): Message.PlayerPSOGUID is null");
            assert (false);
            return;
        }
        if (this.yuh.containsKey(hbb2.mvx)) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleTeleporterAccessRequestMessage(): Already have a session for " + String.valueOf(hbb2.mvx));
            assert (false);
            return;
        }
        int n = this.yue.jkj();
        if (n != 6) {
            int n2 = hbb2.aej().getNodeID();
            this.aac(n, n2, hbb2.mvx, -1);
            return;
        }
        SFGUID sFGUID = net.bmr(hbb2.mvx);
        dqi dqi2 = new dqi(this, sFGUID);
        dqi2.eiy = hbb2.dqd;
        this.yuh.put(hbb2.mvx, dqi2);
        ery ery2 = (ery)this.yue.getMessageDelegator().aap(12812, this.yue.getGUID(), hbb2.mvx);
        ery2.acom = true;
        ery2.nhn = hbb2.mvx.getObjectSpaceGUID();
        this.yue.getMessageDelegator().abd(ery2);
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        SFGUID sFGUID = net.dwn(n);
        dqi dqi2 = (dqi)this.yuh.get(sFGUID);
        if (dqi2 == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleCharacterNamedPropertiesResponseMessage(): Could not find request for PSOGUID " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        int n2 = this.yue.jkj();
        if (n2 != 6) {
            this.aac(n2, erz2.axt(), sFGUID, -1);
            return;
        }
        if (!erz2.bla()) {
            this.yuh.remove(sFGUID);
            return;
        }
        SFVector3 sFVector3 = erz2.getPosition();
        if (sFVector3 == null) {
            this.aac(10, erz2.axt(), sFGUID, -1);
            return;
        }
        float f = Math.abs(this.yue.kwc.getPosition().distanceLength(sFVector3));
        if (f > 13.0f) {
            this.aac(10, erz2.axt(), sFGUID, -1);
            return;
        }
        if (erz2.bxw()) {
            this.aac(12, erz2.axt(), sFGUID, -1);
            return;
        }
        dqi2.dcl = erz2.axt();
        dqi2.esz = erz2.auz();
        SFGUID sFGUID2 = this.yue.kwf.dxf();
        if (dqi2.esz == null) {
            dqi2.yum = 2;
            this.aav(dqi2.yum, sFGUID);
            return;
        }
        if (dqi2.esz.equals(sFGUID2)) {
            dqi2.yum = 1;
            this.aav(dqi2.yum, sFGUID);
            return;
        }
        fcl fcl2 = (fcl)this.yue.getMessageDelegator().aap(13886, this.yue.getGUID(), sFGUID2);
        fcl2.avf(true);
        fcl2.esz = dqi2.esz;
        fcl2.nhn = n;
        this.yue.getMessageDelegator().abd(fcl2);
    }

    private void aaa(fcm fcm2) {
        int n = fcm2.hqo();
        SFGUID sFGUID = net.dwn(n);
        dqi dqi2 = (dqi)this.yuh.get(sFGUID);
        if (dqi2 == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleClanRelationToClanResponseMessage(): Could not find request for " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        int n2 = this.yue.jkj();
        if (n2 != 6) {
            this.aac(10, dqi2.dcl, sFGUID, -1);
            return;
        }
        int n3 = fcm2.agrp;
        if (n3 == SFClanPoliticsTypes.ENEMY.ordinal()) {
            dqi2.yum = 3;
            this.aav(3, sFGUID);
            return;
        }
        dqi2.yum = 2;
        this.aav(2, sFGUID);
    }

    private void aab(fwr fwr2) {
        int n = fwr2.hqo();
        SFGUID sFGUID = net.dwn(n);
        dqi dqi2 = (dqi)this.yuh.get(sFGUID);
        if (dqi2 == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleInventoryQueryInfoResponseMessage(): Could not find Request for PSOGUID " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        int n2 = this.yue.jkj();
        if (n2 != 6) {
            this.aac(n2, dqi2.dcl, sFGUID, -1);
            return;
        }
        boolean bl = fwr2.aike;
        if (bl) {
            this.aac(4, dqi2.dcl, sFGUID, dqi2.yum);
            return;
        }
        dqi2.hct = fwr2.aikf;
        if (dqi2.yun) {
            if (dqi2.yuo == null) {
                nhv.aav(5, "SFTeleportationChamberManager", "handleInventoryQueryInfoResponseMessage(): Request.SelectedCityGUID is null");
                assert (false);
                return;
            }
            SFGUID sFGUID2 = this.yue.kwf.dxf();
            ewl ewl2 = (ewl)this.yue.getMessageDelegator().aap(18702, this.yue.getGUID(), sFGUID2);
            ewl2.lms = dqi2.yuo;
            ewl2.nhn = n;
            this.yue.getMessageDelegator().abd(ewl2);
            return;
        }
        SFGUID sFGUID3 = this.yue.kwf.dxf();
        ewl ewl3 = (ewl)this.yue.getMessageDelegator().aap(18702, this.yue.getGUID(), sFGUID3);
        ewl3.nhn = n;
        ewl3.agha = true;
        this.yue.getMessageDelegator().abd(ewl3);
    }

    private void aaa(ewm ewm2) {
        int n = ewm2.hqo();
        SFGUID sFGUID = net.dwn(n);
        dqi dqi2 = (dqi)this.yuh.get(sFGUID);
        if (dqi2 == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleCityInformationResponseMessage(): Could not find request for " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        int n2 = this.yue.jkj();
        if (n2 != 6) {
            this.aac(n2, dqi2.dcl, sFGUID, -1);
            return;
        }
        if (ewm2.aghe == null || ewm2.aghe.length == 0 || ewm2.aghc == null || ewm2.aghc.length != ewm2.aghe.length || ewm2.aghk == null || ewm2.aghk.length != ewm2.aghe.length) {
            this.aac(5, dqi2.dcl, sFGUID, -1);
            return;
        }
        for (int i = 0; i < ewm2.aghe.length; ++i) {
            if (this.yue.kwf.getGUID().equals(ewm2.aghe[i])) continue;
            Object object = new dqh(this);
            ((dqh)object).gql = ewm2.aghc[i];
            ((dqh)object).yuj = ewm2.aghk[i];
            ((dqh)object).yuk = null;
            ((dqh)object).yul = -1;
            dqi2.yuq.put(ewm2.aghe[i], object);
        }
        if (dqi2.yuq.isEmpty()) {
            this.aac(5, dqi2.dcl, sFGUID, -1);
            return;
        }
        for (Object object : dqi2.yuq.keySet()) {
            ewi ewi2 = (ewi)this.yue.getMessageDelegator().aap(18735, this.yue.getGUID(), (SFGUID)object);
            ewi2.nhn = n;
            this.yue.getMessageDelegator().abd(ewi2);
            dqi2.yup.add(object);
        }
    }

    private void aaa(ewj ewj2) {
        Object object;
        Object object3;
        SFVector3[] sFVector3Array;
        String[] stringArray;
        int n = ewj2.hqo();
        SFGUID sFGUID = net.dwn(n);
        dqi dqi2 = (dqi)this.yuh.get(sFGUID);
        if (dqi2 == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleCityExitPortalResponseMessage(): Could not find request for " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        int n2 = this.yue.jkj();
        if (n2 != 6) {
            this.aac(n2, dqi2.dcl, sFGUID, -1);
            return;
        }
        boolean bl = dqi2.yup.remove(ewj2.aej());
        assert (bl);
        assert (dqi2.yuq.containsKey(ewj2.aej()));
        SFVector3 sFVector3 = ewj2.aggx;
        int n3 = ewj2.aggy;
        Set set2 = dqi2.yuq.entrySet();
        Object object4 = set2.iterator();
        while (object4.hasNext()) {
            stringArray = object4.next();
            sFVector3Array = (SFVector3[])stringArray.getValue();
            object3 = (SFGUID)stringArray.getKey();
            if (!((SFGUID)object3).equals(ewj2.aej())) continue;
            if (sFVector3 == null) {
                object4.remove();
                break;
            }
            sFVector3Array.yuk = sFVector3;
            sFVector3Array.yul = n3;
            break;
        }
        if (!dqi2.yup.isEmpty()) {
            return;
        }
        if (dqi2.yuq.isEmpty()) {
            this.aac(5, dqi2.dcl, sFGUID, -1);
            return;
        }
        if (dqi2.yun) {
            if (this.yug) {
                this.aac(9, dqi2.dcl, sFGUID, -1);
                return;
            }
            object4 = (fwz)this.yue.getMessageDelegator().aap(7981, this.yue.getGUID(), sFGUID);
            object4.acom = true;
            object4.ResourceType = SFResourceConstants.uun;
            object4.gjm = dqi2.yum;
            object4.nhn = n;
            this.yue.getMessageDelegator().abd((SFMessageBase)object4);
            this.yug = true;
            return;
        }
        object4 = new SFGUID[dqi2.yuq.size()];
        stringArray = new String[dqi2.yuq.size()];
        sFVector3Array = new SFVector3[dqi2.yuq.size()];
        object3 = new int[dqi2.yuq.size()];
        int n4 = 0;
        set2 = dqi2.yuq.entrySet();
        for (Map.Entry object22 : set2) {
            SFGUID sFGUID2;
            object = (dqh)object22.getValue();
            object4[n4] = sFGUID2 = (SFGUID)object22.getKey();
            stringArray[n4] = ((dqh)object).gql;
            sFVector3Array[n4] = ((dqh)object).yuj;
            object3[n4] = ((dqh)object).yul;
            ++n4;
        }
        SFGUID sFGUID3 = new SFGUID(dqi2.dcl, net.bpew.getObjectSpaceGUID(), net.bpew.getObjectGUID());
        gwd gwd2 = (gwd)this.yue.getMessageDelegator().aap(11106, this.yue.getGUID(), sFGUID3);
        gwd2.aghe = object4;
        gwd2.aghc = stringArray;
        gwd2.aghk = sFVector3Array;
        gwd2.ahyd = (int[])object3;
        gwd2.acom = true;
        gwd2.nhn = n;
        this.yuf.put(this.dah, gwd2);
        object = (fou)this.yue.getMessageDelegator().aap(9250, this.yue.getGUID(), dqi2.eiy);
        ((fnx)object).blt(this.dah++);
        ((fou)object).awv(true);
        ((fou)object).agv(10.0);
        this.yue.getMessageDelegator().abd((SFMessageBase)object);
        this.yuh.remove(sFGUID);
    }

    private void aab(fov fov2) {
        gwd gwd2 = (gwd)this.yuf.remove(fov2.hqo());
        if (gwd2 == null) {
            return;
        }
        if (fov2.lcb()) {
            this.yue.getMessageDelegator().abd(gwd2);
        } else {
            this.aac(7, gwd2.ess().getNodeID(), net.dwn(gwd2.nhn), -1);
        }
    }

    private void aac(gwc gwc2) {
        int n = gwc2.hqo();
        SFGUID sFGUID = net.dwn(n);
        SFGUID sFGUID2 = net.bmr(sFGUID);
        dqi dqi2 = (dqi)this.yuh.get(sFGUID);
        if (dqi2 != null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleSystemClientClanTeleportationPortalSelectedMessage(): Could not find request for " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        int n2 = this.yue.jkj();
        if (n2 != 6) {
            int n3 = gwc2.aej().getNodeID();
            this.aac(n2, n3, sFGUID, -1);
            return;
        }
        if (gwc2.lms == null) {
            int n4 = gwc2.aej().getNodeID();
            this.aac(7, n4, sFGUID, -1);
            return;
        }
        dqi2 = new dqi(this, sFGUID2);
        this.yuh.put(sFGUID, dqi2);
        dqi2.yun = true;
        dqi2.yuo = gwc2.lms;
        ery ery2 = (ery)this.yue.getMessageDelegator().aap(12812, this.yue.getGUID(), sFGUID);
        ery2.acom = true;
        ery2.nhn = n;
        this.yue.getMessageDelegator().abd(ery2);
    }

    private void aaa(fxa fxa2) {
        int n = fxa2.hqo();
        SFGUID sFGUID = net.dwn(n);
        dqi dqi2 = (dqi)this.yuh.get(sFGUID);
        if (dqi2 == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleInventoryResourceRemoveResponseMessage(): Could not find request for " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        this.yug = false;
        if (!fxa2.aikt) {
            this.aac(9, dqi2.dcl, sFGUID, -1);
            return;
        }
        dqh dqh2 = (dqh)dqi2.yuq.get(dqi2.yuo);
        if (dqh2 == null) {
            nhv.aav(5, "SFTeleportationChamberManager", "handleInventoryResourceRemoveResponseMessage(): Could not find CityPortalInfo for " + String.valueOf(dqi2.yuo));
            this.yuh.remove(sFGUID);
            assert (false);
            return;
        }
        this.yue.afk(this.yue.getMessageDelegator().fcs().TotalTime);
        this.yue.asl(true);
        this.yue.asm(true);
        gxm gxm2 = (gxm)this.yue.getMessageDelegator().aap(11052, this.yue.getGUID(), dqi2.dgi);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = dqh2.yuk;
        this.yue.getMessageDelegator().abd(gxm2);
        this.yuh.remove(sFGUID);
    }

    private void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        int n = gxy2.akci;
        int n2 = gxy2.akcj;
        SFGUID sFGUID = net.dwn(n2);
        int n3 = -1;
        dqi dqi2 = (dqi)this.yuh.remove(sFGUID);
        if (dqi2 == null) {
            assert (gxy2.akci == 11106);
            n3 = gxy2.lpe().getNodeID();
        } else {
            n3 = dqi2.dcl;
        }
        assert (n3 != -1);
        switch (n) {
            case 7964: 
            case 11052: 
            case 11106: 
            case 13886: 
            case 18702: 
            case 18735: {
                this.aac(9, n3, sFGUID, -1);
                break;
            }
            case 7981: {
                this.aac(9, n3, sFGUID, -1);
                this.yug = false;
                break;
            }
        }
    }

    private void aav(int n, SFGUID sFGUID) {
        fwq fwq2 = (fwq)this.yue.getMessageDelegator().aap(7964, this.yue.getGUID(), sFGUID);
        fwq2.ResourceTypes = new int[]{SFResourceConstants.uun};
        fwq2.ahtg = new int[]{n};
        fwq2.aikc = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fwq2.nhn = sFGUID.getObjectSpaceGUID();
        this.yue.getMessageDelegator().abd(fwq2);
    }

    private void aac(int n, int n2, SFGUID sFGUID, int n3) {
        SFGUID sFGUID2 = new SFGUID(n2, net.bpew.getObjectSpaceGUID(), net.bpew.getObjectGUID());
        hbc hbc2 = (hbc)this.yue.getMessageDelegator().aap(24583, this.yue.getGUID(), sFGUID2);
        hbc2.agn = n;
        hbc2.akfo = n3;
        this.yue.getMessageDelegator().abd(hbc2);
        this.yuh.remove(sFGUID);
    }
}

