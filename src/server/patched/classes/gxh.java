// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.services.RayImpactVisuals;
import java.util.List;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gxh {
    private final kcf HM;
    private final exv MessageDelegator;
    private final SFGUID hMh;
    private final boolean hMi;
    private List hMj = kvs.Il((int)5);
    private static dux Xl = hsj.bvK();

    public gxh(kcf kcf2) {
        this.HM = kcf2;
        this.MessageDelegator = this.HM.bWI().getMessageDelegator();
        this.hMh = this.HM.bWI().isServerObject() ? bvd.cZc : bvd.cZb;
        this.hMi = !hip.bqy();
    }

    public void a(int n, epi epi2, oe oe2, loa loa2) {
        if (n <= 0) {
            return;
        }
        if (epi2 == null) {
            return;
        }
        if (!this.hMi) {
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = oe2 == null ? this.a(n, epi2) : this.a(epi2, oe2, loa2);
        if (sFGUID == null) {
            return;
        }
        bnm bnm2 = new bnm();
        bnm2.SkillType = n;
        bnm2.SpecialEffectType = epi2.getSpecialEffectType();
        bnm2.kl = sFGUID;
        this.hMj.add(bnm2);
    }

    public void xY(int n) {
        if (n <= 0) {
            return;
        }
        if (!this.hMi) {
            return;
        }
        if (this.hMj.isEmpty()) {
            return;
        }
        int n2 = this.hMj.size();
        for (int i = 0; i < n2; ++i) {
            bnm bnm2 = (bnm)this.hMj.get(i);
            this.ir(bnm2.kl);
        }
        this.hMj.clear();
    }

    public SFGUID a(int n, epi epi2) {
        Object object;
        SFGUID sFGUID;
        if (n <= 0) {
            return null;
        }
        if (epi2 == null) {
            return null;
        }
        if (!this.hMi) {
            return bvd.cVR;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.HM.bWI().getGUID(), this.hMh);
        gmp2.SpecialEffectType = epi2.getSpecialEffectType();
        gmp2.StartTime = epi2.aFw();
        gmp2.hsU = true;
        gmp2.kl = sFGUID = this.MessageDelegator.bk(this.hMh);
        if (epi2.alX() != SFSkillConstants.TargetObjectTypes.TARGETOBJECT_NONE) {
            SFGUID sFGUID2 = this.HM.c(epi2.alX());
            if (sFGUID2 == null) {
                return null;
            }
            gmp2.TargetObjectGUID = sFGUID2;
            gmp2.TargetPosition = object = this.a(n, epi2.alX());
        }
        int n2 = 0;
        if (epi2.aFz()) {
            n2 |= 1;
            gmp2.SourceObjectGUID = this.HM.b(SFSkillConstants.TargetObjectTypes.TARGETOBJECT_MESH_POSITION);
            if (gmp2.SourceObjectGUID == null) {
                // empty if block
            }
        }
        if (epi2.aFA()) {
            n2 |= 2;
            gmp2.SourcePosition = this.HM.Gz(n);
            if (gmp2.SourcePosition == null) {
                // empty if block
            }
        }
        if (epi2.aFB()) {
            n2 |= 4;
            gmp2.SourceRotation = this.HM.zY(n);
            if (gmp2.SourceRotation == null) {
                gmp2.SourceRotation = new jei();
            }
        }
        if (epi2.aFC()) {
            double d = this.HM.a(n, epi2.alW());
            if (!(d <= 0.0) || d != -2.0) {
                // empty if block
            }
            n2 |= 8;
            gmp2.Duration = d;
        }
        if (epi2.aFD()) {
            object = this.HM.Go(n);
            if (object == null) {
                return null;
            }
            n2 |= 0x10;
            gmp2.Power = object.cdw() / 100.0f;
            gmp2.PowerRadius = 0.0f;
            if (gmp2.Power <= 0.0f || gmp2.Power > 1.0f || gmp2.PowerRadius < 0.0f || gmp2.PowerRadius > 30.0f) {
                // empty if block
            }
        }
        gmp2.hsW = n2;
        boolean bl = false;
        switch (yy.kh[epi2.alW().ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                bl = false;
                break;
            }
            case 4: 
            case 5: {
                if (!this.HM.isServerObject() || this.HM.bWI().KL()) break;
                bl = true;
                break;
            }
            default: {
                if (!this.HM.isServerObject() || this.HM.bWI().KL()) break;
                bl = true;
            }
        }
        if (bl) {
            gmp2.IgnoreSubscriberGUID = this.HM.bWI().yg().kP();
        }
        this.MessageDelegator.w((SFMessageBase)gmp2);
        return sFGUID;
    }

    public SFGUID a(epi epi2, oe oe2, loa loa2) {
        if (epi2 == null) {
            return null;
        }
        if (oe2 == null) {
            return null;
        }
        if (!this.hMi) {
            return bvd.cVR;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.HM.bWI().getGUID(), this.hMh);
        gmp2.setSpecialEffectType(epi2.getSpecialEffectType());
        gmp2.setTargetPosition(RayImpactVisuals.effectPoint(oe2.TargetPosition, oe2.IU));
        gmp2.setStartTime(epi2.aFw());
        gmp2.kt(true);
        SFGUID sFGUID = this.MessageDelegator.bk(this.hMh);
        gmp2.fL(sFGUID);
        int n = 0;
        if (epi2.alX() != SFSkillConstants.TargetObjectTypes.TARGETOBJECT_NONE) {
            gmp2.setTargetObjectGUID(oe2.IU);
            assert (gmp2.getTargetObjectGUID() != null);
            if (oe2.TargetObjectGUID.equals((Object)bvd.cZl)) {
                n |= 0x20;
            }
        }
        if (epi2.aFz()) {
            n |= 1;
            gmp2.SourceObjectGUID = this.HM.b(SFSkillConstants.TargetObjectTypes.TARGETOBJECT_MESH_POSITION);
            if (gmp2.SourceObjectGUID == null) {
                // empty if block
            }
        }
        if (epi2.aFA()) {
            n |= 2;
            gmp2.SourcePosition = oe2.SourcePosition != null ? oe2.SourcePosition : this.HM.Gz(loa2.gQ());
            if (gmp2.SourcePosition == null) {
                // empty if block
            }
        }
        if (epi2.aFB()) {
            n |= 4;
            gmp2.SourceRotation = ((hdb)this.HM).C(oe2.IY, true);
            if (gmp2.SourceRotation == null) {
                // empty if block
            }
        }
        if (epi2.aFC()) {
            double d = 0.0;
            d = epi2.alW() == SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING ? ((double)oe2.Duration > 0.0 ? (double)oe2.Duration : this.HM.a(oe2.IY, epi2.alW())) : this.HM.a(oe2.IY, epi2.alW());
            if (d <= 0.0) {
                return null;
            }
            n |= 8;
            gmp2.Duration = d;
        }
        if (epi2.aFD()) {
            n |= 0x10;
            gmp2.Power = oe2.Power / 100.0f;
            gmp2.PowerRadius = loa2.er(oe2.Power);
            if (gmp2.Power <= 0.0f || gmp2.Power > 1.0f || gmp2.PowerRadius < 0.0f || gmp2.PowerRadius > 30.0f) {
                // empty if block
            }
        }
        gmp2.hsW = n;
        this.MessageDelegator.w((SFMessageBase)gmp2);
        return sFGUID;
    }

    public void ir(SFGUID sFGUID) {
        if (!this.hMi) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        this.is(sFGUID);
    }

    private SFVector3 a(int n, SFSkillConstants.TargetObjectTypes targetObjectTypes) {
        assert (n > 0);
        switch (yy.Zl[targetObjectTypes.ordinal()]) {
            case 1: {
                return this.HM.bWI().bu().getPosition();
            }
            case 2: {
                return this.HM.Gz(n);
            }
            case 3: {
                return this.HM.bWI().bu().getPosition();
            }
        }
        return null;
    }

    private void is(SFGUID sFGUID) {
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.HM.bWI().getGUID(), this.hMh);
        cvu2.eer = 1;
        cvu2.kl = sFGUID;
        this.MessageDelegator.w((SFMessageBase)cvu2);
    }
}

