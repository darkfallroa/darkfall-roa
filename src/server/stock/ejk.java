// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ejk {
    public SFVector3 Center;
    public float Radius;

    public ejk() {
    }

    public ejk(SFVector3 sFVector3, float f2) {
        this.Center = sFVector3;
        this.Radius = f2;
    }

    void aDI() {
        this.Center.nullify();
        this.Radius = 1.0f;
    }

    public SFVector3 aDJ() {
        return this.Center;
    }

    public void aN(SFVector3 sFVector3) {
        this.Center = sFVector3;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public SFVector3 generatePointOnSphere() {
        SFVector3 sFVector3 = ejk.aDK();
        sFVector3.multiply(this.getRadius());
        sFVector3.add(this.aDJ());
        return sFVector3;
    }

    public static SFVector3 aDK() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.z = 2.0f * (float)Math.random() - 1.0f;
        float f2 = izc.r((float)Math.PI * 2 * (float)Math.random(), 0.0f, (float)Math.PI * 2);
        float f3 = (float)Math.sqrt(izc.r(1.0f - sFVector3.z * sFVector3.z, 0.0f, 1.0f));
        sFVector3.x = f3 * (float)Math.cos(f2);
        sFVector3.y = f3 * (float)Math.sin(f2);
        return sFVector3;
    }
}

