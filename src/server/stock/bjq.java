// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.dynamicloot.SFDynamicLootConstraint;

public class bjq {
    private int ResourceType;
    private int cwb;
    private float cwc;
    private float cwd;
    private SFDynamicLootConstraint cwe;

    public final int br() {
        return this.ResourceType;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final int Ov() {
        return this.cwb;
    }

    public final void ia(int n2) {
        this.cwb = n2;
    }

    public final float Ow() {
        return this.cwc;
    }

    public final void cx(float f2) {
        this.cwc = f2;
    }

    public final void cy(float f2) {
        this.cwc = f2 * 60.0f;
    }

    public final float Ox() {
        return this.cwd;
    }

    public final void cz(float f2) {
        this.cwd = f2;
    }

    public final void cA(float f2) {
        this.cwd = f2 * 60.0f;
    }

    public final SFDynamicLootConstraint Oy() {
        return this.cwe;
    }

    public final void a(SFDynamicLootConstraint sFDynamicLootConstraint) {
        assert (sFDynamicLootConstraint != null);
        this.cwe = sFDynamicLootConstraint;
        if (this.cwe == null) {
            this.cwe = SFDynamicLootConstraint.NONE;
        }
    }
}

