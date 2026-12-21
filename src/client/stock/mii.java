// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mii
extends mid {
    public static final int bkwo = 1;
    public static final int bkwp = 2;
    public static final int bkwq = 4;
    public static final int bkwr = 8;
    public static final int bkws = 16;
    protected int ahrt = 1;
    protected String zri = "mod_prop_all_bed001.xml";
    protected SFVector3 Rotation = new SFVector3();
    protected SFVector3 Position = new SFVector3();
    protected int zus = 10;

    mii() {
        this.clt(1796);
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

