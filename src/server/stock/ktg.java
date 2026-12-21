// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ktg
extends lyx {
    public static final int ddL = 1;
    public static final int ddM = 2;
    public static final int ModifyRotation = 4;
    public static final int ModifyPosition = 8;
    public static final int ddN = 16;
    protected int ddO = 1;
    protected String aQy = "mod_prop_all_bed001.xml";
    protected SFVector3 Rotation = new SFVector3();
    protected SFVector3 Position = new SFVector3();
    protected int ddP = 10;

    ktg() {
        this.cd(1796);
    }

    public int Yu() {
        return this.ddO;
    }

    public void jY(int n2) {
        this.ddO = n2;
    }

    public String getXMLName() {
        return this.aQy;
    }

    public void setXMLName(String string) {
        this.aQy = string;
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

    public int Yv() {
        return this.ddP;
    }

    public void jZ(int n2) {
        this.ddP = n2;
    }
}

