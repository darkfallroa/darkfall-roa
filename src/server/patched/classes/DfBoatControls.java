// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfBoatControls {
    static boolean prepareCannonUse(beo beo2, jis jis2, cgs cgs2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || jis2 == null || jis2.bQR() != beo2 || cgs2.cC() == null || !DfOwnership.owns(cgs2.cC().getNodeID(), DfOwnership.clientNodeOf(jis2)) || cgs2.TargetObjectGUID == null || beo2.getMessageDelegator() == null) {
            return false;
        }
        SFGUID sFGUID = cgs2.TargetObjectGUID;
        int n = cgs2.cC().getNodeID();
        int n2 = beo2.getGUID().getNodeID();
        if (sFGUID.getNodeID() != n && sFGUID.getNodeID() != n2) {
            return false;
        }
        exv exv2 = beo2.getMessageDelegator();
        kof kof2 = exv2.br(new SFGUID(n2, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()));
        if (!(kof2 instanceof mp) || ((mp)kof2).bR() == null) {
            return false;
        }
        kof kof3 = exv2.br(((mp)kof2).bR());
        boolean bl = DfBoatControls.normalizeCannonUse(DfInteractGuard.pos(beo2), kof2, kof3, cgs2);
        if (bl) {
            DfInteractGuard.log("ship: validated control use position for " + kof2.getGUID());
        }
        return bl;
    }

    static boolean normalizeCannonUse(SFVector3 sFVector3, kof kof2, kof kof3, cgs cgs2) {
        SFVector3 sFVector32 = DfBoatControls.controlPosition(kof2, kof3);
        if (sFVector3 == null || sFVector32 == null) {
            return false;
        }
        if (!DfBoatControls.withinCannonReach(sFVector3, sFVector32)) {
            return false;
        }
        if ((cgs2.ConfigType & 0x20) != 0) {
            cgs2.Position = new SFVector3(sFVector3.x, sFVector3.y + 1.6f, sFVector3.z);
        }
        return true;
    }

    static SFVector3 controlPosition(kof kof2, kof kof3) {
        if (!(kof2 instanceof mp && kof3 instanceof feg && kof2 != kof3 && kof3.getGUID() != null && kof3.getGUID().equals((Object)((mp)kof2).bR()))) {
            return null;
        }
        mp mp2 = (mp)kof2;
        if (!(mp2 instanceof guh) && !(mp2.jb() instanceof feg)) {
            return null;
        }
        if (!(mp2 instanceof guh) && mp2.br() != lft.ldb) {
            return null;
        }
        bdf bdf2 = ((feg)kof3).bu();
        if (bdf2 == null || bdf2.getPosition() == null || bdf2.getRotation() == null || mp2.iV() == null) {
            return null;
        }
        SFVector3 sFVector3 = bdf2.getRotation().cx(new SFVector3(mp2.iV()));
        sFVector3.add(bdf2.getPosition());
        return sFVector3;
    }

    public static void adjustUseTarget(kcn kcn2, djh djh2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || djh2.bu != kcn2.hQ || kcn2.HM == null || kcn2.loN == null) {
            return;
        }
        drx drx2 = kcn2.HM.bWI();
        if (!(drx2 instanceof beo) || drx2.getMessageDelegator() == null || kcn2.loN.TargetObjectGUID == null) {
            return;
        }
        SFGUID sFGUID = kcn2.loN.TargetObjectGUID;
        exv exv2 = drx2.getMessageDelegator();
        kof kof2 = exv2.br(new SFGUID(drx2.getGUID().getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()));
        if (!(kof2 instanceof mp) || ((mp)kof2).bR() == null) {
            return;
        }
        SFVector3 sFVector3 = DfBoatControls.controlPosition(kof2, exv2.br(((mp)kof2).bR()));
        if (sFVector3 != null) {
            djh2.Position = sFVector3;
        }
    }

    static void rejectUse(beo beo2, jis jis2, cgs cgs2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || jis2 == null || jis2.bQR() != beo2 || cgs2.hQ <= 0 || cgs2.cC() == null || !DfOwnership.owns(cgs2.cC().getNodeID(), DfOwnership.clientNodeOf(jis2))) {
            return;
        }
        DfBoatControls.finishUse(beo2, cgs2);
    }

    static void finishUse(beo beo2, cgs cgs2) {
        loa loa2;
        hdb hdb2 = beo2.atU();
        loa loa3 = loa2 = hdb2 == null ? null : hdb2.Go(cgs2.SkillType);
        if (loa2 == null || loa2.getGUID() == null || hdb2.boz() == null) {
            return;
        }
        exv exv2 = beo2.getMessageDelegator();
        aow aow2 = (aow)exv2.a(4618, loa2.getGUID(), hdb2.boz());
        aow2.SkillType = cgs2.SkillType;
        aow2.hQ = cgs2.hQ;
        aow2.aNl = true;
        aow2.aNm = true;
        exv2.w((SFMessageBase)aow2);
    }

    static boolean withinCannonReach(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null || sFVector32 == null) {
            return false;
        }
        float f = DfInteractGuard.dist(sFVector3, sFVector32);
        return !Float.isNaN(f) && f <= 6.0f;
    }

    static boolean release(beo beo2, jis jis2, cgs cgs2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || jis2 == null || jis2.bQR() != beo2 || cgs2.hQ <= 0 || cgs2.cC() == null || cgs2.TargetObjectGUID == null || (cgs2.ConfigType & 4) == 0 || !(beo2.eQ() instanceof bkw)) {
            return false;
        }
        bkw bkw2 = (bkw)beo2.eQ();
        SFGUID sFGUID = bkw2.QC();
        if (!bkw2.QJ() || sFGUID == null || !DfBoatControls.matchesHelm(sFGUID, cgs2.TargetObjectGUID, cgs2.cC().getNodeID(), DfOwnership.clientNodeOf(jis2))) {
            return false;
        }
        if (jej.gcl == null) {
            return false;
        }
        kof kof2 = jej.gcl.br(sFGUID);
        if (!(kof2 instanceof feg) || !beo2.getGUID().equals((Object)((feg)kof2).iG())) {
            return false;
        }
        DfBoatControls.sendRelease(beo2, jis2, cgs2, sFGUID, (feg)kof2);
        return true;
    }

    static boolean matchesHelm(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2) {
        return DfOwnership.owns(n, n2) && (sFGUID2.getNodeID() == sFGUID.getNodeID() || sFGUID2.getNodeID() == n) && sFGUID2.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID() && sFGUID2.getObjectGUID() == sFGUID.getObjectGUID();
    }

    static void sendRelease(beo beo2, jis jis2, cgs cgs2, SFGUID sFGUID, feg feg2) {
        exv exv2 = beo2.getMessageDelegator();
        zm zm2 = (zm)exv2.a(16900, beo2.getGUID(), jis2.getGUID());
        zm2.fw = 1;
        zm2.fv = sFGUID;
        zm2.cBi = feg2.br();
        exv2.w((SFMessageBase)zm2);
        DfBoatControls.finishUse(beo2, cgs2);
        DfInteractGuard.log("ship: occupied helm release queued for " + sFGUID);
    }

    public static boolean movingUse(boolean bl, jds jds2) {
        if (!bl || !"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return bl;
        }
        drx drx2 = jds2.ezX.aty().bWI();
        return !(drx2 instanceof beo) || !(((beo)((Object)drx2)).eQ() instanceof bkw) || !((bkw)((beo)((Object)drx2)).eQ()).QJ();
    }

    public static void stopped(feg feg2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || feg2.bu() == null) {
            return;
        }
        mq mq2 = new mq(dgt.ab((double)feg2.getMessageDelegator().yx().TotalTime), new SFVector3(feg2.bu().getPosition()), feg2.bu().getRotation(), true);
        feg2.a(feg2.cp(), mq2);
    }

    private DfBoatControls() {
    }
}

