// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mly
extends mnf {
    public static final int bmfx = 1;
    public static final int bmfy = 2;
    private int bmfz;
    private boolean ainw;
    private SFVector3 Position;
    private float Radius;
    private float bmga = 15.0f;

    public mly() {
        this.clt(524);
    }

    public int rjd() {
        return this.bmfz;
    }

    public void dsr(int n) {
        this.bmfz = n;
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

    public void setRadius(float f) {
        this.Radius = f;
    }

    public boolean lfw() {
        return this.ainw;
    }

    public void axl(boolean bl) {
        this.ainw = bl;
    }

    public float rje() {
        return this.bmga;
    }

    public void axb(float f) {
        this.bmga = f;
    }
}

