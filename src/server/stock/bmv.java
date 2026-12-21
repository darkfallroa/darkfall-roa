// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bmv {
    private int cEW = -1;
    private int Value = -1;

    public bmv() {
    }

    public bmv(int n2, int n3) {
        this.cEW = n2;
        this.Value = n3;
    }

    public int getKey() {
        return this.cEW;
    }

    public void iz(int n2) {
        this.cEW = n2;
    }

    public int getValue() {
        return this.Value;
    }

    public void setValue(int n2) {
        this.Value = n2;
    }
}

