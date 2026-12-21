// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class djl {
    private final diz xew;
    private final ekm xex;
    private final SFGUID xey;
    private final boolean xez;
    private List xfa = ner.dwb(5);
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public djl(diz diz2) {
        this.xew = diz2;
        this.xex = this.xew.isy().getMessageDelegator();
        this.xey = this.xew.isy().gvu() ? net.bpfx : net.bpfw;
        this.xez = !SFDarkfallConfig.saf();
    }

    public void aaa(int n, dnp dnp2, dnq dnq2, SFActiveSkill sFActiveSkill) {
        if (n <= 0) {
            return;
        }
        if (dnp2 == null) {
            return;
        }
        if (!this.xez) {
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = dnq2 == null ? this.aaa(n, dnp2) : this.aaa(dnp2, dnq2, sFActiveSkill);
        if (sFGUID == null) {
            return;
        }
        dir dir2 = new dir();
        dir2.SkillType = n;
        dir2.SpecialEffectType = dnp2.getSpecialEffectType();
        dir2.hjp = sFGUID;
        this.xfa.add(dir2);
    }

    public void caj(int n) {
        if (n <= 0) {
            return;
        }
        if (!this.xez) {
            return;
        }
        if (this.xfa.isEmpty()) {
            return;
        }
        int n2 = this.xfa.size();
        for (int i = 0; i < n2; ++i) {
            dir dir2 = (dir)this.xfa.get(i);
            this.bbi(dir2.hjp);
        }
        this.xfa.clear();
    }

    public SFGUID aaa(int n, dnp dnp2) {
        Object object;
        SFGUID sFGUID;
        if (n <= 0) {
            return null;
        }
        if (dnp2 == null) {
            return null;
        }
        if (!this.xez) {
            return net.boys;
        }
        gsk gsk2 = (gsk)this.xex.aap(13057, this.xew.isy().getGUID(), this.xey);
        gsk2.SpecialEffectType = dnp2.getSpecialEffectType();
        gsk2.StartTime = dnp2.jar();
        gsk2.ajti = true;
        gsk2.hjp = sFGUID = this.xex.azx(this.xey);
        if (dnp2.iyr() != SFSkillConstants$TargetObjectTypes.TARGETOBJECT_NONE) {
            SFGUID sFGUID2 = this.xew.aab(dnp2.iyr());
            if (sFGUID2 == null) {
                return null;
            }
            gsk2.TargetObjectGUID = sFGUID2;
            object = this.aaa(n, dnp2.iyr());
            gsk2.TargetPosition = object;
        }
        int n2 = 0;
        if (dnp2.jau()) {
            n2 |= 1;
            gsk2.SourceObjectGUID = this.xew.aaa(SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION);
            if (gsk2.SourceObjectGUID == null) {
                // empty if block
            }
        }
        if (dnp2.jav()) {
            n2 |= 2;
            gsk2.SourcePosition = this.xew.bzy(n);
            if (gsk2.SourcePosition == null) {
                // empty if block
            }
        }
        if ((n2 & 2) == 0 && qsz.cgd(dnp2.cja()) && this.xew.isy() != null && this.xew.isy().gdz() != null && this.xew.isy().gdz().gav() != null) {
            n2 |= 2;
            gsk2.SourcePosition = new SFVector3(this.xew.isy().gdz().gav());
        }
        if (dnp2.jaw()) {
            n2 |= 4;
            gsk2.SourceRotation = this.xew.bzz(n);
            if (gsk2.SourceRotation == null) {
                gsk2.SourceRotation = new nir();
            }
        }
        if (dnp2.jax()) {
            double d = this.xew.aaa(n, dnp2.iyq());
            if (!(d <= 0.0) || d != -2.0) {
                // empty if block
            }
            n2 |= 8;
            gsk2.Duration = d;
        }
        if (dnp2.jay()) {
            object = this.xew.bzi(n);
            if (object == null) {
                return null;
            }
            n2 |= 0x10;
            gsk2.Power = ((dhf)object).ioo() / 100.0f;
            gsk2.PowerRadius = ((SFActiveSkill)object).akp(((SFActiveSkill)object).vla());
            if (gsk2.Power <= 0.0f || gsk2.Power > 1.0f || gsk2.PowerRadius < 0.0f || gsk2.PowerRadius > 30.0f) {
                // empty if block
            }
        }
        gsk2.ajtk = n2;
        boolean bl = false;
        switch (dnp2.iyq()) {
            case SKILLPART_PRE_ATTACK: 
            case SKILLPART_SKILL_SUCCEEDED: 
            case SKILLPART_SKILL_FAILED: {
                bl = false;
                break;
            }
            case SKILLPART_CHARGING: 
            case SKILLPART_PERFORMING: {
                if (!this.xew.ano() || this.xew.isy().dpd()) break;
                bl = true;
                break;
            }
            default: {
                if (!this.xew.ano() || this.xew.isy().dpd()) break;
                bl = true;
            }
        }
        if (bl) {
            gsk2.IgnoreSubscriberGUID = this.xew.isy().has().asi();
        }
        this.xex.abd(gsk2);
        return sFGUID;
    }

    public SFGUID aaa(dnp dnp2, dnq dnq2, SFActiveSkill sFActiveSkill) {
        if (dnp2 == null) {
            return null;
        }
        if (dnq2 == null) {
            return null;
        }
        if (!this.xez) {
            return net.boys;
        }
        gsk gsk2 = (gsk)this.xex.aap(13057, this.xew.isy().getGUID(), this.xey);
        gsk2.setSpecialEffectType(dnp2.getSpecialEffectType());
        gsk2.targetObjectPvpFlag = dnq2.targetObjectPvpFlag;
        gsk2.adm(dnq2.TargetPosition);
        gsk2.TargetResourceType = dnq2.TargetResourceType;
        gsk2.setStartTime(dnp2.jar());
        gsk2.ays(true);
        gsk2.CauseObjectLawful = dnq2.CauseObjectLawful;
        gsk2.CauseObjectAlignmentSuspicious = dnq2.CauseObjectAlignmentSuspicious;
        gsk2.CauseObjectRaceAlliance = dnq2.CauseObjectRaceAlliance;
        gsk2.CauseObjectDuelData = dnq2.CauseObjectDuelData;
        SFGUID sFGUID = this.xex.azx(this.xey);
        gsk2.aix(sFGUID);
        int n = 0;
        if (dnp2.iyr() != SFSkillConstants$TargetObjectTypes.TARGETOBJECT_NONE) {
            gsk2.setTargetObjectGUID(dnq2.njt);
            assert (gsk2.getTargetObjectGUID() != null);
            if (dnq2.TargetObjectGUID.equals(net.bpgj)) {
                n |= 0x20;
            }
        }
        if (dnp2.jau()) {
            n |= 1;
            gsk2.SourceObjectGUID = this.xew.aaa(SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MESH_POSITION);
            if (gsk2.SourceObjectGUID == null) {
                // empty if block
            }
        }
        if (dnp2.jav()) {
            n |= 2;
            gsk2.SourcePosition = dnq2.SourcePosition != null ? dnq2.SourcePosition : this.xew.bzy(sFActiveSkill.aod());
            if (gsk2.SourcePosition == null) {
                // empty if block
            }
        }
        if ((n & 2) == 0 && qsz.cgd(dnp2.cja()) && this.xew.isy() != null && this.xew.isy().gdz() != null && this.xew.isy().gdz().gav() != null) {
            n |= 2;
            gsk2.SourcePosition = new SFVector3(this.xew.isy().gdz().gav());
        }
        if (dnp2.jaw()) {
            n |= 4;
            gsk2.SourceRotation = ((djf)this.xew).aau(dnq2.hjm, true);
            if (gsk2.SourceRotation == null) {
                // empty if block
            }
        }
        if (dnp2.jax()) {
            double d = 0.0;
            d = dnp2.iyq() == SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING ? ((double)dnq2.Duration > 0.0 ? (double)dnq2.Duration : this.xew.aaa(dnq2.hjm, dnp2.iyq())) : this.xew.aaa(dnq2.hjm, dnp2.iyq());
            if (d <= 0.0) {
                return null;
            }
            n |= 8;
            gsk2.Duration = d;
        }
        if (dnp2.jay()) {
            n |= 0x10;
            gsk2.Power = dnq2.Power / 100.0f;
            gsk2.PowerRadius = sFActiveSkill.akp(dnq2.Power);
            if (gsk2.Power <= 0.0f || gsk2.Power > 1.0f || gsk2.PowerRadius < 0.0f || gsk2.PowerRadius > 30.0f) {
                // empty if block
            }
        }
        gsk2.ajtk = n;
        this.xex.abd(gsk2);
        return sFGUID;
    }

    public void bbi(SFGUID sFGUID) {
        if (!this.xez) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        this.apv(sFGUID);
    }

    private SFVector3 aaa(int n, SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        assert (n > 0);
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_FIRSTPERSON_HANDS: {
                return this.xew.isy().gdz().gav();
            }
            case TARGETOBJECT_MESH_EYE_POSITION: {
                return this.xew.bzy(n);
            }
            case TARGETOBJECT_MESH_POSITION: {
                return this.xew.isy().gdz().gav();
            }
        }
        return null;
    }

    private void apv(SFGUID sFGUID) {
        gsm gsm2 = (gsm)this.xex.aap(13058, this.xew.isy().getGUID(), this.xey);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.xex.abd(gsm2);
    }
}

