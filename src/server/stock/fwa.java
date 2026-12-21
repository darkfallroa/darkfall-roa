// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class fwa
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ dna bcl;

    fwa(dna dna2) {
        this.bcl = dna2;
    }

    public final void a(ata ata2) {
        SFGUID sFGUID = ata2.cC();
        if (ata2.bbp instanceof cef) {
            dna.a(this.bcl, ata2.aeo, (cef)ata2.bbp, sFGUID);
        } else if (ata2.bbp instanceof kdn) {
            dna.a(this.bcl, ata2.aeo, (kdn)ata2.bbp, sFGUID);
        } else if (!s) {
            throw new AssertionError();
        }
    }

    static {
        s = !dna.class.desiredAssertionStatus();
    }
}

