// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.bson.Document;

class kyx
implements Runnable {
    final /* synthetic */ Document cidi;
    final /* synthetic */ boolean cido;
    final /* synthetic */ kyw cidp;

    kyx(kyw kyw2, Document document, boolean bl) {
        this.cidp = kyw2;
        this.cidi = document;
        this.cido = bl;
    }

    @Override
    public void run() {
        this.cidp.cicm.aab(this.cidi, this.cido);
    }
}

