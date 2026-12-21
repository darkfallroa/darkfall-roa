// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cvc {
    private final cuv rue;
    private dhs ruf = null;
    private dhs rug = null;
    private dhs ruh = null;
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    public cvc(cuv cuv2) {
        this.rue = cuv2;
    }

    public dhs hhe() {
        return this.ruh;
    }

    public dhs xay() {
        return this.ruf;
    }

    public void hhf() {
        if (this.ruf == null) {
            return;
        }
        this.aaa(this.ruf, false);
    }

    public void hhg() {
        if (this.rug == null) {
            return;
        }
        this.aaa(this.rug, false);
    }

    public void hhh() {
        if (this.rug != null) {
            this.aaa(this.rug, false);
        } else if (this.ruf != null) {
            this.aaa(this.ruf, false);
        } else {
            this.aaa(null, false);
        }
    }

    public void aac(dhs dhs2) {
        if (dhs2 != null && this.ruf != null && dhs2.aod() == this.ruf.aod()) {
            return;
        }
        if (this.ruh != null && this.ruh.isRunning() && (dhs2 == null || !this.ruh.equals(dhs2))) {
            this.rue.had().aaa(this.ruh.aod(), (grj)null);
        }
        if (dhs2 == null) {
            this.ruf = null;
            this.rug = null;
            this.ruh = null;
        } else {
            njq njq2 = (njq)this.kps.dxj(dhs2.aod());
            if (!njq2.mjr() && !this.kps.adz(dhs2.aod(), SFSkillConstants.waq)) {
                nhv.aav(5, "SFSkillSelectionManager", "setDefaultSkill() Skill should not be shown in the gui: '" + dhs2.ioq() + "'");
                return;
            }
            this.ruf = dhs2;
            this.rug = null;
            this.ruh = this.ruf;
        }
        this.rue.aaa(SFPhysicalObject$Aspects.ASPECT_SELECTED_SKILL);
    }

    public void aab(dhs dhs2) {
        this.aaa(dhs2, true);
    }

    private boolean aad(dhs dhs2) {
        njq njq2;
        assert (dhs2 != null);
        if (this.ruh != null) {
            njq2 = (njq)this.kps.dxj(this.ruh.aod());
            if (!njq2.mjr()) {
                nhv.aav(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() Selected skill should not be shown in the gui: '" + this.ruh.ioq() + "'");
                return false;
            }
            if (!njq2.ftt()) {
                nhv.aav(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() Can't override a non-activatable selected skill: '" + this.ruh.ioq() + "'");
                return false;
            }
        }
        if (!this.rue.had().bax(dhs2.getGUID())) {
            nhv.aav(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() SkillManager does not contain skill: " + String.valueOf(dhs2));
            return false;
        }
        if (!dhs2.isEnabled()) {
            return false;
        }
        njq2 = (njq)this.kps.dxj(dhs2.aod());
        if (!njq2.mjr()) {
            nhv.aav(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() Skill should not be shown in the gui: '" + dhs2.ioq() + "'");
            return false;
        }
        if (this.ruh != null && this.ruh.isRunning()) {
            this.rue.had().aaa(this.ruh.aod(), (grj)null);
        }
        return true;
    }

    private void aaa(dhs dhs2, boolean bl) {
        if (dhs2 != null) {
            if (this.ruh != null && this.ruh.equals(dhs2)) {
                return;
            }
            if (!this.aad(dhs2)) {
                return;
            }
        }
        this.rug = bl ? this.ruh : null;
        this.ruh = dhs2;
        this.rue.aaa(SFPhysicalObject$Aspects.ASPECT_SELECTED_SKILL);
    }
}

