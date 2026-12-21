// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class cev {
    private final lai dBB;
    private int dBC = 0;
    private int dBD = 0;
    private int dBE = 0;
    private boolean dBF = false;
    private int dBG = 0;
    private static dux Xl = hsj.bvK();

    public cev(lai lai2) {
        this.dBB = lai2;
    }

    public void k(int n2, int n3, int n4) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillRestartManager", "autoRestartCraftingSkill() SkillType is invalid.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillRestartManager", "autoRestartCraftingSkill() CraftingResourceType is invalid.");
            return;
        }
        if (n4 < 0 || n4 > 100) {
            dkh.c(5, "SFSkillRestartManager", "autoRestartCraftingSkill() CraftingRestartCount is invalid.");
            return;
        }
        loa loa2 = this.dBB.Go(n2);
        if (loa2 == null) {
            dkh.c(5, "SFSkillRestartManager", "autoRestartCraftingSkill() Skill '" + Xl.getName(n2) + "' was not found.");
            return;
        }
        this.dBC = n2;
        this.dBD = n3;
        this.dBE = n4;
        this.dBF = loa2.coi();
    }

    public void lh(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillRestartManager", "autoRestartSkill() SkillType is invalid.");
            return;
        }
        loa loa2 = this.dBB.Go(n2);
        if (loa2 == null) {
            dkh.c(5, "SFSkillRestartManager", "autoRestartSkill() Skill '" + Xl.getName(n2) + "' was not found.");
            return;
        }
        this.dBC = n2;
        this.dBF = loa2.coi();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.dBF) {
            return;
        }
        if (this.dBG > 0) {
            --this.dBG;
            return;
        }
        cgs cgs2 = null;
        if (this.dBD > 0) {
            exv exv2 = this.dBB.bWI().getMessageDelegator();
            cgs2 = (cgs)exv2.a(4617, this.dBB.bWI().getGUID(), this.dBB.bWI().getGUID());
            cgs2.SkillType = this.dBC;
            cgs2.ConfigType = 16;
            cgs2.dBD = this.dBD;
            cgs2.dBE = this.dBE;
        }
        this.dBB.a(this.dBC, cgs2);
        this.dBC = 0;
        this.dBD = 0;
        this.dBE = 0;
        this.dBF = false;
    }

    public void li(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillRestartManager", "handleSkillFinished() SkillType is invalid.");
            return;
        }
        if (this.dBC <= 0 || this.dBC != n2) {
            return;
        }
        this.dBF = true;
        this.dBG = 5;
    }
}

