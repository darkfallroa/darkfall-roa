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
        super((drx)cgv2);
        this.aeh = cgv2;
    }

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

    protected void a(kcj kcj2) {
        assert (kcj2 != null);
        super.a(kcj2);
        if (!kcj2.IW.equals((Object)bvd.cVR) && !kcj2.IW.equals((Object)this.aeh.getGUID())) {
            this.a(kcj2.IW, kcj2);
        }
    }

    private void a(kpu kpu2) {
        if (kpu2.kGu == null) {
            dkh.c((int)5, (String)"SFEventManagerMonster", (String)"handleEventOccuredMessage() Event is null.");
            return;
        }
        if (kpu2.Position == null) {
            dkh.c((int)5, (String)"SFEventManagerMonster", (String)"handleEventOccuredMessage() Position is null.");
            return;
        }
    }

    protected void a(SFGUID sFGUID, kcj kcj2) {
        assert (sFGUID != null);
        assert (kcj2 != null);
        kpu kpu2 = (kpu)this.MessageDelegator.a(12548, this.aeh.getGUID(), sFGUID);
        kpu2.kGu = DfMasteryAbilities.aiThreat(kcj2, sFGUID);
        kpu2.Position = this.aeh.bu() != null ? this.aeh.bu().getPosition() : new SFVector3(igs.iRz);
        this.MessageDelegator.w((SFMessageBase)kpu2);
    }

    protected void a(kcj kcj2, boolean bl) {
        assert (kcj2 != null);
        super.a(kcj2, bl);
        this.f(kcj2);
        eu[] euArray = (eu[])hsj.bwb().get(kcj2.Type);
        if (euArray != null) {
            this.a(euArray);
        }
    }

    private void a(eu[] euArray) {
        assert (euArray != null);
        int n = euArray.length;
        for (int i = 0; i < n; ++i) {
            if (!hsj.bvJ().isDescendant(this.aeh.br(), euArray[i].ResourceType)) continue;
            assert (euArray[i].hW != null);
            int[] nArray = euArray[i].hW;
            int n2 = nArray.length;
            for (int j = 0; j < n2; ++j) {
                this.cT(nArray[j]);
            }
        }
    }

    private void cT(int n) {
        assert (n > 0);
        if (this.aeh.bu() == null) {
            dkh.c((int)5, (String)"SFEventManagerMonster", (String)"sendSpecialEffectStartMessage() MeshObject is null.");
            dkh.c((int)5, (String)"SFEventManagerMonster", (String)("sendSpecialEffectStartMessage() Unable to start specialeffect '" + lut.N((int)n) + "'"));
            return;
        }
        SFGUID sFGUID = bvd.cZc;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n;
        gmp2.TargetObjectGUID = this.aeh.bu().getGUID();
        gmp2.TargetPosition = this.aeh.bu().getPosition();
        this.MessageDelegator.w((SFMessageBase)gmp2);
    }
}

