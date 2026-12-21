// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jom
implements ndf {
    static final /* synthetic */ boolean avey;
    final /* synthetic */ jok avez;

    jom(jok jok2) {
        this.avez = jok2;
    }

    public void aaa(ftp ftp2) {
        if (!avey && !nfe.ahn(ftp2)) {
            throw new AssertionError();
        }
        this.avez.oki();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((ftp)object);
    }

    static {
        avey = !jok.class.desiredAssertionStatus();
    }
}

