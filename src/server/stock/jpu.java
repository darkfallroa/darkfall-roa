// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jpu {
    private String Name;
    private int fVV;
    private boolean jNJ;

    public jpu() {
    }

    public jpu(jpu jpu2) {
        this.Name = jpu2.Name;
        this.fVV = jpu2.fVV;
        this.jNJ = jpu2.jNJ;
    }

    public int bTr() {
        return this.fVV;
    }

    public void FJ(int n2) {
        this.fVV = n2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public boolean bTs() {
        return this.jNJ;
    }

    public void setChecked(boolean bl2) {
        this.jNJ = bl2;
    }
}

