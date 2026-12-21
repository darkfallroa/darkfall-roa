// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class flj
extends fln {
    public static final int ahpm = 1;
    public static final int ahpn = 2;
    public static final int ahpo = 4;
    public static final int ahpp = 8;
    public static final int ahpq = 16;
    private int ahpr;
    private SFVector3 bha;
    private SFVector3 Rotation;
    private float Scale;
    private String[] zqq;

    flj() {
        super(1796);
    }

    public int lbc() {
        return this.ahpr;
    }

    public void cnv(int n) {
        this.ahpr = n;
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

