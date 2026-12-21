// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kte
implements nds {
    final /* synthetic */ kta bacr;

    kte(kta kta2) {
        this.bacr = kta2;
    }

    @Override
    public void cwl(int n) {
        if (this.bacr.babd <= 0 && !this.bacr.babc.isEmpty()) {
            if (this.bacr.baba == 2 && this.bacr.babj > 0) {
                for (azm azm2 : this.bacr.babc) {
                    if (azm2.Type == this.bacr.babj) continue;
                    this.bacr.babd = azm2.Type;
                    break;
                }
                if (this.bacr.babd <= 0) {
                    this.bacr.babd = ((azm)this.bacr.babc.get((int)0)).Type;
                }
            } else {
                this.bacr.babd = ((azm)this.bacr.babc.get((int)0)).Type;
            }
        }
        this.bacr.pmt();
    }
}

