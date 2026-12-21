// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cct
extends bnj {
    private int DeviceObjectIndex;
    private int Value;
    private int Sequence;

    cct() {
        this.Type = 5;
    }

    public int abN() {
        return this.DeviceObjectIndex;
    }

    public void kS(int n2) {
        this.DeviceObjectIndex = n2;
    }

    public int abO() {
        return this.Sequence;
    }

    public void kT(int n2) {
        this.Sequence = n2;
    }

    public int getValue() {
        return this.Value;
    }

    public void setValue(int n2) {
        this.Value = n2;
    }
}

