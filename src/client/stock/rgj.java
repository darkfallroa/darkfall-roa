// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rgj
implements rgo {
    final /* synthetic */ rgh cmpc;

    rgj(rgh rgh2) {
        this.cmpc = rgh2;
    }

    @Override
    public void aaa(rgm rgm2, nip nip2) {
        this.cmpc.cmpa = true;
        this.cmpc.cmoy = nip2.shh().y;
        this.cmpc.cmoz = nip2;
        this.cmpc.cmor.aar(nip2);
        this.cmpc.wpx();
    }

    @Override
    public void aab(rgm rgm2, nip nip2) {
        float f = this.cmpc.cmoy - nip2.shh().y;
        if (f > 6.0f) {
            this.cmpc.cmos.stop();
            if (this.cmpc.cmoz != null) {
                this.cmpc.cmor.aar(this.cmpc.cmoz);
            }
            if (this.cmpc.cmov) {
                this.cmpc.wpz();
            }
            this.cmpc.wqa();
            return;
        }
        this.cmpc.cmor.aar(nip2);
        if (f <= 2.0f) {
            this.cmpc.cmoz = nip2;
        }
    }

    @Override
    public void aaa(rgm rgm2, boolean bl) {
        if (this.cmpc.cmov) {
            this.cmpc.wpz();
        }
        this.cmpc.wqa();
    }
}

