// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class dkb
extends dkc {
    private int xhk = 0;
    private int xhl = 0;

    public final void car(int n) {
        this.xhk = n;
    }

    public final void cas(int n) {
        this.xhl = n;
    }

    @Override
    public final void aae(dhf dhf2) {
        super.aae(dhf2);
        dkb dkb2 = (dkb)dhf2;
        dkb2.car(this.xhk);
        dkb2.cas(this.xhl);
    }

    @Override
    protected void aab(int n, float f, int n2) {
        assert (n > 0);
        assert (f > 0.0f);
        fnn fnn2 = (fnn)this.MessageDelegator.aap(9226, this.GUID, this.MessageDelegator.getGUID());
        fnn2.hig = this.ilv();
        fnn2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnn2.TargetObjectGUID = this.rcs.isy().getGUID();
        fnn2.hjk = this.rcs.isy().getGUID();
        fnn2.hjl = this.rcs.isy().getResourceType();
        fnn2.hjm = this.SkillType;
        fnn2.ResourceType = n;
        fnn2.gjm = n2;
        fnn2.ahuf = f;
        fnn2.mvz = this.rcs.isy().gdz().gav();
        fnn2.xhk = this.xhk;
        fnn2.ahug = this.ivy();
        fnn2.xhl = this.xhl;
        fnn2.ahuh = this.ivz();
        this.MessageDelegator.abg(fnn2);
    }

    private float ivy() {
        if (this.SkillType == SFSkillConstants.wfv) {
            return 5.0f + this.cce() / 20.0f;
        }
        if (this.SkillType == SFSkillConstants.wgp) {
            return 5.0f + this.cce() / 20.0f;
        }
        nhv.aav(5, "SFCraftingEnchantingSkillServer", "computeEnchantmentStrength1() Invalid skilltype provided: '" + kps.dww(this.SkillType) + "'");
        assert (false);
        return 0.0f;
    }

    private float ivz() {
        if (this.SkillType == SFSkillConstants.wfv) {
            return -5.0f - this.cce() / 20.0f;
        }
        if (this.SkillType == SFSkillConstants.wgp) {
            return -5.0f - this.cce() / 20.0f;
        }
        nhv.aav(5, "SFCraftingEnchantingSkillServer", "computeEnchantmentStrength2() Invalid skilltype provided: '" + kps.dww(this.SkillType) + "'");
        assert (false);
        return 0.0f;
    }
}

