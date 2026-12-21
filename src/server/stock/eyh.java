// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;

public class eyh {
    private final dll iL;
    private evf fIm = null;
    private evf fIn = null;
    private evf fIo = null;
    private dux Xl = hsj.bvK();

    public eyh(dll dll2) {
        this.iL = dll2;
    }

    public evf aKG() {
        return this.fIo;
    }

    public void aKH() {
        if (this.fIm == null) {
            return;
        }
        this.a(this.fIm, false);
    }

    public void aKI() {
        if (this.fIn == null) {
            return;
        }
        this.a(this.fIn, false);
    }

    public void aKJ() {
        if (this.fIn != null) {
            this.a(this.fIn, false);
        } else if (this.fIm != null) {
            this.a(this.fIm, false);
        } else {
            this.a(null, false);
        }
    }

    public void b(evf evf2) {
        if (evf2 == null) {
            this.fIm = null;
            this.fIn = null;
            this.fIo = null;
        } else {
            big big2 = (big)this.Xl.pi(evf2.gQ());
            if (!big2.Nl() && !this.Xl.isDescendant(evf2.gQ(), arc.aRR)) {
                dkh.c(5, "SFSkillSelectionManager", "setDefaultSkill() Skill should not be shown in the gui: '" + evf2.getName() + "'");
                return;
            }
            this.fIm = evf2;
            this.fIn = null;
            this.fIo = this.fIm;
        }
        this.iL.a(SFPhysicalObject$Aspects.ASPECT_SELECTED_SKILL);
    }

    public void a(evf evf2) {
        this.a(evf2, true);
    }

    private boolean c(evf evf2) {
        big big2;
        assert (evf2 != null);
        if (this.fIo != null) {
            big2 = (big)this.Xl.pi(this.fIo.gQ());
            if (!big2.Nl()) {
                dkh.c(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() Selected skill should not be shown in the gui: '" + this.fIo.getName() + "'");
                return false;
            }
            if (!big2.kT()) {
                dkh.c(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() Can't override a non-activatable selected skill: '" + this.fIo.getName() + "'");
                return false;
            }
        }
        if (!this.iL.aty().lu(evf2.getGUID())) {
            dkh.c(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() SkillManager does not contain skill: " + evf2);
            return false;
        }
        if (!evf2.isEnabled()) {
            return false;
        }
        big2 = (big)this.Xl.pi(evf2.gQ());
        if (!big2.Nl()) {
            dkh.c(5, "SFSkillSelectionManager", "canReplaceSelectedSkill() Skill should not be shown in the gui: '" + evf2.getName() + "'");
            return false;
        }
        if (this.fIo != null && this.fIo.isRunning()) {
            this.iL.aty().a(this.fIo.gQ(), (aow)null);
        }
        return true;
    }

    private void a(evf evf2, boolean bl2) {
        if (evf2 != null) {
            if (this.fIo != null && this.fIo.equals(evf2)) {
                return;
            }
            if (!this.c(evf2)) {
                return;
            }
        }
        this.fIn = bl2 ? this.fIo : null;
        this.fIo = evf2;
        this.iL.a(SFPhysicalObject$Aspects.ASPECT_SELECTED_SKILL);
    }
}

