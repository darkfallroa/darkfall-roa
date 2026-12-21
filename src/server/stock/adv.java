// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class adv
extends eon {
    public static final int amc = 1;
    public static final int amd = 2;
    public static final int ame = 4;
    private int amf;
    private SFVector3 Position;
    private jei Rotation;

    public adv() {
        super(1035);
    }

    public int uj() {
        return this.amf;
    }

    public void dm(int n2) {
        this.amf = n2;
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

