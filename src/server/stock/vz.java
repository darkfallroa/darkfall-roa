// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;

public class vz {
    private SFObjectStateConstants$ActiveDirectionTypes UK = null;
    private int UL = 0;

    public vz(SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes, int n2) {
        this.UK = sFObjectStateConstants$ActiveDirectionTypes;
        this.UL = n2;
    }

    public SFObjectStateConstants$ActiveDirectionTypes oF() {
        return this.UK;
    }

    public int oG() {
        return this.UL;
    }

    public String oH() {
        assert (this.UK != null);
        return this.UK.name();
    }

    public String oI() {
        assert (this.UL > 0);
        return byg.ku(this.UL);
    }

    public String toString() {
        return "SFAnimationStateInfo: ActiveDirection='" + this.oH() + "' Animation='" + this.oI() + "'";
    }
}

