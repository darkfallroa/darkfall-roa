// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kcx {
    final pb kjx;
    private boolean bhw = false;
    private Map kjy = kvs.cgz();

    public kcx(pb pb2) {
        this.kjx = pb2;
    }

    public void L(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24582: {
                this.a((bgg)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13887: {
                this.b((iwd)sFMessageBase);
                break;
            }
            case 7965: {
                this.c((csc)sFMessageBase);
                break;
            }
            case 18703: {
                this.a((hms)sFMessageBase);
                break;
            }
            case 18736: {
                this.a((lfv)sFMessageBase);
                break;
            }
            case 11107: {
                this.a((dqg)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((lpv)sFMessageBase);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void a(bgg bgg2) {
        if (bgg2.cpO == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleTeleporterAccessRequestMessage(): Message.TeleportationChamberGUID is null");
            assert (false);
            return;
        }
        if (bgg2.mD == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleTeleporterAccessRequestMessage(): Message.PlayerPSOGUID is null");
            assert (false);
            return;
        }
        if (this.kjy.containsKey(bgg2.mD)) {
            dkh.c(5, "SFTeleportationChamberManager", "handleTeleporterAccessRequestMessage(): Already have a session for " + bgg2.mD);
            assert (false);
            return;
        }
        int n2 = this.kjx.lB();
        if (n2 != 6) {
            int n3 = bgg2.cC().getNodeID();
            this.c(n2, n3, bgg2.mD, -1);
            return;
        }
        SFGUID sFGUID = bvd.dN(bgg2.mD);
        elf elf2 = new elf(this, sFGUID);
        this.kjy.put(bgg2.mD, elf2);
        gmi gmi2 = (gmi)this.kjx.getMessageDelegator().a(12811, this.kjx.getGUID(), bgg2.mD);
        gmi2.jse = true;
        gmi2.bu = bgg2.mD.getObjectSpaceGUID();
        this.kjx.getMessageDelegator().w(gmi2);
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        SFGUID sFGUID = bvd.jH(n2);
        elf elf2 = (elf)this.kjy.get(sFGUID);
        if (elf2 == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleCharacterNamedPropertiesResponseMessage(): Could not find request for PSOGUID " + sFGUID);
            assert (false);
            return;
        }
        int n3 = this.kjx.lB();
        if (n3 != 6) {
            this.c(n3, aem2.uD(), sFGUID, -1);
            return;
        }
        if (!aem2.uC()) {
            this.kjy.remove(sFGUID);
            return;
        }
        SFVector3 sFVector3 = aem2.getPosition();
        if (sFVector3 == null) {
            this.c(10, aem2.uD(), sFGUID, -1);
            return;
        }
        float f2 = Math.abs(this.kjx.jxW.getPosition().distanceLength(sFVector3));
        if (f2 > 13.0f) {
            this.c(10, aem2.uD(), sFGUID, -1);
            return;
        }
        elf2.ano = aem2.uD();
        elf2.L = aem2.nu();
        SFGUID sFGUID2 = this.kjx.jxX.aiv();
        if (elf2.L == null) {
            elf2.fqN = 2;
            this.s(elf2.fqN, sFGUID);
            return;
        }
        if (elf2.L.equals(sFGUID2)) {
            elf2.fqN = 1;
            this.s(elf2.fqN, sFGUID);
            return;
        }
        ako ako2 = (ako)this.kjx.getMessageDelegator().a(13886, this.kjx.getGUID(), sFGUID2);
        ako2.mP(true);
        ako2.L = elf2.L;
        ako2.bu = n2;
        this.kjx.getMessageDelegator().w(ako2);
    }

    private void b(iwd iwd2) {
        int n2 = iwd2.ac();
        SFGUID sFGUID = bvd.jH(n2);
        elf elf2 = (elf)this.kjy.get(sFGUID);
        if (elf2 == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleClanRelationToClanResponseMessage(): Could not find request for " + sFGUID);
            assert (false);
            return;
        }
        int n3 = this.kjx.lB();
        if (n3 != 6) {
            this.c(10, elf2.ano, sFGUID, -1);
            return;
        }
        int n4 = iwd2.jjR;
        if (n4 == SFClanPoliticsTypes.ENEMY.ordinal()) {
            elf2.fqN = 3;
            this.s(3, sFGUID);
            return;
        }
        elf2.fqN = 2;
        this.s(2, sFGUID);
    }

    private void c(csc csc2) {
        int n2 = csc2.ac();
        SFGUID sFGUID = bvd.jH(n2);
        elf elf2 = (elf)this.kjy.get(sFGUID);
        if (elf2 == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleInventoryQueryInfoResponseMessage(): Could not find Request for PSOGUID " + sFGUID);
            assert (false);
            return;
        }
        int n3 = this.kjx.lB();
        if (n3 != 6) {
            this.c(n3, elf2.ano, sFGUID, -1);
            return;
        }
        boolean bl2 = csc2.dYw;
        if (bl2) {
            this.c(4, elf2.ano, sFGUID, elf2.fqN);
            return;
        }
        elf2.eiN = csc2.dYx;
        if (elf2.fqO) {
            if (elf2.Ha == null) {
                dkh.c(5, "SFTeleportationChamberManager", "handleInventoryQueryInfoResponseMessage(): Request.SelectedCityGUID is null");
                assert (false);
                return;
            }
            SFGUID sFGUID2 = this.kjx.jxX.aiv();
            gqv gqv2 = (gqv)this.kjx.getMessageDelegator().a(18702, this.kjx.getGUID(), sFGUID2);
            gqv2.kb = elf2.Ha;
            gqv2.bu = n2;
            this.kjx.getMessageDelegator().w(gqv2);
            return;
        }
        SFGUID sFGUID3 = this.kjx.jxX.aiv();
        gqv gqv3 = (gqv)this.kjx.getMessageDelegator().a(18702, this.kjx.getGUID(), sFGUID3);
        gqv3.bu = n2;
        gqv3.hBr = true;
        this.kjx.getMessageDelegator().w(gqv3);
    }

    private void a(hms hms2) {
        int n2 = hms2.ac();
        SFGUID sFGUID = bvd.jH(n2);
        elf elf2 = (elf)this.kjy.get(sFGUID);
        if (elf2 == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleCityInformationResponseMessage(): Could not find request for " + sFGUID);
            assert (false);
            return;
        }
        int n3 = this.kjx.lB();
        if (n3 != 6) {
            this.c(n3, elf2.ano, sFGUID, -1);
            return;
        }
        if (hms2.fGE == null || hms2.fGE.length == 0 || hms2.fGF == null || hms2.fGF.length != hms2.fGE.length || hms2.fGG == null || hms2.fGG.length != hms2.fGE.length) {
            this.c(5, elf2.ano, sFGUID, -1);
            return;
        }
        for (int i2 = 0; i2 < hms2.fGE.length; ++i2) {
            if (this.kjx.jxX.getGUID().equals(hms2.fGE[i2])) continue;
            Object object = new hcs(this);
            ((hcs)object).fG = hms2.fGF[i2];
            ((hcs)object).hTH = hms2.fGG[i2];
            ((hcs)object).hTI = null;
            ((hcs)object).hTJ = -1;
            elf2.fqQ.put(hms2.fGE[i2], object);
        }
        if (elf2.fqQ.isEmpty()) {
            this.c(5, elf2.ano, sFGUID, -1);
            return;
        }
        for (Object object : elf2.fqQ.keySet()) {
            kjf kjf2 = (kjf)this.kjx.getMessageDelegator().a(18735, this.kjx.getGUID(), (SFGUID)object);
            kjf2.bu = n2;
            this.kjx.getMessageDelegator().w(kjf2);
            elf2.fqP.add(object);
        }
    }

    private void a(lfv lfv2) {
        Object object2;
        SFVector3[] sFVector3Array;
        String[] stringArray;
        int n2 = lfv2.ac();
        SFGUID sFGUID = bvd.jH(n2);
        elf elf2 = (elf)this.kjy.get(sFGUID);
        if (elf2 == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleCityExitPortalResponseMessage(): Could not find request for " + sFGUID);
            assert (false);
            return;
        }
        int n3 = this.kjx.lB();
        if (n3 != 6) {
            this.c(n3, elf2.ano, sFGUID, -1);
            return;
        }
        boolean bl2 = elf2.fqP.remove(lfv2.cC());
        assert (bl2);
        assert (elf2.fqQ.containsKey(lfv2.cC()));
        SFVector3 sFVector3 = lfv2.gZv;
        int n4 = lfv2.gZA;
        Set set = elf2.fqQ.entrySet();
        Object object3 = set.iterator();
        while (object3.hasNext()) {
            stringArray = object3.next();
            sFVector3Array = (SFVector3[])stringArray.getValue();
            object2 = (SFGUID)stringArray.getKey();
            if (!((SFGUID)object2).equals(lfv2.cC())) continue;
            if (sFVector3 == null) {
                object3.remove();
                break;
            }
            sFVector3Array.hTI = sFVector3;
            sFVector3Array.hTJ = n4;
            break;
        }
        if (!elf2.fqP.isEmpty()) {
            return;
        }
        if (elf2.fqQ.isEmpty()) {
            this.c(5, elf2.ano, sFGUID, -1);
            return;
        }
        if (elf2.fqO) {
            if (this.bhw) {
                this.c(9, elf2.ano, sFGUID, -1);
                return;
            }
            object3 = (kja)this.kjx.getMessageDelegator().a(7981, this.kjx.getGUID(), sFGUID);
            object3.jse = true;
            object3.ResourceType = lft.lds;
            object3.jW = elf2.fqN;
            object3.bu = n2;
            this.kjx.getMessageDelegator().w((SFMessageBase)object3);
            this.bhw = true;
            return;
        }
        object3 = new SFGUID[elf2.fqQ.size()];
        stringArray = new String[elf2.fqQ.size()];
        sFVector3Array = new SFVector3[elf2.fqQ.size()];
        object2 = new int[elf2.fqQ.size()];
        int n5 = 0;
        set = elf2.fqQ.entrySet();
        for (Map.Entry object4 : set) {
            SFGUID sFGUID2;
            hcs hcs2 = (hcs)object4.getValue();
            object3[n5] = sFGUID2 = (SFGUID)object4.getKey();
            stringArray[n5] = hcs2.fG;
            sFVector3Array[n5] = hcs2.hTH;
            object2[n5] = hcs2.hTJ;
            ++n5;
        }
        SFGUID sFGUID3 = new SFGUID(elf2.ano, bvd.cYE.getObjectSpaceGUID(), bvd.cYE.getObjectGUID());
        exc exc2 = (exc)this.kjx.getMessageDelegator().a(11106, this.kjx.getGUID(), sFGUID3);
        exc2.fGE = object3;
        exc2.fGF = stringArray;
        exc2.fGG = sFVector3Array;
        exc2.fGH = (int[])object2;
        exc2.jse = true;
        exc2.bu = n2;
        this.kjx.getMessageDelegator().w(exc2);
        this.kjy.remove(sFGUID);
    }

    private void a(dqg dqg2) {
        int n2 = dqg2.ac();
        SFGUID sFGUID = bvd.jH(n2);
        SFGUID sFGUID2 = bvd.dN(sFGUID);
        elf elf2 = (elf)this.kjy.get(sFGUID);
        if (elf2 != null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleSystemClientClanTeleportationPortalSelectedMessage(): Could not find request for " + sFGUID);
            assert (false);
            return;
        }
        int n3 = this.kjx.lB();
        if (n3 != 6) {
            int n4 = dqg2.cC().getNodeID();
            this.c(n3, n4, sFGUID, -1);
            return;
        }
        if (dqg2.kb == null) {
            int n5 = dqg2.cC().getNodeID();
            this.c(7, n5, sFGUID, -1);
            return;
        }
        elf2 = new elf(this, sFGUID2);
        this.kjy.put(sFGUID, elf2);
        elf2.fqO = true;
        elf2.Ha = dqg2.kb;
        gmi gmi2 = (gmi)this.kjx.getMessageDelegator().a(12811, this.kjx.getGUID(), sFGUID);
        gmi2.jse = true;
        gmi2.bu = n2;
        this.kjx.getMessageDelegator().w(gmi2);
    }

    private void b(dmz dmz2) {
        int n2 = dmz2.ac();
        SFGUID sFGUID = bvd.jH(n2);
        elf elf2 = (elf)this.kjy.get(sFGUID);
        if (elf2 == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleInventoryResourceRemoveResponseMessage(): Could not find request for " + sFGUID);
            assert (false);
            return;
        }
        this.bhw = false;
        if (!dmz2.ewz) {
            this.c(9, elf2.ano, sFGUID, -1);
            return;
        }
        hcs hcs2 = (hcs)elf2.fqQ.get(elf2.Ha);
        if (hcs2 == null) {
            dkh.c(5, "SFTeleportationChamberManager", "handleInventoryResourceRemoveResponseMessage(): Could not find CityPortalInfo for " + elf2.Ha);
            this.kjy.remove(sFGUID);
            assert (false);
            return;
        }
        this.kjx.n(this.kjx.getMessageDelegator().yx().TotalTime);
        this.kjx.T(true);
        this.kjx.U(true);
        bts bts2 = (bts)this.kjx.getMessageDelegator().a(11052, this.kjx.getGUID(), elf2.acH);
        bts2.a(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        bts2.Position = hcs2.hTI;
        this.kjx.getMessageDelegator().w(bts2);
        this.kjy.remove(sFGUID);
    }

    private void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        int n2 = lpv2.lqO;
        int n3 = lpv2.lqP;
        SFGUID sFGUID = bvd.jH(n3);
        int n4 = -1;
        elf elf2 = (elf)this.kjy.remove(sFGUID);
        if (elf2 == null) {
            assert (lpv2.lqO == 11106);
            n4 = lpv2.cpd().getNodeID();
        } else {
            n4 = elf2.ano;
        }
        assert (n4 != -1);
        switch (n2) {
            case 7964: 
            case 11052: 
            case 11106: 
            case 13886: 
            case 18702: 
            case 18735: {
                this.c(9, n4, sFGUID, -1);
                break;
            }
            case 7981: {
                this.c(9, n4, sFGUID, -1);
                this.bhw = false;
                break;
            }
        }
    }

    private void s(int n2, SFGUID sFGUID) {
        fuk fuk2 = (fuk)this.kjx.getMessageDelegator().a(7964, this.kjx.getGUID(), sFGUID);
        fuk2.ResourceTypes = new int[]{lft.lds};
        fuk2.aMt = new int[]{n2};
        fuk2.gUu = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fuk2.bu = sFGUID.getObjectSpaceGUID();
        this.kjx.getMessageDelegator().w(fuk2);
    }

    private void c(int n2, int n3, SFGUID sFGUID, int n4) {
        SFGUID sFGUID2 = new SFGUID(n3, bvd.cYE.getObjectSpaceGUID(), bvd.cYE.getObjectGUID());
        iou iou2 = (iou)this.kjx.getMessageDelegator().a(24583, this.kjx.getGUID(), sFGUID2);
        iou2.cW = n2;
        iou2.jaT = n4;
        this.kjx.getMessageDelegator().w(iou2);
        this.kjy.remove(sFGUID);
    }
}

