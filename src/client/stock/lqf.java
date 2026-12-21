// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lqf
extends lqh {
    private int DeviceObjectIndex;
    private int Value;
    private int Sequence;

    lqf() {
        this.Type = 5;
    }

    public int qkz() {
        return this.DeviceObjectIndex;
    }

    public void dlc(int n) {
        this.DeviceObjectIndex = n;
    }

    public int qla() {
        return this.Sequence;
    }

    public void dld(int n) {
        this.Sequence = n;
    }

    public int getValue() {
        return this.Value;
    }

    public void setValue(int n) {
        this.Value = n;
    }
}

