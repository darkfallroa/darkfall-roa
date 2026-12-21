// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gcs {
    public final aes cvK;
    public final iri Tl;
    static final /* synthetic */ boolean s;

    public gcs(aes aes2, iri iri2) {
        if (!s && aes2 == null) {
            throw new AssertionError();
        }
        if (!s && iri2 == null) {
            throw new AssertionError();
        }
        this.cvK = aes2;
        this.Tl = iri2;
    }

    static {
        s = !jrd.class.desiredAssertionStatus();
    }
}

