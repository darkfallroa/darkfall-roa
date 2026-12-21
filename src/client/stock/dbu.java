// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dbu
extends dca {
    public int tju;
    public int tjv;
    dbv tjw = new dbv();

    @Override
    public Object clone() {
        dbu dbu2 = (dbu)super.clone();
        dbu2.tjw = (dbv)this.tjw.clone();
        return dbu2;
    }

    public void aab(mfn mfn2) {
        this.bnm(mfn2.tjv);
        this.bnl(mfn2.tju);
    }

    public void bnl(int n) {
        this.tju = n;
        if (this.tju > this.tjw.tjx) {
            this.tjw.tjx = this.tju;
        }
    }

    public void bnm(int n) {
        this.tjv = n;
        if (this.tjv > this.tjw.tjy) {
            this.tjw.tjy = this.tjv;
        }
    }
}

