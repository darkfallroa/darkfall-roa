// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFVector3;

public class axu
extends axs
implements dlz {
    private boolean hcy = false;
    private SFVector3 hcz = null;

    public axu() {
        this.hcb = SFConstraintConstants$ConstraintTypes.DISTANCE_TO_POSITION_CONSTRAINT;
    }

    @Override
    protected boolean cdn() {
        assert (this.hce.ioi().isy().gdz() != null);
        this.hcf = null;
        this.hcg = null;
        if (!this.hcy) {
            return true;
        }
        assert (this.hcz != null);
        SFVector3 sFVector3 = this.hce.ioi().isy().gdz().gav();
        float f = Math.abs(sFVector3.distanceLength(this.hcz));
        if (f > this.MaxDistance) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        if (f < this.MinDistance) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_CLOSE;
            return false;
        }
        return true;
    }

    @Override
    public void cef() {
    }

    @Override
    public void ceg() {
        this.hcy = false;
        this.hcz = null;
    }

    @Override
    public int aod() {
        return this.hce.aod();
    }

    @Override
    public void aaa(dog dog2) {
        assert (dog2 != null);
        this.hcy = true;
        this.hcz = dog2.nev;
    }

    @Override
    public void cfc() {
        this.hcy = true;
        this.hcz = null;
    }
}

