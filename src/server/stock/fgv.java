// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fgv
extends esw {
    private final List gcj = kvs.cgy();
    private euz gck = null;
    private SFObjectSpaceManager gcl = null;

    public void a(euz euz2) {
        this.gck = euz2;
    }

    public void a(SFObjectSpaceManager sFObjectSpaceManager) {
        this.gcl = sFObjectSpaceManager;
    }

    public void tc(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSessionManager", "endMonsterSessions() NodeID is invalid.");
            return;
        }
        for (ius ius2 : this.gcj) {
            if (ius2.HV.getNodeID() != n2) continue;
            this.gP(ius2.acH);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11016: {
                this.a((hkb)sFMessageBase);
                break;
            }
            case 11031: {
                this.a((isb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hkb hkb2) {
        if (hkb2.ino == null) {
            dkh.c(5, "SFSessionManager", "handleCreateSessionRequest() SystemOSGUID is null.");
            return;
        }
        if (hkb2.dD == null) {
            dkh.c(5, "SFSessionManager", "handleCreateSessionRequest() NotifyObjectGUID is null.");
            return;
        }
        switch (hkb2.inn) {
            case 1: {
                this.F(hkb2.ino, hkb2.dD);
                break;
            }
            case 2: {
                this.a(hkb2.ino, hkb2.cC(), hkb2.bkv, hkb2.inp);
                break;
            }
            case 3: {
                this.G(hkb2.ino, hkb2.dD);
                break;
            }
            default: {
                dkh.c(5, "SFSessionManager", "handleCreateSessionRequest() Invalid SessionType provided: " + hkb2.inn);
                assert (false);
                return;
            }
        }
    }

    private void F(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        fro fro2 = lp.hR().hT();
        guv guv2 = new guv();
        guv2.setGUID(fro2.aVQ());
        guv2.a(fro2);
        guv2.setActive(true);
        guv2.kR(true);
        this.gcl.a(guv2);
        ius ius2 = new ius();
        ius2.acH = this.MessageDelegator.bk(guv2.getGUID());
        ius2.HV = sFGUID;
        ius2.dD = sFGUID2;
        this.gcj.add(ius2);
        kls kls2 = new kls();
        kls2.setGUID(ius2.acH);
        kls2.V(ius2.HV);
        kls2.g(ius2.dD);
        kls2.setDirectoryName(null);
        kls2.bm(true);
        this.MessageDelegator.a(kls2);
        this.a(sFGUID, true, kls2.getGUID(), sFGUID2, null);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, int n2, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n2 > 0);
        assert (sFVector3 != null);
        fro fro2 = lp.hR().aO(20000000 + sFGUID2.getObjectSpaceGUID());
        guv guv2 = new guv();
        guv2.setGUID(fro2.aVQ());
        guv2.a(fro2);
        guv2.setActive(true);
        guv2.kR(true);
        this.gcl.a(guv2);
        ius ius2 = new ius();
        ius2.acH = this.MessageDelegator.bk(guv2.getGUID());
        ius2.HV = sFGUID;
        ius2.dD = sFGUID2;
        this.gcj.add(ius2);
        eri eri2 = new eri();
        eri2.setGUID(ius2.acH);
        eri2.V(ius2.HV);
        eri2.gn(ius2.dD);
        eri2.setDirectoryName(null);
        eri2.bm(true);
        eri2.fB(n2);
        eri2.L(sFVector3);
        eri2.h(new jei());
        this.MessageDelegator.a(eri2);
        this.a(sFGUID, true, eri2.getGUID(), sFGUID2, null);
    }

    public void gN(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (hip.bqA());
        aaz aaz2 = this.gck.gr(sFGUID);
        if (aaz2 == null) {
            this.a(sFGUID, false, null, null, null);
            return;
        }
        this.gcl.bs(aaz2.rA());
        jis jis2 = new jis();
        jis2.setGUID(aaz2.ry());
        jis2.bK(aaz2.rx());
        jis2.bL("");
        jis2.du(sFGUID.getNodeID());
        jis2.Fm(aaz2.br());
        jis2.cD(aaz2.getPosition());
        jis2.a(new euk(jis2));
        jis2.pw("");
        jis2.D("dunno", 1);
        jis2.V(sFGUID);
        jis2.bQD();
        this.MessageDelegator.a(jis2);
        aaz2.aE(jis2.rz());
        jis2.a((gf)null, (iyj)null);
    }

    private void G(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        fro fro2 = lp.hR().hT();
        guv guv2 = new guv();
        guv2.setGUID(fro2.aVQ());
        guv2.a(fro2);
        guv2.setActive(true);
        guv2.kR(true);
        this.gcl.a(guv2);
        ius ius2 = new ius();
        ius2.acH = this.MessageDelegator.bk(guv2.getGUID());
        ius2.HV = sFGUID;
        ius2.dD = sFGUID2;
        this.gcj.add(ius2);
        daq daq2 = new daq();
        daq2.setGUID(ius2.acH);
        daq2.V(ius2.HV);
        daq2.g(ius2.dD);
        this.MessageDelegator.a(daq2);
        this.a(sFGUID, true, daq2.getGUID(), sFGUID2, null);
    }

    private void a(isb isb2) {
        if (isb2.RV <= 0) {
            dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() UpdateType is invalid.");
            return;
        }
        if (isb2.jfo) {
            this.b(isb2);
            return;
        }
        this.c(isb2);
    }

    private void b(isb isb2) {
        SFGUID sFGUID = isb2.HV;
        if (sFGUID == null) {
            dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() Returned SystemOSGUID is null for SessionObjectGUID " + isb2.cC());
            return;
        }
        aaz aaz2 = this.gck.gr(sFGUID);
        if (aaz2 == null) {
            dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() No clientobject mapped to SystemOSGUID " + sFGUID);
            return;
        }
        switch (isb2.RV) {
            case 1: {
                if (isb2.OB == null) {
                    dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() PlayerObjectGUID is null from sessionobject " + isb2.cC() + " for client " + aaz2.kP());
                    return;
                }
                if (!isb2.jfp) {
                    dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() Update is not completed.");
                    this.a(aaz2, 1);
                    return;
                }
                SFGUID sFGUID2 = bvd.f(bvd.cXO, aaz2.kP().getNodeID(), isb2.OB.getObjectSpaceGUID());
                kmn kmn2 = (kmn)this.MessageDelegator.a(2330, this.GUID, bvd.cWb);
                kmn2.gQ = isb2.OB;
                kmn2.rH = aaz2.rx();
                kmn2.kAK = lft.JE(aaz2.br());
                kmn2.cOJ = sFGUID2;
                kmn2.gP = aaz2.cB();
                kmn2.O = aaz2.rD() != null ? aaz2.rD().ordinal() : 0;
                this.MessageDelegator.d(kmn2);
                break;
            }
            case 2: {
                aaz2.setPosition(isb2.Position);
                aaz2.setRotation(new jei());
                SFGUID sFGUID3 = bvd.f(bvd.cXO, aaz2.kP().getNodeID(), isb2.OB.getObjectSpaceGUID());
                if (aaz2.rD() != null && aaz2.rD().isGM()) {
                    for (ius ius2 : this.gcj) {
                        if (!ius2.HV.equals(sFGUID)) continue;
                        cty cty2 = (cty)this.MessageDelegator.a(11030, sFGUID, ius2.acH);
                        this.MessageDelegator.d(cty2);
                    }
                }
                dkb dkb2 = (dkb)this.MessageDelegator.a(2331, this.GUID, bvd.cWb);
                dkb2.cOJ = sFGUID3;
                this.MessageDelegator.d(dkb2);
                this.gck.gs(sFGUID);
                break;
            }
            case 3: {
                SFGUID sFGUID4 = bvd.f(bvd.cXO, aaz2.kP().getNodeID(), isb2.OB.getObjectSpaceGUID());
                bst bst2 = (bst)this.MessageDelegator.a(2345, this.GUID, bvd.cWb);
                bst2.gQ = isb2.OB;
                bst2.cOH = aaz2.rx();
                bst2.cOI = isb2.cV;
                bst2.cOJ = sFGUID4;
                bst2.gP = aaz2.cB();
                this.MessageDelegator.d(bst2);
                aaz2 = this.gck.gr(sFGUID);
                aaz2.br(isb2.cV);
                break;
            }
            default: {
                dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() Invalid UpdateType provided from " + isb2.cC() + ": " + isb2.RV);
                return;
            }
        }
    }

    private void c(isb isb2) {
        switch (isb2.RV) {
            case 1: {
                if (isb2.HV != null) break;
                dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() SystemOSGUID is null.");
                return;
            }
            case 2: {
                this.gO(isb2.cC());
                break;
            }
            default: {
                dkh.c(5, "SFSessionManager", "handleSessionUpdateMessage() Invalid UpdateType provided from " + isb2.cC() + ": " + isb2.RV);
                return;
            }
        }
    }

    private void gO(SFGUID sFGUID) {
        assert (sFGUID != null);
        Iterator iterator = this.gcj.iterator();
        while (iterator.hasNext()) {
            ius ius2 = (ius)iterator.next();
            if (!ius2.acH.equals(sFGUID)) continue;
            iterator.remove();
        }
    }

    private void a(aaz aaz2, int n2) {
        cyr cyr2 = this.gck.rD(aaz2.kP().getNodeID());
        if (cyr2 == null) {
            dkh.c(5, "SFSessionManager", "sendErrorClientAccountMessage() AccountInfo is null for systemOSGUID=" + aaz2.kP());
            return;
        }
        gvm gvm2 = (gvm)this.MessageDelegator.a(5890, this.GUID, bvd.cWg);
        gvm2.xH(n2);
        gvm2.L(cyr2.gP);
        gvm2.gW(cyr2.M);
        gvm2.br(cyr2.gS);
        this.MessageDelegator.w(gvm2);
        gvm2 = (gvm)this.MessageDelegator.a(5890, this.GUID, aaz2.kP());
        gvm2.xH(n2);
        gvm2.L(cyr2.gP);
        gvm2.gW(cyr2.M);
        gvm2.br(cyr2.gS);
        this.MessageDelegator.w(gvm2);
    }

    private void a(SFGUID sFGUID, boolean bl2, SFGUID sFGUID2, SFGUID sFGUID3, String string) {
        assert (sFGUID != null);
        fwh fwh2 = (fwh)this.MessageDelegator.a(11017, this.GUID, sFGUID);
        fwh2.aEY = bl2;
        fwh2.acH = sFGUID2;
        fwh2.dD = sFGUID3;
        fwh2.cV = string;
        this.MessageDelegator.y(fwh2);
    }

    private void gP(SFGUID sFGUID) {
        assert (sFGUID != null);
        cty cty2 = (cty)this.MessageDelegator.a(11030, this.GUID, sFGUID);
        this.MessageDelegator.w(cty2);
    }
}

