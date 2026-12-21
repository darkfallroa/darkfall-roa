// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eqt {
    public final int ResourceType;
    public final kzx[] fxv;

    public eqt(int n2, kzx[] kzxArray) {
        this.ResourceType = n2;
        this.fxv = kzxArray;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }
}

