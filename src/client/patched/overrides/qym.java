// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

class qym
extends nkm {
    final /* synthetic */ qyk ckcv;

    qym(qyk qyk2, nde nde2) {
        this.ckcv = qyk2;
        super(nde2);
    }

    protected void pxl() {
        switch (this.ckcv.lrz) {
            case 1: {
                if (this.ckcv.yef()) {
                    this.ckcv.vye();
                    return;
                }
                this.ckcv.vyi();
                if (this.skn() < 0.375) {
                    return;
                }
                if (this.ckcv.nde().ozq() != null) {
                    return;
                }
                this.skl();
                this.ckcv.vyg();
                return;
            }
            case 2: {
                if (this.skn() < 0.75) {
                    return;
                }
                this.skl();
                this.ckcv.vym();
                return;
            }
            case 4: {
                if (!nle.aaa((Collection)this.ckcv.oxp(), ipi.class).isEmpty()) {
                    this.ckcv.vyd();
                }
                return;
            }
            case 3: {
                if (this.skn() < 2.0) {
                    return;
                }
                this.ckcv.vye();
                return;
            }
        }
    }
}

