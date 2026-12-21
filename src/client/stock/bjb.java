// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bjb
implements ndf {
    final /* synthetic */ bja juc;

    bjb(bja bja2) {
        this.juc = bja2;
    }

    public void aaa(eub eub2) {
        if (eub2.agat >= 10000) {
            this.juc.aaa(eub2.agat - 10000, eub2.jry);
        } else {
            this.juc.aab(eub2.agat, eub2.jry, eub2.jtj);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eub)object);
    }
}

