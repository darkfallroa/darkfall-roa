// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jqc
implements ndf {
    final /* synthetic */ jqb avly;

    jqc(jqb jqb2) {
        this.avly = jqb2;
    }

    public void aaa(fqa fqa2) {
        boolean bl = false;
        if (this.avly.avlr != fqa2.ahya) {
            this.avly.avlr = fqa2.ahya;
            bl = true;
        }
        if (this.avly.avlr) {
            Object[] objectArray = fqa2.caq;
            if (!nle.aaa(objectArray, this.avly.avls)) {
                this.avly.avls = objectArray;
                bl = true;
            }
            if (fqa2.ResourceType != (this.avly.avlt == null ? -1 : this.avly.avlt.Type)) {
                this.avly.avlt = hry.cxk(fqa2.ResourceType);
                bl = true;
            }
            if (!nfu.abs(fqa2.paj, this.avly.avlu)) {
                this.avly.avlu = fqa2.paj;
                bl = true;
            }
            if (fqa2.ahyb != this.avly.avlv) {
                this.avly.avlv = fqa2.ahyb;
                bl = true;
            }
            if (fqa2.ahyc != this.avly.ahyc) {
                this.avly.ahyc = fqa2.ahyc;
                bl = true;
            }
            this.avly.acji = fqa2.acji;
            if (!nfu.abs(fqa2.azgj, this.avly.azgj)) {
                this.avly.azgj = fqa2.azgj;
                this.avly.cfse = System.currentTimeMillis();
                bl = true;
            }
        } else {
            this.avly.ahyc = null;
            this.avly.acji = null;
            this.avly.ceeq = new bab[0];
            this.avly.azgj = 0.0f;
        }
        if (bl) {
            this.avly.avlo.say();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fqa)object);
    }
}

