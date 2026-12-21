// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class abq
extends lfl {
    private final cgv aeh;

    public abq(cgv cgv2) {
        super(cgv2);
        this.aeh = cgv2;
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
        if (!kcj2.IW.equals(bvd.cVR) && !kcj2.IW.equals(this.aeh.getGUID())) {
            this.a(kcj2.IW, kcj2);
        }
    }

    private void a(kpu kpu2) {
        if (kpu2.kGu == null) {
            dkh.c(5, "SFEventManagerMonster", "handleEventOccuredMessage() Event is null.");
            return;
        }
        if (kpu2.Position == null) {
            dkh.c(5, "SFEventManagerMonster", "handleEventOccuredMessage() Position is null.");
            return;
        }
    }

    @Override
    protected void a(SFGUID sFGUID, kcj kcj2) {
        assert (sFGUID != null);
        assert (kcj2 != null);
        kpu kpu2 = (kpu)this.MessageDelegator.a(12548, this.aeh.getGUID(), sFGUID);
        kpu2.kGu = kcj2;
        kpu2.Position = this.aeh.bu() != null ? this.aeh.bu().getPosition() : new SFVector3(igs.iRz);
        this.MessageDelegator.w(kpu2);
    }

    @Override
    protected void a(kcj kcj2, boolean bl2) {
        assert (kcj2 != null);
        super.a(kcj2, bl2);
        this.f(kcj2);
        eu[] euArray = (eu[])hsj.bwb().get(kcj2.Type);
        if (euArray != null) {
            this.a(euArray);
        }
    }

    private void a(eu[] euArray) {
        assert (euArray != null);
        int n2 = euArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!hsj.bvJ().isDescendant(this.aeh.br(), euArray[i2].ResourceType)) continue;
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
        if (this.aeh.bu() == null) {
            dkh.c(5, "SFEventManagerMonster", "sendSpecialEffectStartMessage() MeshObject is null.");
            dkh.c(5, "SFEventManagerMonster", "sendSpecialEffectStartMessage() Unable to start specialeffect '" + lut.N(n2) + "'");
            return;
        }
        SFGUID sFGUID = bvd.cZc;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.TargetObjectGUID = this.aeh.bu().getGUID();
        gmp2.TargetPosition = this.aeh.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }
}

