// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class djj {
    private final djd xen;
    private int xeo = 0;
    private int xep = 0;
    private int xeq = 0;
    private int[] corj = null;
    private boolean xer = false;
    private int xes = 0;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public djj(djd djd2) {
        this.xen = djd2;
    }

    public void aal(int n, int n2, int n3) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillRestartManager", "autoRestartCraftingSkill() SkillType is invalid.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillRestartManager", "autoRestartCraftingSkill() CraftingResourceType is invalid.");
            return;
        }
        if (n3 < 0 || rne.fda(n3) > 100) {
            nhv.aav(5, "SFSkillRestartManager", "autoRestartCraftingSkill() CraftingRestartCount is invalid.");
            return;
        }
        SFActiveSkill sFActiveSkill = this.xen.bzi(n);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillRestartManager", "autoRestartCraftingSkill() Skill '" + kps.dww(n) + "' was not found.");
            return;
        }
        this.xeo = n;
        this.xep = n2;
        this.xeq = n3;
        this.xer = sFActiveSkill.imy();
    }

    public void cah(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillRestartManager", "autoRestartSkill() SkillType is invalid.");
            return;
        }
        SFActiveSkill sFActiveSkill = this.xen.bzi(n);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillRestartManager", "autoRestartSkill() Skill '" + kps.dww(n) + "' was not found.");
            return;
        }
        this.xeo = n;
        this.xer = sFActiveSkill.imy();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.xer) {
            return;
        }
        if (this.xes > 0) {
            --this.xes;
            return;
        }
        grh grh2 = null;
        if (this.xep > 0) {
            ekm ekm2 = this.xen.isy().getMessageDelegator();
            grh2 = (grh)ekm2.aap(4617, this.xen.isy().getGUID(), this.xen.isy().getGUID());
            grh2.SkillType = this.xeo;
            grh2.ConfigType = 16;
            grh2.xep = this.xep;
            grh2.xeq = this.xeq;
            if (this.corj != null) {
                grh2.ConfigType |= 0x400;
                grh2.corj = this.corj;
            }
        }
        this.xen.aaa(this.xeo, grh2);
        this.xeo = 0;
        this.xep = 0;
        this.xeq = 0;
        this.corj = null;
        this.xer = false;
    }

    public void aeb(int[] nArray) {
        this.corj = nArray;
    }

    public void cai(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillRestartManager", "handleSkillFinished() SkillType is invalid.");
            return;
        }
        if (this.xeo <= 0 || this.xeo != n) {
            return;
        }
        this.xer = true;
        this.xes = 5;
    }
}

