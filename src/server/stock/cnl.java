// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cnl
extends esw
implements lct {
    private final Map dNT = kvs.cgz();
    private final Map dNU = kvs.cgz();
    private static final int dNV = 3;
    private static final double dNW = 20.0;
    private static final double dNX = 6.0;
    private final Map dNY = kvs.cgz();

    public void ahV() {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11098: {
                this.a((adi)sFMessageBase);
                break;
            }
            case 11099: {
                btz btz2 = (btz)sFMessageBase;
                int n2 = btz2.bxp;
                switch (n2) {
                    case 0: {
                        this.a(btz2);
                        break;
                    }
                    case 1: {
                        this.b(btz2);
                    }
                }
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(adi adi2) {
        SFGUID sFGUID = adi2.kT;
        int n2 = adi2.LZ;
        switch (n2) {
            case 1: {
                if (this.dNT.containsKey(sFGUID)) {
                    dkh.c(5, "SFMapMarkerTimerManager", "handlePlayerRegistrationMessage() PSOGUID " + sFGUID + " Already Registered.Probably Respawned.");
                    this.dNT.put(sFGUID, adi2.NodeID);
                    this.lS(adi2.NodeID);
                    break;
                }
                this.dNT.put(sFGUID, adi2.NodeID);
                this.lS(adi2.NodeID);
                break;
            }
            case 2: {
                if (this.dNT.remove(sFGUID) != null) {
                    this.lT(adi2.NodeID);
                    break;
                }
                dkh.c(5, "SFMapMarkerTimerManager", "handlePlayerRegistrationMessage() PSOGUID " + sFGUID + " Is Not Registered.");
                break;
            }
            default: {
                dkh.c(5, "SFMapMarkerTimerManager", "handlePlayerRegistrationMessage() PSOGUID " + sFGUID + " Unknown Reason :" + n2);
                assert (false);
                break;
            }
        }
    }

    private void a(btz btz2) {
        if (this.dNU.containsKey(btz2.cQS)) {
            // empty if block
        }
        this.dNU.put(btz2.cQS, new adw(this, btz2.Position, btz2.ResourceType, btz2.DisplayName, btz2.Duration, btz2.amg));
        btz2.l(this.getGUID());
        SFGUID sFGUID = null;
        int n2 = -1;
        for (Map.Entry entry : this.dNT.entrySet()) {
            n2 = (Integer)entry.getValue();
            sFGUID = new SFGUID(n2, bvd.cYD.getObjectSpaceGUID(), bvd.cYD.getObjectGUID());
            btz btz3 = btz2.Ws();
            btz3.hD(sFGUID);
            this.MessageDelegator.w(btz3);
        }
    }

    private void b(btz btz2) {
        String string = btz2.DisplayName;
        adw adw2 = (adw)this.dNU.remove(btz2.cQS);
        if (adw2 != null) {
            btz2.l(this.getGUID());
            SFGUID sFGUID = null;
            int n2 = -1;
            for (Map.Entry entry : this.dNT.entrySet()) {
                n2 = (Integer)entry.getValue();
                sFGUID = new SFGUID(n2, bvd.cYD.getObjectSpaceGUID(), bvd.cYD.getObjectGUID());
                btz btz3 = btz2.Ws();
                btz3.hD(sFGUID);
                this.MessageDelegator.w(btz3);
            }
            return;
        }
        dkh.c(5, "SFMapMarkerTimerManager", "handleMarkerRemoveMessage() There Is No Marker With Name " + string);
    }

    private void lS(int n2) {
        SFGUID sFGUID = new SFGUID(n2, bvd.cYD.getObjectSpaceGUID(), bvd.cYD.getObjectGUID());
        for (Map.Entry entry : this.dNU.entrySet()) {
            adw adw2 = (adw)entry.getValue();
            btz btz2 = (btz)this.MessageDelegator.a(11099, this.getGUID(), sFGUID);
            btz2.bxp = 0;
            btz2.DisplayName = adw2.DisplayName;
            btz2.ResourceType = adw2.ResourceType;
            btz2.Duration = adw2.Duration;
            btz2.amg = adw2.amg;
            btz2.Position = adw2.Position;
            btz2.cQS = (SFGUID)entry.getKey();
            this.MessageDelegator.w(btz2);
        }
    }

    private void lT(int n2) {
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        int n2 = sFMiddlewareMessage.getMessageType();
        switch (n2) {
            case 270: {
                this.a((dky)sFMiddlewareMessage);
            }
        }
    }

    private void a(dky dky2) {
        if (dky2.euf instanceof btz) {
            btz btz2 = (btz)dky2.euf;
            gms gms2 = new gms(btz2.alC(), btz2.cQS);
            dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() OriginalFromGUID : " + dky2.eub + " OriginalToGUID :" + dky2.euc);
            dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Failed marker " + btz2.DisplayName + " To Client :" + btz2.alC() + " Duration :" + btz2.Duration + " Started At :" + btz2.amg);
            if (!this.dNY.containsKey(gms2)) {
                dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() First try to resend the message.");
                this.dNY.put(gms2, new gms(1, this.MessageDelegator.yx().TotalTime));
            } else {
                gms gms3 = (gms)this.dNY.get(gms2);
                int n2 = (Integer)gms3.fGI;
                double d2 = this.MessageDelegator.yx().TotalTime;
                double d3 = (Double)gms3.fGJ;
                double d4 = d2 - d3;
                if (d4 < 6.0) {
                    dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Wait Some More.Last Time :" + d3 + " Current Time :" + d2);
                    return;
                }
                if (n2 > 3) {
                    dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() No more tries.Last Time :" + d3 + " Tries :" + n2);
                    return;
                }
                dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Another try.Last Time :" + d3 + " Tries :" + n2);
                dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Current Time          :" + d2 + " Current Tries :" + n2 + 1);
                this.dNY.put(gms2, new gms(n2 + 1, d2));
            }
            this.MessageDelegator.w(btz2);
            return;
        }
        dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() OriginalFromGUID      :" + dky2.eub + " OriginalToGUID :" + dky2.euc);
        dkh.c(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Failed Source Message :" + dky2.euf);
        assert (false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dNY.isEmpty()) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry object : this.dNY.entrySet()) {
            gms gms2 = (gms)object.getKey();
            gms gms3 = (gms)object.getValue();
            double d2 = (Double)gms3.fGJ;
            if (!(this.MessageDelegator.yx().TotalTime - d2 > 20.0)) continue;
            arrayList.add(gms2);
        }
        for (gms gms4 : arrayList) {
            this.dNY.remove(gms4);
        }
        arrayList.clear();
    }
}

