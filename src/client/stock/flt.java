// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class flt
extends fln {
    public static final int ahro = 1;
    public static final int ahrp = 2;
    public static final int ahrq = 4;
    public static final int ahrr = 8;
    public static final int ahrs = 16;
    protected int ahrt = -1;
    protected String zri = "";
    protected SFVector3 Rotation = new SFVector3();
    protected SFVector3 Position = new SFVector3();
    protected int zus = -1;

    flt() {
        super(1794);
    }

    public int lbi() {
        return this.ahrt;
    }

    public void coc(int n) {
        this.ahrt = n;
    }

    public String getXMLName() {
        return this.zri;
    }

    public void setXMLName(String string) {
        this.zri = string;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public int jvr() {
        return this.zus;
    }

    public void cff(int n) {
        this.zus = n;
    }
}

