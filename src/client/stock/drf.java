// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class drf {
    public int ResourceType = -1;
    public float Probability = 0.0f;
    public int gjm = 0;
    public int ngp = 0;
    public int uar = 0;
    public int uas = SFResourceConstants.uas;

    public int byd() {
        return Math.round(niu.six().siy() * (float)(this.ngp - this.gjm)) + this.gjm;
    }
}

