// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fcp
extends fbh
implements ekp {
    public int nhn = -1;
    public int ResourceType = 0;
    public int gjm = 0;

    fcp() {
        super(13848);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }
}

