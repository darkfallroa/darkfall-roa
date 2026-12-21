// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class aqz
extends cps {
    public static final int aPX = 1;
    public static final int aPY = 2;
    public static final int aPZ = 4;
    public SFVector3 Position = null;
    public jei Rotation = null;
    public int ResourceType = 0;
    public mq aQa = null;

    aqz() {
        super(12041);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(super.toString());
        stringBuilder.append(" UpdateType=");
        stringBuilder.append(this.RV);
        return stringBuilder.toString();
    }
}

