// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqn
extends nql {
    public static final nqn bvhl;
    static final /* synthetic */ boolean bvhm;

    private nqn() {
        super(nql.bvhh, null);
    }

    public nqn(Class clazz) {
        super(bvhl, clazz);
        if (!bvhm && clazz == null) {
            throw new AssertionError();
        }
    }

    @Override
    protected now qhd() {
        return this.ssx();
    }

    public final nqm ssx() {
        return new nqm(this);
    }

    @Override
    protected nov sqt() {
        return nql.bvhh;
    }

    static {
        bvhm = !nqm.class.desiredAssertionStatus();
        bvhl = new nqn();
    }
}

