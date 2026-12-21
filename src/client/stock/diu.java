// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class diu {
    private final djd xbu;
    private cdw xbv;
    private grh xbw = null;
    private SFGUID ili = null;
    private SFVector3 Position = null;
    private Runnable core = null;
    private double chwy = 0.0;
    private static final double corf = 10.0;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public diu(djd djd2) {
        this.xbu = djd2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.xbw == null && this.core == null) {
            return;
        }
        if (sFGameTime.TotalTime > this.chwy) {
            this.reset();
            return;
        }
        boolean bl = false;
        cdi cdi2 = this.xbv.fpf();
        if (cdi2 == null) {
            bl = true;
        } else if (cdi2.cbl()) {
            bl = true;
        } else if (!cdi2.getGUID().equals(this.ili)) {
            nhv.aav(5, "SFSkillAutoSheatheManager", "doTick() ItemGUID=" + String.valueOf(this.ili));
            nhv.aav(5, "SFSkillAutoSheatheManager", "doTick() AttachedWeapon: " + String.valueOf(cdi2));
            this.reset();
        }
        if (bl && this.core != null && !this.xbu.isy().hah().goy().gok()) {
            bl = false;
        }
        if (bl) {
            SFVector3 sFVector3 = this.xbu.isy().gdz().gaw();
            if (this.Position.distanceLength(sFVector3) <= 6.5f) {
                if (this.xbw != null) {
                    this.xbu.aaf(this.xbw);
                } else {
                    this.core.run();
                }
            }
            this.reset();
        }
    }

    public void aaa(Runnable runnable) {
        cdi cdi2;
        if (runnable == null) {
            nhv.aav(5, "SFSkillAutoSheatheManager", "sheatheAndRun() Action is null.");
            return;
        }
        if (this.xbv == null) {
            this.xbv = (cdw)this.xbu.isy().hag().fgb();
        }
        if (this.xbw != null || this.core != null) {
            this.reset();
        }
        if (((cdi2 = this.xbv.fpf()) == null || cdi2.cbl()) && this.xbu.isy().hah().goy().gok()) {
            runnable.run();
            return;
        }
        this.core = runnable;
        this.ili = cdi2 != null ? cdi2.getGUID() : null;
        this.Position = this.xbu.isy().gdz().gav();
        this.chwy = this.xbu.isy().getMessageDelegator().fcs().TotalTime + 10.0;
        this.xgk();
    }

    public void aae(grh grh2) {
        cdi cdi2;
        if (grh2 == null) {
            nhv.aav(5, "SFSkillAutoSheatheManager", "sheatheAndStartSkill() Message is null.");
            return;
        }
        if (this.xbv == null) {
            this.xbv = (cdw)this.xbu.isy().hag().fgb();
        }
        if (this.xbw != null) {
            this.reset();
        }
        if ((cdi2 = this.xbv.fpf()) == null || cdi2.cbl()) {
            this.xbu.aaf(grh2);
            return;
        }
        this.xbw = grh2;
        this.ili = cdi2.getGUID();
        this.Position = this.xbu.isy().gdz().gav();
        this.chwy = this.xbu.isy().getMessageDelegator().fcs().TotalTime + 10.0;
        this.acl(cdi2);
    }

    private void reset() {
        this.xbw = null;
        this.core = null;
        this.ili = null;
        this.Position = null;
        this.chwy = 0.0;
    }

    private void acl(cdi cdi2) {
        assert (cdi2 != null);
        this.xgk();
    }

    private void xgk() {
        ekm ekm2 = this.xbu.isy().getMessageDelegator();
        grh grh2 = (grh)ekm2.aap(4617, this.xbu.isy().getGUID(), this.xbu.isy().getGUID());
        grh2.SkillType = SFSkillConstants.vya;
        this.xbu.aaf(grh2);
    }
}

