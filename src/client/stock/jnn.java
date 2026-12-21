// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jnn
implements ndf {
    final /* synthetic */ jnm avba;

    jnn(jnm jnm2) {
        this.avba = jnm2;
    }

    public void aaa(fla fla2) {
        float[] fArray;
        int[] nArray = fla2.ahou != null ? fla2.ahou : new int[]{};
        float[] fArray2 = fArray = fla2.ahov != null ? fla2.ahov : new float[]{};
        if (rbx.adv(nArray)) {
            this.avba.clec = rbx.aab(nArray, fArray);
            this.avba.cvjv = System.nanoTime();
            rpj.aaa(this.avba.clec);
        } else {
            this.avba.avaw = nArray;
            this.avba.avax = fArray;
        }
        this.avba.avay.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fla)object);
    }
}

