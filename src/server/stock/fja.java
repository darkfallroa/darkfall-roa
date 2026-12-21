// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fja
extends lvj {
    public int ResourceType = 0;
    public int geU = 0;
    public SFVector3 Position = null;
    public jei Rotation = null;
    public String Lf = null;
    public float Ld = 0.0f;
    public SFGUID vK;
    public boolean eNA = false;
    public asf eNB = null;
    private int edG = 0;
    private int geV = 0;

    fja() {
        super(3073);
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public int akF() {
        return this.edG;
    }

    public void ty(int n2) {
        this.edG = n2;
    }

    public int aQj() {
        return this.geV;
    }

    public void tz(int n2) {
        this.geV = n2;
    }

    public int aQk() {
        return this.geU;
    }

    public void tA(int n2) {
        this.geU = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }
}

