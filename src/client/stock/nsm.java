// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nsm {
    public SFVector3 Center;
    public float Radius;

    public nsm() {
    }

    public nsm(SFVector3 sFVector3, float f) {
        this.Center = sFVector3;
        this.Radius = f;
    }

    void svc() {
        this.Center.nullify();
        this.Radius = 1.0f;
    }

    public SFVector3 svd() {
        return this.Center;
    }

    public void ako(SFVector3 sFVector3) {
        this.Center = sFVector3;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public SFVector3 generatePointOnSphere() {
        SFVector3 sFVector3 = nsm.sve();
        sFVector3.multiply(this.getRadius());
        sFVector3.add(this.svd());
        return sFVector3;
    }

    public static SFVector3 sve() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.z = 2.0f * (float)Math.random() - 1.0f;
        float f = nhd.aax((float)Math.PI * 2 * (float)Math.random(), 0.0f, (float)Math.PI * 2);
        float f2 = (float)Math.sqrt(nhd.aax(1.0f - sFVector3.z * sFVector3.z, 0.0f, 1.0f));
        sFVector3.x = f2 * (float)Math.cos(f);
        sFVector3.y = f2 * (float)Math.sin(f);
        return sFVector3;
    }
}

