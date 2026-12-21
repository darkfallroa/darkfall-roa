// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class brr
implements aup {
    private int cNO;
    static final /* synthetic */ boolean s;
    final /* synthetic */ hla cLx;

    brr(hla hla2) {
        this.cLx = hla2;
    }

    @Override
    public final SFGUID EQ() {
        if (!s && !hla.b(this.cLx)) {
            throw new AssertionError();
        }
        SFGUID sFGUID = hla.e(this.cLx).DT();
        if (!s && sFGUID == null) {
            throw new AssertionError();
        }
        if (!s && sFGUID.getNodeID() != bvd.cXH.getNodeID()) {
            throw new AssertionError(sFGUID);
        }
        if (!s && sFGUID.getObjectSpaceGUID() != bvd.cXH.getObjectSpaceGUID()) {
            throw new AssertionError(sFGUID);
        }
        ++this.cNO;
        return sFGUID;
    }

    @Override
    public final void bZ(SFGUID sFGUID) {
        if (!s && !hla.b(this.cLx)) {
            throw new AssertionError();
        }
        if (!s && sFGUID == null) {
            throw new AssertionError();
        }
        if (!s && sFGUID.getNodeID() != bvd.cXH.getNodeID()) {
            throw new AssertionError();
        }
        if (!s && sFGUID.getObjectSpaceGUID() != bvd.cXH.getObjectSpaceGUID()) {
            throw new AssertionError();
        }
        hla.e(this.cLx).hp(sFGUID);
        if (!s && hla.e(this.cLx).hg(sFGUID)) {
            throw new AssertionError();
        }
        --this.cNO;
    }

    @Override
    public final int ER() {
        if (!s && !hla.b(this.cLx)) {
            throw new AssertionError();
        }
        return this.cNO;
    }

    static {
        s = !hla.class.desiredAssertionStatus();
    }
}

