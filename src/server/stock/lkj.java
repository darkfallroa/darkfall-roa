// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lkj
extends amq
implements hbm {
    private int bu = -1;
    public int ResourceType = 0;
    public boolean dBa = false;
    public SFVector3 Position;
    public jei Rotation;
    public double lmJ = 0.0;
    public SFGUID dBb = null;

    lkj() {
        super(25345);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final int br() {
        return this.ResourceType;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final boolean acP() {
        return this.dBa;
    }

    public final void ep(boolean bl2) {
        this.dBa = bl2;
    }

    public final SFVector3 getPosition() {
        return this.Position;
    }

    public final void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final jei getRotation() {
        return this.Rotation;
    }

    public final void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public final SFGUID acQ() {
        return this.dBb;
    }

    public final void eu(SFGUID sFGUID) {
        this.dBb = sFGUID;
    }

    public final double cmR() {
        return this.lmJ;
    }

    public final void cf(double d2) {
        this.lmJ = d2;
    }
}

