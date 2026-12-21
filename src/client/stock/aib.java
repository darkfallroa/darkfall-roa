// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aib
extends cgf
implements cgj {
    private final Map dnc = ner.rzk();
    private final Map dnd = ner.rzk();
    private final Map dne = ner.rzk();
    private final Map dnf = ner.rzk();
    private final Map dng = ner.rzk();
    private final Map cfwr = ner.rzk();
    private static final int dnh = 3;
    private static final double dni = 20.0;
    private static final double dnj = 6.0;
    private final Map dnk = ner.rzk();

    public void atx() {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11098: {
                this.aaa((gyh)sFMessageBase);
                break;
            }
            case 11099: {
                gwk gwk2 = (gwk)sFMessageBase;
                int n = gwk2.ajwp;
                switch (n) {
                    case 0: {
                        this.aaa(gwk2);
                        break;
                    }
                    case 1: {
                        this.aab(gwk2);
                    }
                }
                break;
            }
            case 11117: {
                gwi gwi2 = (gwi)sFMessageBase;
                int n = gwi2.ajwp;
                switch (n) {
                    case 0: {
                        this.aaa(gwi2);
                        break;
                    }
                    case 1: {
                        this.aab(gwi2);
                    }
                }
                break;
            }
            case 11118: {
                gxa gxa2 = (gxa)sFMessageBase;
                int n = gxa2.ajwp;
                switch (n) {
                    case 0: {
                        this.aaa(gxa2);
                        break;
                    }
                    case 1: {
                        this.aab(gxa2);
                    }
                }
                break;
            }
            case 11119: {
                gwz gwz2 = (gwz)sFMessageBase;
                switch (gwz2.ajwp) {
                    case 0: {
                        this.aaa(gwz2);
                        break;
                    }
                    case 1: {
                        this.aab(gwz2);
                    }
                }
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gyh gyh2) {
        SFGUID sFGUID = gyh2.dbz;
        int n = gyh2.agoz;
        switch (n) {
            case 1: {
                if (this.dnc.containsKey(sFGUID)) {
                    nhv.aav(5, "SFMapMarkerTimerManager", "handlePlayerRegistrationMessage() PSOGUID " + String.valueOf(sFGUID) + " Already Registered.Probably Respawned.");
                    this.dnc.put(sFGUID, gyh2.NodeID);
                    this.abe(gyh2.NodeID, sFGUID);
                    break;
                }
                this.dnc.put(sFGUID, gyh2.NodeID);
                this.abe(gyh2.NodeID, sFGUID);
                break;
            }
            case 2: {
                if (this.dnc.remove(sFGUID) != null) {
                    this.afy(gyh2.NodeID);
                    break;
                }
                nhv.aav(5, "SFMapMarkerTimerManager", "handlePlayerRegistrationMessage() PSOGUID " + String.valueOf(sFGUID) + " Is Not Registered.");
                break;
            }
            default: {
                nhv.aav(5, "SFMapMarkerTimerManager", "handlePlayerRegistrationMessage() PSOGUID " + String.valueOf(sFGUID) + " Unknown Reason :" + n);
                assert (false);
                break;
            }
        }
    }

    private void aaa(gxa gxa2) {
        if (this.dnf.containsKey(gxa2.yvw)) {
            // empty if block
        }
        this.dnf.put(gxa2.yvw, new aie(this, gxa2.aggx, gxa2.ResourceType, gxa2.DisplayName, gxa2.akan));
        gxa2.aal(this.getGUID());
        SFGUID sFGUID = null;
        int n = -1;
        for (Map.Entry entry : this.dnc.entrySet()) {
            n = (Integer)entry.getValue();
            sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
            gxa gxa3 = gxa2.lor();
            gxa3.bfa(sFGUID);
            this.MessageDelegator.abd(gxa3);
        }
    }

    private void aab(gxa gxa2) {
        aie aie2 = (aie)this.dnf.remove(gxa2.yvw);
        if (aie2 == null) {
            return;
        }
        gxa2.aal(this.getGUID());
        for (Map.Entry entry : this.dnc.entrySet()) {
            int n = (Integer)entry.getValue();
            SFGUID sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
            gxa gxa3 = gxa2.lor();
            gxa3.bfa(sFGUID);
            this.MessageDelegator.abd(gxa3);
        }
    }

    private void aaa(gwi gwi2) {
        if (this.dne.containsKey(gwi2.pjv)) {
            // empty if block
        }
        this.dne.put(gwi2.pjv, new aif(this, gwi2.Position, gwi2.ResourceType, gwi2.DisplayName, gwi2.dnt, gwi2.dnu, gwi2.dnv, gwi2.dnw, gwi2.pkk));
        gwi2.aal(this.getGUID());
        SFGUID sFGUID = null;
        int n = -1;
        for (Map.Entry entry : this.dnc.entrySet()) {
            n = (Integer)entry.getValue();
            sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
            gwi gwi3 = gwi2.lom();
            gwi3.bfa(sFGUID);
            this.MessageDelegator.abd(gwi3);
        }
    }

    private void aab(gwi gwi2) {
        String string = gwi2.DisplayName;
        aif aif2 = (aif)this.dne.remove(gwi2.pjv);
        if (aif2 != null) {
            gwi2.aal(this.getGUID());
            SFGUID sFGUID = null;
            int n = -1;
            for (Map.Entry entry : this.dnc.entrySet()) {
                n = (Integer)entry.getValue();
                sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
                gwi gwi3 = gwi2.lom();
                gwi3.bfa(sFGUID);
                this.MessageDelegator.abd(gwi3);
            }
            return;
        }
    }

    private void aaa(gwz gwz2) {
        if (this.dng.containsKey(gwz2.pjv)) {
            // empty if block
        }
        if (gwz2.ResourceType == SFResourceConstants.coof) {
            this.cfwr.put(gwz2.pjv, this.MessageDelegator.fcs().TotalTime);
        }
        if (gwz2.dnm != null && !gwz2.dnm.isEmpty()) {
            this.dng.put(gwz2.pjv, new aic(this, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName, gwz2.dnm));
        } else if (gwz2.eaf()) {
            this.dng.put(gwz2.pjv, new aic(this, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName, gwz2.eae()));
        } else {
            this.dng.put(gwz2.pjv, new aic(this, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName));
        }
        for (Map.Entry entry : this.dnc.entrySet()) {
            int n = (Integer)entry.getValue();
            SFGUID sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
            gwz gwz3 = gwz2.loq();
            gwz3.aal(this.GUID);
            gwz3.bfa(sFGUID);
            this.MessageDelegator.abd(gwz3);
        }
    }

    private void aab(gwz gwz2) {
        this.cfwr.remove(gwz2.pjv);
        aic aic2 = (aic)this.dng.remove(gwz2.pjv);
        if (aic2 == null) {
            return;
        }
        for (Map.Entry entry : this.dnc.entrySet()) {
            int n = (Integer)entry.getValue();
            SFGUID sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
            gwz gwz3 = gwz2.loq();
            gwz3.aal(this.GUID);
            gwz3.bfa(sFGUID);
            this.MessageDelegator.abd(gwz3);
        }
    }

    private void aaa(gwk gwk2) {
        if (this.dnd.containsKey(gwk2.pjv)) {
            // empty if block
        }
        this.dnd.put(gwk2.pjv, new aid(this, gwk2.Position, gwk2.ResourceType, gwk2.DisplayName, gwk2.dno, gwk2.dnp, gwk2.dnq, gwk2.qzf, gwk2.Duration, gwk2.dnr));
        gwk2.aal(this.getGUID());
        SFGUID sFGUID = null;
        int n = -1;
        for (Map.Entry entry : this.dnc.entrySet()) {
            n = (Integer)entry.getValue();
            sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
            gwk gwk3 = gwk2.loo();
            gwk3.bfa(sFGUID);
            this.MessageDelegator.abd(gwk3);
        }
    }

    private void aab(gwk gwk2) {
        String string = gwk2.DisplayName;
        aid aid2 = (aid)this.dnd.remove(gwk2.pjv);
        if (aid2 != null) {
            gwk2.aal(this.getGUID());
            SFGUID sFGUID = null;
            int n = -1;
            for (Map.Entry entry : this.dnc.entrySet()) {
                n = (Integer)entry.getValue();
                sFGUID = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
                gwk gwk3 = gwk2.loo();
                gwk3.bfa(sFGUID);
                this.MessageDelegator.abd(gwk3);
            }
            return;
        }
        nhv.aav(5, "SFMapMarkerTimerManager", "handleMarkerRemoveMessage() There Is No Marker With Name " + string);
    }

    private void abe(int n, SFGUID sFGUID) {
        gxv gxv2;
        Object object;
        SFGUID sFGUID2 = new SFGUID(n, net.bpev.getObjectSpaceGUID(), net.bpev.getObjectGUID());
        for (Map.Entry entry : this.dnd.entrySet()) {
            object = (aid)entry.getValue();
            gxv2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), sFGUID2);
            ((gwk)gxv2).ajwp = 0;
            ((gwk)gxv2).DisplayName = ((aid)object).DisplayName;
            ((gwk)gxv2).dno = ((aid)object).dno;
            ((gwk)gxv2).dnp = ((aid)object).dnp;
            ((gwk)gxv2).dnq = ((aid)object).dnq;
            ((gwk)gxv2).qzf = ((aid)object).qzf;
            ((gwk)gxv2).ResourceType = ((aid)object).ResourceType;
            ((gwk)gxv2).Duration = ((aid)object).Duration;
            ((gwk)gxv2).dnr = ((aid)object).dnr;
            ((gwk)gxv2).Position = ((aid)object).Position;
            ((gwk)gxv2).pjv = (SFGUID)entry.getKey();
            this.MessageDelegator.abd(gxv2);
        }
        for (Map.Entry entry : this.dne.entrySet()) {
            object = (aif)entry.getValue();
            gxv2 = (gwi)this.MessageDelegator.aap(11117, this.getGUID(), sFGUID2);
            ((gwi)gxv2).pjv = (SFGUID)entry.getKey();
            ((gwi)gxv2).Position = ((aif)object).Position;
            ((gwi)gxv2).dnw = ((aif)object).dnw;
            ((gwi)gxv2).dnt = ((aif)object).dnt;
            ((gwi)gxv2).dnu = ((aif)object).dnu;
            ((gwi)gxv2).dnv = ((aif)object).dnv;
            ((gwi)gxv2).ajwp = 0;
            ((gwi)gxv2).ResourceType = ((aif)object).ResourceType;
            ((gwi)gxv2).DisplayName = ((aif)object).DisplayName;
            if (((aif)object).dnx != null) {
                ((gwi)gxv2).pkk = ((aif)object).dnx;
            }
            this.MessageDelegator.abd(gxv2);
        }
        for (Map.Entry entry : this.dnf.entrySet()) {
            object = (aie)entry.getValue();
            gxv2 = (gxa)this.MessageDelegator.aap(11118, this.getGUID(), sFGUID2);
            ((gxa)gxv2).yvw = (SFGUID)entry.getKey();
            ((gxa)gxv2).aggx = ((aie)object).Position;
            ((gxa)gxv2).DisplayName = ((aie)object).DisplayName;
            ((gxa)gxv2).akan = ((aie)object).dns;
            ((gxa)gxv2).ResourceType = ((aie)object).ResourceType;
            ((gxa)gxv2).ajwp = 0;
            this.MessageDelegator.abd(gxv2);
        }
        for (Map.Entry entry : this.dng.entrySet()) {
            object = (aic)entry.getValue();
            gxv2 = (gwz)this.MessageDelegator.aap(11119, this.getGUID(), sFGUID2);
            ((gwz)gxv2).pjv = (SFGUID)entry.getKey();
            ((gwz)gxv2).Position = ((aic)object).Position;
            ((gwz)gxv2).DisplayName = ((aic)object).DisplayName;
            ((gwz)gxv2).ResourceType = ((aic)object).ResourceType;
            if (((aic)object).dnm != null && !((aic)object).dnm.isEmpty()) {
                ((gwz)gxv2).dnm = ((aic)object).dnm;
            } else if (((aic)object).dnn != null && ((aic)object).dnn != SFRaceAlliance.UNKNOWN) {
                ((gwz)gxv2).aad(((aic)object).dnn);
            }
            ((gwz)gxv2).ajwp = 0;
            this.MessageDelegator.abd(gxv2);
        }
    }

    private void afy(int n) {
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        int n = sFMiddlewareMessage.log();
        switch (n) {
            case 270: {
                this.aab((lzy)sFMiddlewareMessage);
            }
        }
    }

    private void aab(lzy lzy2) {
        if (lzy2.bium instanceof gwk) {
            gwk gwk2 = (gwk)lzy2.bium;
            nhz nhz2 = new nhz(gwk2.ess(), gwk2.pjv);
            nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() OriginalFromGUID : " + String.valueOf(lzy2.nvz) + " OriginalToGUID :" + String.valueOf(lzy2.acon));
            nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Failed marker " + gwk2.DisplayName + " To Client :" + String.valueOf(gwk2.ess()) + " Duration :" + gwk2.Duration + " Started At :" + gwk2.dnr);
            if (!this.dnk.containsKey(nhz2)) {
                nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() First try to resend the message.");
                this.dnk.put(nhz2, new nhz(1, this.MessageDelegator.fcs().TotalTime));
            } else {
                nhz nhz3 = (nhz)this.dnk.get(nhz2);
                int n = (Integer)nhz3.bszv;
                double d = this.MessageDelegator.fcs().TotalTime;
                double d2 = (Double)nhz3.bszw;
                double d3 = d - d2;
                if (d3 < 6.0) {
                    nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Wait Some More.Last Time :" + d2 + " Current Time :" + d);
                    return;
                }
                if (n > 3) {
                    nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() No more tries.Last Time :" + d2 + " Tries :" + n);
                    return;
                }
                nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Another try.Last Time :" + d2 + " Tries :" + n);
                nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Current Time          :" + d + " Current Tries :" + n + "1");
                this.dnk.put(nhz2, new nhz(n + 1, d));
            }
            this.MessageDelegator.abd(gwk2);
            return;
        }
        nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() OriginalFromGUID      :" + String.valueOf(lzy2.nvz) + " OriginalToGUID :" + String.valueOf(lzy2.acon));
        nhv.aav(5, "SFMapMarkerTimerManager", "handleMiddlewareDeliveryErrorMessage() Failed Source Message :" + String.valueOf(lzy2.bium));
        assert (false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.pet();
        if (this.dnk.isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry object : this.dnk.entrySet()) {
            nhz nhz2 = (nhz)object.getKey();
            nhz nhz3 = (nhz)object.getValue();
            double d = (Double)nhz3.bszw;
            if (!(this.MessageDelegator.fcs().TotalTime - d > 20.0)) continue;
            arrayList.add(nhz2);
        }
        for (nhz nhz4 : arrayList) {
            this.dnk.remove(nhz4);
        }
        arrayList.clear();
    }

    private void pet() {
        if (this.cfwr.isEmpty()) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.cfwr.entrySet()) {
            if (!qko.aao((Double)entry.getValue(), d)) continue;
            arrayList.add((SFGUID)entry.getKey());
        }
        for (Map.Entry entry : arrayList) {
            aic aic2 = (aic)this.dng.get(entry);
            gwz gwz2 = (gwz)this.MessageDelegator.aap(11119, this.GUID, this.GUID);
            gwz2.pjv = entry;
            gwz2.Position = aic2 != null && aic2.Position != null ? aic2.Position : new SFVector3();
            gwz2.ResourceType = SFResourceConstants.coof;
            gwz2.DisplayName = "";
            gwz2.ajwp = 1;
            this.aab(gwz2);
        }
    }
}

