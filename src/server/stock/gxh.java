// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gxh {
    private final kcf HM;
    private final exv MessageDelegator;
    private final SFGUID hMh;
    private final boolean hMi;
    private List hMj = kvs.Il(5);
    private static dux Xl = hsj.bvK();

    public gxh(kcf kcf2) {
        this.HM = kcf2;
        this.MessageDelegator = this.HM.bWI().getMessageDelegator();
        this.hMh = this.HM.bWI().isServerObject() ? bvd.cZc : bvd.cZb;
        this.hMi = !hip.bqy();
    }

    public void a(int n2, epi epi2, oe oe2, loa loa2) {
        if (n2 <= 0) {
            return;
        }
        if (epi2 == null) {
            return;
        }
        if (!this.hMi) {
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = oe2 == null ? this.a(n2, epi2) : this.a(epi2, oe2, loa2);
        if (sFGUID == null) {
            return;
        }
        bnm bnm2 = new bnm();
        bnm2.SkillType = n2;
        bnm2.SpecialEffectType = epi2.getSpecialEffectType();
        bnm2.kl = sFGUID;
        this.hMj.add(bnm2);
    }

    public void xY(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (!this.hMi) {
            return;
        }
        if (this.hMj.isEmpty()) {
            return;
        }
        int n3 = this.hMj.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            bnm bnm2 = (bnm)this.hMj.get(i2);
            this.ir(bnm2.kl);
        }
        this.hMj.clear();
    }

    public SFGUID a(int n2, epi epi2) {
        Object object;
        SFGUID sFGUID;
        if (n2 <= 0) {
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
        if (epi2.alX() != SFSkillConstants$TargetObjectTypes.TARGETOBJECT_NONE) {
            SFGUID sFGUID2 = this.HM.c(epi2.alX());
            if (sFGUID2 == null) {
                return null;
            }
            gmp2.TargetObjectGUID = sFGUID2;
            object = this.a(n2, epi2.alX());
            gmp2.TargetPosition = object;
        }
        int n3 = 0;
        if (epi2.aFz()) {
            n3 |= 1;
            gmp2.SourceObjectGUID = this.HM.b(SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION);
            if (gmp2.SourceObjectGUID == null) {
                // empty if block
            }
        }
        if (epi2.aFA()) {
            n3 |= 2;
            gmp2.SourcePosition = this.HM.Gz(n2);
            if (gmp2.SourcePosition == null) {
                // empty if block
            }
        }
        if (epi2.aFB()) {
            n3 |= 4;
            gmp2.SourceRotation = this.HM.zY(n2);
            if (gmp2.SourceRotation == null) {
                gmp2.SourceRotation = new jei();
            }
        }
        if (epi2.aFC()) {
            double d2 = this.HM.a(n2, epi2.alW());
            if (!(d2 <= 0.0) || d2 != -2.0) {
                // empty if block
            }
            n3 |= 8;
            gmp2.Duration = d2;
        }
        if (epi2.aFD()) {
            object = this.HM.Go(n2);
            if (object == null) {
                return null;
            }
            n3 |= 0x10;
            gmp2.Power = ((kor)object).cdw() / 100.0f;
            gmp2.PowerRadius = 0.0f;
            if (gmp2.Power <= 0.0f || gmp2.Power > 1.0f || gmp2.PowerRadius < 0.0f || gmp2.PowerRadius > 30.0f) {
                // empty if block
            }
        }
        gmp2.hsW = n3;
        boolean bl2 = false;
        switch (epi2.alW()) {
            case SKILLPART_PRE_ATTACK: 
            case SKILLPART_SKILL_SUCCEEDED: 
            case SKILLPART_SKILL_FAILED: {
                bl2 = false;
                break;
            }
            case SKILLPART_CHARGING: 
            case SKILLPART_PERFORMING: {
                if (!this.HM.isServerObject() || this.HM.bWI().KL()) break;
                bl2 = true;
                break;
            }
            default: {
                if (!this.HM.isServerObject() || this.HM.bWI().KL()) break;
                bl2 = true;
            }
        }
        if (bl2) {
            gmp2.IgnoreSubscriberGUID = this.HM.bWI().yg().kP();
        }
        this.MessageDelegator.w(gmp2);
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
        gmp2.setTargetPosition(oe2.TargetPosition);
        gmp2.setStartTime(epi2.aFw());
        gmp2.kt(true);
        SFGUID sFGUID = this.MessageDelegator.bk(this.hMh);
        gmp2.fL(sFGUID);
        int n2 = 0;
        if (epi2.alX() != SFSkillConstants$TargetObjectTypes.TARGETOBJECT_NONE) {
            gmp2.setTargetObjectGUID(oe2.IU);
            assert (gmp2.getTargetObjectGUID() != null);
            if (oe2.TargetObjectGUID.equals(bvd.cZl)) {
                n2 |= 0x20;
            }
        }
        if (epi2.aFz()) {
            n2 |= 1;
            gmp2.SourceObjectGUID = this.HM.b(SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION);
            if (gmp2.SourceObjectGUID == null) {
                // empty if block
            }
        }
        if (epi2.aFA()) {
            n2 |= 2;
            gmp2.SourcePosition = oe2.SourcePosition != null ? oe2.SourcePosition : this.HM.Gz(loa2.gQ());
            if (gmp2.SourcePosition == null) {
                // empty if block
            }
        }
        if (epi2.aFB()) {
            n2 |= 4;
            gmp2.SourceRotation = ((hdb)this.HM).C(oe2.IY, true);
            if (gmp2.SourceRotation == null) {
                // empty if block
            }
        }
        if (epi2.aFC()) {
            double d2 = 0.0;
            d2 = epi2.alW() == SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING ? ((double)oe2.Duration > 0.0 ? (double)oe2.Duration : this.HM.a(oe2.IY, epi2.alW())) : this.HM.a(oe2.IY, epi2.alW());
            if (d2 <= 0.0) {
                return null;
            }
            n2 |= 8;
            gmp2.Duration = d2;
        }
        if (epi2.aFD()) {
            n2 |= 0x10;
            gmp2.Power = oe2.Power / 100.0f;
            gmp2.PowerRadius = loa2.er(oe2.Power);
            if (gmp2.Power <= 0.0f || gmp2.Power > 1.0f || gmp2.PowerRadius < 0.0f || gmp2.PowerRadius > 30.0f) {
                // empty if block
            }
        }
        gmp2.hsW = n2;
        this.MessageDelegator.w(gmp2);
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

    private SFVector3 a(int n2, SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        assert (n2 > 0);
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_FIRSTPERSON_HANDS: {
                return this.HM.bWI().bu().getPosition();
            }
            case TARGETOBJECT_MESH_EYE_POSITION: {
                return this.HM.Gz(n2);
            }
            case TARGETOBJECT_MESH_POSITION: {
                return this.HM.bWI().bu().getPosition();
            }
        }
        return null;
    }

    private void is(SFGUID sFGUID) {
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.HM.bWI().getGUID(), this.hMh);
        cvu2.eer = 1;
        cvu2.kl = sFGUID;
        this.MessageDelegator.w(cvu2);
    }
}

