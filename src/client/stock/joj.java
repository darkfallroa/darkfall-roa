// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class joj
implements ndf {
    final /* synthetic */ joh aveg;

    joj(joh joh2) {
        this.aveg = joh2;
    }

    public void aaa(ftj ftj2) {
        if (ftj2.auh == null) {
            return;
        }
        int n = this.aveg.aveb.src().bua(ftj2.Name);
        if (n == -1) {
            return;
        }
        npo npo2 = (npo)((noz)this.aveg.aveb.src().srd().get((int)n)).bveo;
        npn npn2 = (npn)this.aveg.aveb.suc().get(n);
        npn npn3 = npo2.acr(ftj2.auh);
        if (npn2 == null) {
            this.aveg.aveb.aaa(n, (now)npn3);
        } else {
            if (npn2.bvfl == ftj2.auh) {
                return;
            }
            npn2.aac(npn3);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((ftj)object);
    }
}

