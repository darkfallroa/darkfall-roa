// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hlh
extends gsz {
    private final bdp ekS;

    public hlh(bdp bdp2) {
        super(bdp2);
        this.ekS = bdp2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12548: {
                this.a((kpu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(kcj kcj2) {
        assert (kcj2 != null);
        super.a(kcj2);
        if (!kcj2.IW.equals(bvd.cVR) && !kcj2.IW.equals(this.ekS.getGUID())) {
            this.a(kcj2.IW, kcj2);
        }
    }

    private void a(kpu kpu2) {
        if (kpu2.kGu == null) {
            dkh.c(5, "SFEventManagerWildlife", "handleEventOccuredMessage() Event is null.");
            return;
        }
        if (kpu2.Position == null) {
            dkh.c(5, "SFEventManagerWildlife", "handleEventOccuredMessage() Position is null.");
            return;
        }
    }

    @Override
    protected void a(SFGUID sFGUID, kcj kcj2) {
        assert (sFGUID != null);
        assert (kcj2 != null);
        kpu kpu2 = (kpu)this.MessageDelegator.a(12548, this.ekS.getGUID(), sFGUID);
        kpu2.kGu = kcj2;
        kpu2.Position = this.ekS.bu() != null ? this.ekS.bu().getPosition() : new SFVector3(igs.iRz);
        this.MessageDelegator.w(kpu2);
    }

    public void c(int n2, SFGUID sFGUID, int n3) {
        this.a(n2, sFGUID, n3, true);
    }

    public void a(int n2, SFGUID sFGUID, int n3, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFEventManagerWildlife", "notifyEventOccured() EventType is invalid.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFEventManagerWildlife", "notifyEventOccured() CauseObjectGUID is null.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFEventManagerWildlife", "notifyEventOccured() CauseResourceType is invalid.");
            return;
        }
        kcj kcj2 = new kcj();
        kcj2.Type = n2;
        kcj2.kjk = this.MessageDelegator.yx().TotalTime;
        kcj2.IW = sFGUID;
        kcj2.TargetObjectGUID = this.ekS.getGUID();
        kcj2.NG = n3;
        kcj2.TargetResourceType = this.ekS.br();
        this.a(kcj2, bl2);
    }

    @Override
    protected void a(kcj kcj2, boolean bl2) {
        assert (kcj2 != null);
        super.a(kcj2, bl2);
        eu[] euArray = (eu[])hsj.bwb().get(kcj2.Type);
        if (euArray != null) {
            this.a(euArray);
        }
    }

    private void a(eu[] euArray) {
        assert (euArray != null);
        int n2 = euArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!hsj.bvJ().isDescendant(this.ekS.br(), euArray[i2].ResourceType)) continue;
            assert (euArray[i2].hW != null);
            int[] nArray = euArray[i2].hW;
            int n3 = nArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                this.cT(nArray[i3]);
            }
        }
    }

    private void cT(int n2) {
        assert (n2 > 0);
        if (this.ekS.bu() == null) {
            dkh.c(5, "SFEventManagerWildlife", "sendSpecialEffectStartMessage() MeshObject is null.");
            dkh.c(5, "SFEventManagerWildlife", "sendSpecialEffectStartMessage() Unable to start specialeffect '" + lut.N(n2) + "'");
            return;
        }
        SFGUID sFGUID = bvd.cZc;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.TargetObjectGUID = this.ekS.bu().getGUID();
        gmp2.TargetPosition = this.ekS.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }
}

