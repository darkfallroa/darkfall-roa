// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;

public class cmj {
    private SFObjectStateConstants$ActiveDirectionTypes qeh = null;
    private int glg = 0;

    public cmj(SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes, int n) {
        this.qeh = sFObjectStateConstants$ActiveDirectionTypes;
        this.glg = n;
    }

    public SFObjectStateConstants$ActiveDirectionTypes gma() {
        return this.qeh;
    }

    public int gmb() {
        return this.glg;
    }

    public String gmc() {
        assert (this.qeh != null);
        return this.qeh.name();
    }

    public String glm() {
        assert (this.glg > 0);
        return nnk.dzk(this.glg);
    }

    public String toString() {
        return "SFAnimationStateInfo: ActiveDirection='" + this.gmc() + "' Animation='" + this.glm() + "'";
    }
}

