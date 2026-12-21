// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kno {
    public SFVector3 Direction = new SFVector3();
    public SFVector3 GS = new SFVector3();
    public float Length = 0.0f;

    public kno() {
    }

    public kno(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        this.Direction.copyFrom(sFVector3);
        this.GS.copyFrom(sFVector32);
        this.Length = f2;
    }

    public kno(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        this.GS.copyFrom(sFVector3);
        this.Direction.copyFrom(sFVector32);
        this.Direction.subtract(sFVector3);
        this.Length = this.Direction.length();
        this.Direction.normalize();
    }

    public String toString() {
        return "O:" + this.GS + "D:" + this.Direction + "Length:" + this.Length;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public float getLength() {
        return this.Length;
    }

    public void setLength(float f2) {
        this.Length = f2;
    }

    public SFVector3 kA() {
        return this.GS;
    }

    public void r(SFVector3 sFVector3) {
        this.GS = sFVector3;
    }

    public static float d(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.subtract(sFVector32);
        SFVector3 sFVector35 = new SFVector3(sFVector33);
        sFVector35.subtract(sFVector32);
        float f2 = SFVector3.dot(sFVector34, sFVector35);
        if (f2 <= 0.0f) {
            return sFVector34.length();
        }
        float f3 = SFVector3.dot(sFVector35, sFVector35);
        if (f3 <= f2) {
            sFVector34.copyFrom(sFVector3);
            sFVector34.subtract(sFVector33);
            return sFVector34.length();
        }
        float f4 = f2 / f3;
        sFVector35.multiply(f4);
        sFVector35.add(sFVector32);
        sFVector34.copyFrom(sFVector3);
        sFVector34.subtract(sFVector35);
        return sFVector34.length();
    }
}

