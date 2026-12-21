// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ajq
extends cgf {
    private final List efe = ner.rzj();
    private ahz eff = null;
    private SFObjectSpaceManager aic = null;

    public void aaa(ahz ahz2) {
        this.eff = ahz2;
    }

    public void aab(SFObjectSpaceManager sFObjectSpaceManager) {
        this.aic = sFObjectSpaceManager;
    }

    public void ahl(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSessionManager", "endMonsterSessions() NodeID is invalid.");
            return;
        }
        for (aig aig2 : this.efe) {
            if (aig2.del.getNodeID() != n) continue;
            this.ael(aig2.dgi);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11016: {
                this.aaa((gxb)sFMessageBase);
                break;
            }
            case 11031: {
                this.aaa((gys)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gxb gxb2) {
        if (gxb2.akas == null) {
            nhv.aav(5, "SFSessionManager", "handleCreateSessionRequest() SystemOSGUID is null.");
            return;
        }
        if (gxb2.dny == null) {
            nhv.aav(5, "SFSessionManager", "handleCreateSessionRequest() NotifyObjectGUID is null.");
            return;
        }
        switch (gxb2.akar) {
            case 1: {
                this.aac(gxb2.akas, gxb2.dny);
                break;
            }
            case 2: {
                this.aaa(gxb2.akas, gxb2.aej(), gxb2.ahvf, gxb2.akat);
                break;
            }
            case 3: {
                this.aad(gxb2.akas, gxb2.dny);
                break;
            }
            default: {
                nhv.aav(5, "SFSessionManager", "handleCreateSessionRequest() Invalid SessionType provided: " + gxb2.akar);
                assert (false);
                return;
            }
        }
    }

    private void aac(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        qbu.bpf(sFGUID);
        nga nga2 = ngb.sbn().sbp();
        dxg dxg2 = new dxg();
        dxg2.setGUID(nga2.sbi());
        dxg2.aaa(nga2);
        dxg2.setActive(true);
        dxg2.auv(true);
        this.aic.aac(dxg2);
        aig aig2 = new aig();
        aig2.dgi = this.MessageDelegator.azx(dxg2.getGUID());
        aig2.del = sFGUID;
        aig2.dny = sFGUID2;
        this.efe.add(aig2);
        ajt ajt2 = new ajt();
        ajt2.setGUID(aig2.dgi);
        ajt2.acs(aig2.del);
        ajt2.aen(aig2.dny);
        ajt2.adh(null);
        ajt2.adq(true);
        this.MessageDelegator.aaa(ajt2);
        this.aaa(sFGUID, true, ajt2.getGUID(), sFGUID2, null);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n > 0);
        assert (sFVector3 != null);
        nga nga2 = ngb.sbn().dwy(20000000 + sFGUID2.getObjectSpaceGUID());
        dxg dxg2 = new dxg();
        dxg2.setGUID(nga2.sbi());
        dxg2.aaa(nga2);
        dxg2.setActive(true);
        dxg2.auv(true);
        this.aic.aac(dxg2);
        aig aig2 = new aig();
        aig2.dgi = this.MessageDelegator.azx(dxg2.getGUID());
        aig2.del = sFGUID;
        aig2.dny = sFGUID2;
        this.efe.add(aig2);
        aju aju2 = new aju();
        aju2.setGUID(aig2.dgi);
        aju2.acs(aig2.del);
        aju2.aeo(aig2.dny);
        aju2.adh(null);
        aju2.adq(true);
        aju2.ahm(n);
        aju2.aax(sFVector3);
        aju2.aaa(new nir());
        this.MessageDelegator.aaa(aju2);
        this.aaa(sFGUID, true, aju2.getGUID(), sFGUID2, null);
    }

    public void aej(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (SFDarkfallConfig.sah());
        ahb ahb2 = this.eff.adf(sFGUID);
        if (ahb2 == null) {
            this.aaa(sFGUID, false, null, null, null);
            return;
        }
        this.aic.aaa(ahb2.asl());
        aiq aiq2 = new aiq();
        aiq2.setGUID(ahb2.ari());
        aiq2.acw(ahb2.asj());
        aiq2.acx("");
        aiq2.agk(sFGUID.getNodeID());
        aiq2.agj(ahb2.getResourceType());
        aiq2.aaw(ahb2.getPosition());
        aiq2.aaa(new aqv(aiq2));
        aiq2.adb("");
        aiq2.aaa("dunno", 1);
        aiq2.acs(sFGUID);
        aiq2.avl();
        this.MessageDelegator.aaa(aiq2);
        ahb2.acu(aiq2.ask());
        aiq2.aaa((mbe)null, (mcj)null);
    }

    private void aad(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        nga nga2 = ngb.sbn().sbp();
        dxg dxg2 = new dxg();
        dxg2.setGUID(nga2.sbi());
        dxg2.aaa(nga2);
        dxg2.setActive(true);
        dxg2.auv(true);
        this.aic.aac(dxg2);
        aig aig2 = new aig();
        aig2.dgi = this.MessageDelegator.azx(dxg2.getGUID());
        aig2.del = sFGUID;
        aig2.dny = sFGUID2;
        this.efe.add(aig2);
        ajv ajv2 = new ajv();
        ajv2.setGUID(aig2.dgi);
        ajv2.acs(aig2.del);
        ajv2.aen(aig2.dny);
        this.MessageDelegator.aaa(ajv2);
        this.aaa(sFGUID, true, ajv2.getGUID(), sFGUID2, null);
    }

    private void aaa(gys gys2) {
        if (gys2.afnn <= 0) {
            nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() UpdateType is invalid.");
            return;
        }
        if (gys2.akdc) {
            this.aab(gys2);
            return;
        }
        this.aac(gys2);
    }

    private void aab(gys gys2) {
        SFGUID sFGUID = gys2.del;
        if (sFGUID == null) {
            nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() Returned SystemOSGUID is null for SessionObjectGUID " + String.valueOf(gys2.aej()));
            return;
        }
        ahb ahb2 = this.eff.adf(sFGUID);
        if (ahb2 == null) {
            nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() No clientobject mapped to SystemOSGUID " + String.valueOf(sFGUID));
            return;
        }
        switch (gys2.afnn) {
            case 1: {
                if (gys2.eiy == null) {
                    nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() PlayerObjectGUID is null from sessionobject " + String.valueOf(gys2.aej()) + " for client " + String.valueOf(ahb2.asi()));
                    return;
                }
                if (!gys2.akdd) {
                    nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() Update is not completed.");
                    this.aaa(ahb2, 1);
                    return;
                }
                SFGUID sFGUID2 = net.aal(net.bpdb, ahb2.asi().getNodeID(), gys2.eiy.getObjectSpaceGUID());
                euv euv2 = (euv)this.MessageDelegator.aap(2330, this.GUID, net.bozb);
                euv2.aom = gys2.eiy;
                euv2.aai = ahb2.asj();
                euv2.agbz = SFResourceConstants.bso(ahb2.getResourceType());
                euv2.dem = sFGUID2;
                euv2.aol = ahb2.aei();
                euv2.fne = ahb2.asc() != null ? ahb2.asc().ordinal() : 0;
                this.MessageDelegator.abc(euv2);
                break;
            }
            case 2: {
                ahb2.setPosition(gys2.Position);
                ahb2.setRotation(new nir());
                SFGUID sFGUID3 = net.aal(net.bpdb, ahb2.asi().getNodeID(), gys2.eiy.getObjectSpaceGUID());
                if (ahb2.asc() != null && ahb2.asc().isGM()) {
                    for (aig aig2 : this.efe) {
                        if (!aig2.del.equals(sFGUID)) continue;
                        gyr gyr2 = (gyr)this.MessageDelegator.aap(11030, sFGUID, aig2.dgi);
                        this.MessageDelegator.abc(gyr2);
                    }
                }
                euw euw2 = (euw)this.MessageDelegator.aap(2331, this.GUID, net.bozb);
                euw2.dem = sFGUID3;
                this.MessageDelegator.abc(euw2);
                this.eff.adg(sFGUID);
                break;
            }
            case 3: {
                SFGUID sFGUID4 = net.aal(net.bpdb, ahb2.asi().getNodeID(), gys2.eiy.getObjectSpaceGUID());
                evd evd2 = (evd)this.MessageDelegator.aap(2345, this.GUID, net.bozb);
                evd2.aom = gys2.eiy;
                evd2.agdj = ahb2.asj();
                evd2.agdk = gys2.dqb;
                evd2.dem = sFGUID4;
                evd2.aol = ahb2.aei();
                this.MessageDelegator.abc(evd2);
                ahb2 = this.eff.adf(sFGUID);
                ahb2.acp(gys2.dqb);
                break;
            }
            default: {
                nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() Invalid UpdateType provided from " + String.valueOf(gys2.aej()) + ": " + gys2.afnn);
                return;
            }
        }
    }

    private void aac(gys gys2) {
        switch (gys2.afnn) {
            case 1: {
                if (gys2.del != null) break;
                nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() SystemOSGUID is null.");
                return;
            }
            case 2: {
                this.aek(gys2.aej());
                break;
            }
            default: {
                nhv.aav(5, "SFSessionManager", "handleSessionUpdateMessage() Invalid UpdateType provided from " + String.valueOf(gys2.aej()) + ": " + gys2.afnn);
                return;
            }
        }
    }

    private void aek(SFGUID sFGUID) {
        assert (sFGUID != null);
        Iterator iterator = this.efe.iterator();
        while (iterator.hasNext()) {
            aig aig2 = (aig)iterator.next();
            if (!aig2.dgi.equals(sFGUID)) continue;
            iterator.remove();
        }
    }

    private void aaa(ahb ahb2, int n) {
        agw agw2 = this.eff.afw(ahb2.asi().getNodeID());
        if (agw2 == null) {
            nhv.aav(5, "SFSessionManager", "sendErrorClientAccountMessage() AccountInfo is null for systemOSGUID=" + String.valueOf(ahb2.asi()));
            return;
        }
        flv flv2 = (flv)this.MessageDelegator.aap(5890, this.GUID, net.bozg);
        flv2.cod(n);
        flv2.abk(agw2.aol);
        flv2.aiv(agw2.dfe);
        flv2.acp(agw2.aoo);
        this.MessageDelegator.abd(flv2);
        flv2 = (flv)this.MessageDelegator.aap(5890, this.GUID, ahb2.asi());
        flv2.cod(n);
        flv2.abk(agw2.aol);
        flv2.aiv(agw2.dfe);
        flv2.acp(agw2.aoo);
        this.MessageDelegator.abd(flv2);
    }

    private void aaa(SFGUID sFGUID, boolean bl, SFGUID sFGUID2, SFGUID sFGUID3, String string) {
        assert (sFGUID != null);
        gxc gxc2 = (gxc)this.MessageDelegator.aap(11017, this.GUID, sFGUID);
        gxc2.airk = bl;
        gxc2.dgi = sFGUID2;
        gxc2.dny = sFGUID3;
        gxc2.dqb = string;
        this.MessageDelegator.abg(gxc2);
    }

    private void ael(SFGUID sFGUID) {
        assert (sFGUID != null);
        gyr gyr2 = (gyr)this.MessageDelegator.aap(11030, this.GUID, sFGUID);
        this.MessageDelegator.abd(gyr2);
    }
}

