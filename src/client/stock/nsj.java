// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nsj {
    public SFVector3 Direction = new SFVector3();
    public SFVector3 avv = new SFVector3();
    public float Length = 0.0f;

    public nsj() {
    }

    public nsj(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        this.Direction.copyFrom(sFVector3);
        this.avv.copyFrom(sFVector32);
        this.Length = f;
    }

    public nsj(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        this.avv.copyFrom(sFVector3);
        this.Direction.copyFrom(sFVector32);
        this.Direction.subtract(sFVector3);
        this.Length = this.Direction.length();
        this.Direction.normalize();
    }

    public String toString() {
        return "O:" + String.valueOf(this.avv) + "D:" + String.valueOf(this.Direction) + "Length:" + this.Length;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public float getLength() {
        return this.Length;
    }

    public void setLength(float f) {
        this.Length = f;
    }

    public SFVector3 jhn() {
        return this.avv;
    }

    public void afs(SFVector3 sFVector3) {
        this.avv = sFVector3;
    }

    public static float aad(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.subtract(sFVector32);
        SFVector3 sFVector35 = new SFVector3(sFVector33);
        sFVector35.subtract(sFVector32);
        float f = SFVector3.dot(sFVector34, sFVector35);
        if (f <= 0.0f) {
            return sFVector34.length();
        }
        float f2 = SFVector3.dot(sFVector35, sFVector35);
        if (f2 <= f) {
            sFVector34.copyFrom(sFVector3);
            sFVector34.subtract(sFVector33);
            return sFVector34.length();
        }
        float f3 = f / f2;
        sFVector35.multiply(f3);
        sFVector35.add(sFVector32);
        sFVector34.copyFrom(sFVector3);
        sFVector34.subtract(sFVector35);
        return sFVector34.length();
    }
}

