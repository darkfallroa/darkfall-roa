// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class pd
extends v {
    public static final int Kr = 1;
    public static final int Ks = 2;
    private int Kt;
    private boolean Ku;
    private SFVector3 Position;
    private float Radius;
    private float Kv = 15.0f;

    public pd() {
        this.cd(524);
    }

    public int lM() {
        return this.Kt;
    }

    public void bH(int n2) {
        this.Kt = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public boolean lN() {
        return this.Ku;
    }

    public void W(boolean bl2) {
        this.Ku = bl2;
    }

    public float lO() {
        return this.Kv;
    }

    public void ak(float f2) {
        this.Kv = f2;
    }
}

