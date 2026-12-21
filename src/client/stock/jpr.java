// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jpr
implements ndf {
    final /* synthetic */ jpo avjp;

    jpr(jpo jpo2) {
        this.avjp = jpo2;
    }

    public void aab(rsr rsr2) {
        this.avjp.cvkr.clear();
        int n = rsr2.cqwx == null ? 0 : rsr2.cqwx.length;
        for (int i = 0; i < n; ++i) {
            this.avjp.cvkr.add(new sgl(rsr2.cqwx[i], jpo.aag(rsr2.cgww, i), jpo.aas(rsr2.cgwx, i), jpo.aas(rsr2.cqwy, i), jpo.aas(rsr2.cqwz, i), jpo.aag(rsr2.cqxa, i)));
        }
        if (rsr2.cnqz > 0) {
            this.avjp.cvks = rsr2.cnqz;
        }
        this.avjp.cvkt = rsr2.agbm;
        this.avjp.cvku = Math.max(1, rsr2.atqs);
        this.avjp.cvkv = Math.max(1, rsr2.cenu);
        this.avjp.cvkw = rsr2.cqwv;
        this.avjp.cvkp.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((rsr)object);
    }
}

