// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gzt
extends haf {
    protected SFVector3 bha = null;
    protected SFVector3 Rotation = null;
    protected float Scale = -1.0f;
    protected String[] zqq = null;

    public gzt() {
        super(8969);
    }

    public SFVector3 amy() {
        return this.bha;
    }

    public void aas(SFVector3 sFVector3) {
        this.bha = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public String[] jua() {
        return this.zqq;
    }

    public void aat(String[] stringArray) {
        this.zqq = stringArray;
    }
}

