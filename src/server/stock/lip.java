// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lip
extends gky {
    private int EffectType;
    private SFVector3 SourcePosition;
    private SFVector3 TargetPosition;
    private SFGUID kk;
    private SFGUID lkI;
    private double Duration = -2.0;
    private jei SourceRotation;
    private SFGUID kl;
    private boolean lkJ = false;
    private boolean jsB = false;
    private float Velocity = 2.0f;

    lip() {
        super(4117);
    }

    public void setSourceRotation(jei jei2) {
        this.SourceRotation = jei2;
    }

    public jei getSourceRotation() {
        return this.SourceRotation;
    }

    public void setVelocity(float f2) {
        this.Velocity = f2;
    }

    public float getVelocity() {
        return this.Velocity;
    }

    public void oM(boolean bl2) {
        this.jsB = bl2;
    }

    public boolean cmc() {
        return this.jsB;
    }

    public final double getDuration() {
        return this.Duration;
    }

    public final void setDuration(double d2) {
        this.Duration = d2;
    }

    public final int es() {
        return this.EffectType;
    }

    public final void ab(int n2) {
        this.EffectType = n2;
    }

    public final SFVector3 getSourcePosition() {
        return this.SourcePosition;
    }

    public final void setSourcePosition(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public final SFGUID ayd() {
        return this.kl;
    }

    public final void fL(SFGUID sFGUID) {
        this.kl = sFGUID;
    }

    public final SFVector3 getTargetPosition() {
        return this.TargetPosition;
    }

    public final void setTargetPosition(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }

    public SFGUID cmd() {
        return this.lkI;
    }

    public void mJ(SFGUID sFGUID) {
        this.lkI = sFGUID;
    }

    public SFGUID et() {
        return this.kk;
    }

    public void s(SFGUID sFGUID) {
        this.kk = sFGUID;
    }

    public void oN(boolean bl2) {
        this.lkJ = bl2;
    }

    public boolean cme() {
        return this.lkJ;
    }
}

