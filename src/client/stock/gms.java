// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gms
extends gmt {
    private int nxt = -1;
    private int nxu = -1;

    gms() {
        super(10253);
    }

    public int getSkillResourceType() {
        return this.nxt;
    }

    public void bai(int n) {
        this.nxt = n;
    }

    public int fie() {
        return this.nxu;
    }

    public void baj(int n) {
        this.nxu = n;
    }
}

