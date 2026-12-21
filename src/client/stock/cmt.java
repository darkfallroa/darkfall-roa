// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public abstract class cmt {
    private SFObjectStateConstants$ControllerTypes qeg = null;

    public cmt(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        this.qeg = sFObjectStateConstants$ControllerTypes;
    }

    public final SFObjectStateConstants$ControllerTypes gmp() {
        return this.qeg;
    }

    public abstract SFObjectStateConstants$ActiveDirectionTypes aab(boolean[] var1);

    protected final String bfo(int n) {
        return SFSkillConstants.bfo(n);
    }
}

