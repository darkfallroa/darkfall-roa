// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class mbv
extends esw
implements lct {
    private final feg lHV;
    private static final String lLd = "COMMON";
    private static final String lLe = "OUTER";
    private static final String lLf = "DANGER";
    private static final List lHQ = kvs.cgy();
    private static final List lHR = kvs.cgy();
    private static final List lHS = kvs.cgy();
    private static final SFVector3 bnO = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float eS = 0.75f;
    private static final float lHT = 0.5f;
    private Random cmN = new Random();
    private double lHU = 0.0;
    private boolean fN = false;
    private SFVector3 fDj = null;
    private String lLg = null;
    private mci lLh = null;
    private double lLi = 0.0;
    private String lLj = null;

    public mbv(feg feg2, SFGameTime sFGameTime) {
        this.lHV = feg2;
        for (String string : bow.aWB) {
            lHQ.add(string);
        }
        for (String string : bow.bxI) {
            lHR.add(string);
        }
        for (String string : bow.bxJ) {
            lHS.add(string);
        }
        this.co(sFGameTime.TotalTime);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.fN) {
            return;
        }
        if (sFGameTime.TotalTime >= this.lHU) {
            this.lLi = sFGameTime.TotalTime;
            if (!this.cwf()) {
                this.co(this.lLi);
                return;
            }
            mp mp2 = this.lHV.aNK();
            if (mp2 == null) {
                this.co(this.lLi);
                return;
            }
            mp mp3 = mp2.jb();
            if (mp3 == null) {
                this.co(this.lLi);
                return;
            }
            SFGUID sFGUID = mp3.iG();
            if (sFGUID == null) {
                this.co(this.lLi);
                return;
            }
            this.fDj = this.lHV.bu().getPosition();
            if (!hip.bZ(this.fDj)) {
                this.co(this.lLi);
                return;
            }
            this.lLg = hip.ca(this.fDj);
            if (this.lLg == null) {
                this.co(this.lLi);
                return;
            }
            if (lHQ.contains(this.lLg)) {
                this.lLj = lLd;
            } else if (lHR.contains(this.lLg)) {
                this.lLj = lLe;
            } else if (lHS.contains(this.lLg)) {
                this.lLj = lLf;
            }
            if (this.lLj == null) {
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_INVALID_FISHING_TILE, new hbe[0]);
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_INVALID_FISHING_TILE, new hbe[0]);
                this.co(this.lLi);
                return;
            }
            this.lLh = lji.MF(this.lHV.br());
            if (this.lLh == null) {
                dkh.c(5, "SFBoatFishingManager", "createHarvestedResource() No resourceharvestinginfo found for boat '" + hsj.bvJ().getName(this.lHV.br()) + "'");
                this.co(Double.MAX_VALUE);
                assert (false);
                return;
            }
            hty hty2 = this.lHV.cwD().bsI();
            exn exn2 = hty2.eR();
            if (exn2 == null || !(exn2 instanceof fba)) {
                this.co(this.lLi);
                return;
            }
            fba fba2 = (fba)exn2;
            kna kna2 = fba2.rK();
            if (kna2 == null || !(kna2 instanceof gxu)) {
                this.co(this.lLi);
                return;
            }
            gxu gxu2 = (gxu)kna2;
            fec fec2 = gxu2.ccY();
            if (fec2 == null) {
                this.co(this.lLi);
                return;
            }
            int n2 = fec2.cwj();
            if (n2 >= mbz.Mv(this.lHV.cwD().br())) {
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISH_BARREL_FULL, new hbe[0]);
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_FISH_BARREL_FULL, new hbe[0]);
                this.co(sFGameTime.TotalTime);
                return;
            }
            this.fDj.y += 0.5f;
            this.c(this.fDj, bnO, 0.75f);
            this.fN = true;
            return;
        }
    }

    private void c(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(sFVector3);
        dho2.Y(sFVector32);
        dho2.setLength(f2);
        dho2.jse = true;
        this.MessageDelegator.a(dho2);
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (!this.fN) {
            assert (false);
            this.co(this.lLi);
            return;
        }
        if (!this.cwf()) {
            this.co(this.lLi);
            return;
        }
        if (bpi2.ResourceTypes == null) {
            this.co(this.lLi);
            assert (false);
            return;
        }
        if (bpi2.ResourceTypes.length <= 0) {
            this.co(this.lLi);
            assert (false);
            return;
        }
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < bpi2.ResourceTypes.length; ++i2) {
            if (bpi2.ResourceTypes[i2] != lft.lfo || !(bpi2.cKr[i2] < f2)) continue;
            f2 = bpi2.cKr[i2];
            sFVector3 = bpi2.cKs[i2];
            sFGUID = bpi2.cKp[i2];
        }
        if (sFGUID == null || sFVector3 == null) {
            this.co(this.lLi);
            assert (false);
            return;
        }
        this.a(sFGUID, lft.lfo);
    }

    private void a(SFGUID sFGUID, int n2) {
        if (sFGUID == null) {
            this.co(this.lLi);
            assert (false);
            return;
        }
        if (n2 < 0) {
            this.co(this.lLi);
            assert (false);
            return;
        }
        mca mca2 = (mca)this.MessageDelegator.a(6166, this.GUID, bvd.cZs);
        mca2.mG = sFGUID;
        mca2.ResourceType = n2;
        mca2.jse = true;
        mca2.fYx = this.lHV.br();
        this.MessageDelegator.w(mca2);
    }

    private void a(cer cer2) {
        if (!this.fN) {
            this.co(this.lLi);
            assert (false);
            return;
        }
        if (!this.cwf()) {
            this.co(this.lLi);
            return;
        }
        if (cer2.kQU) {
            awu awu2 = (awu)this.MessageDelegator.a(6160, this.GUID, bvd.cWq);
            awu2.bnj = this.lHV.getResourceName() + "_" + this.lLj;
            awu2.bnk = this.MessageDelegator.aKo().getTimeInMillis();
            awu2.jse = true;
            this.MessageDelegator.w(awu2);
            return;
        }
        this.co(this.lLi);
        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_RESOURCE_WATER_EMPTY, new hbe[0]);
        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_RESOURCE_WATER_EMPTY, new hbe[0]);
    }

    /*
     * WARNING - void declaration
     */
    private void a(cfm cfm2) {
        Comparable comparable;
        int n2;
        if (!this.fN) {
            this.co(this.lLi);
            assert (false);
            return;
        }
        if (!this.cwf()) {
            this.co(this.lLi);
            return;
        }
        Map map2 = kvs.cgz();
        imr[] imrArray = cfm2.dCm;
        if (imrArray != null && imrArray.length > 0) {
            imr[] object = imrArray;
            int n3 = object.length;
            for (n2 = 0; n2 < n3; ++n2) {
                imr imr2 = object[n2];
                ft ft2 = (ft)map2.get(imr2.ResourceType);
                if (ft2 == null) {
                    ft ft3 = new ft();
                    ft3.jX = false;
                    ft3.jZ = imr2.jZ;
                    ft3.jW = imr2.jW;
                    ft3.ResourceType = imr2.ResourceType;
                    map2.put(imr2.ResourceType, ft3);
                    continue;
                }
                ft2.jW += imr2.jW;
            }
        }
        ArrayList arrayList = kvs.cgy();
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR;
        if (lHQ.contains(this.lLg)) {
            List list = this.lLh.lKr;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISHING_SUCCESSFULL_COMMON;
        } else if (lHR.contains(this.lLg)) {
            List list = this.lLh.lKs;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISHING_SUCCESSFULL_OUTER;
        } else if (lHS.contains(this.lLg)) {
            List list = this.lLh.lKt;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISHING_SUCCESSFULL_DANGER;
        }
        for (n2 = 1; n2 < 24; ++n2) {
            void var4_9;
            ft[] ftArray = aph.bv((List)var4_9);
            if (ftArray == null) {
                dkh.c(5, "SFBoatFishingManager", "createHarvestedResource() There are no items for HarvestingList '" + var4_9);
                assert (false);
                continue;
            }
            for (Comparable comparable2 : ftArray) {
                comparable = (ft)map2.get(comparable2.ResourceType);
                if (comparable == null) {
                    map2.put(comparable2.ResourceType, comparable2);
                    continue;
                }
                comparable.jW += comparable2.jW;
            }
        }
        if (!map2.isEmpty()) {
            itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
            itz2.aYS = 0;
            itz2.bt = lmr.lnS;
            itz2.SourceObjectGUID = this.lHV.cwD().bsI().getGUID();
            itz2.TargetObjectGUID = this.lHV.cwD().bsI().getGUID();
            itz2.ctM = map2.values().toArray(new ft[map2.size()]);
            itz2.ctN = false;
            itz2.jhq = true;
            this.MessageDelegator.w(itz2);
            this.d(sFChatConstants$ChatNotificationType, new hbe[0]);
            for (Map.Entry entry : map2.entrySet()) {
                Comparable comparable2;
                int n4 = (Integer)entry.getKey();
                int n5 = ((ft)entry.getValue()).jW;
                comparable2 = new lns(lft.JB(n4));
                comparable = new lns(String.valueOf(n5));
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_FISHING_SUCCESSFULL, new hbe[]{comparable, comparable2});
            }
        }
        this.co(this.lLi);
    }

    private void d(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        if (sFChatConstants$ChatNotificationType == null) {
            return;
        }
        mp mp2 = this.lHV.aNK();
        if (mp2 == null) {
            return;
        }
        mp mp3 = mp2.jb();
        if (mp3 == null) {
            return;
        }
        SFGUID sFGUID = mp3.iG();
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = bvd.dO(sFGUID);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), sFGUID2);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray != null && hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private boolean cwf() {
        if (!this.lHV.IK()) {
            return false;
        }
        if (this.lHV.bu() == null) {
            return false;
        }
        th th2 = this.lHV.cwD();
        if (th2 == null) {
            return false;
        }
        hty hty2 = th2.bsI();
        return hty2 != null;
    }

    private void co(double d2) {
        this.lHU = d2 + (double)this.cmN.nextInt(121) + 60.0;
        this.fDj = null;
        this.fN = false;
        this.lLg = null;
        this.lLh = null;
        this.lLi = 0.0;
        this.lLj = null;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                dkh.c(5, "SFBoatFishingManager", "receiveMessage()  System couldn't deliver message type :" + lpv2.lqO + " to " + lpv2.lqR);
                assert (false);
                this.co(this.lLi);
                break;
            }
            case 6161: {
                this.a((cfm)sFMessageBase);
                break;
            }
            case 6167: {
                this.a((cer)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

