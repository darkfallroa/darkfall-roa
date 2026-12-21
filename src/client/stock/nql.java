// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nql
extends nov {
    public static final nql bvhh;
    public final Class bvhi;
    static final /* synthetic */ boolean bvhj;

    private nql() {
        super(nov.bved);
        this.bvhi = null;
    }

    protected nql(nov nov2, Class clazz) {
        super(nov2);
        this.bvhi = clazz;
    }

    @Override
    protected now qhd() {
        if (!bvhj && this.bvhi == null) {
            throw new AssertionError();
        }
        return this.ssv();
    }

    protected nqk ssv() {
        if (!bvhj) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String mcv() {
        return this.bvhi.getSimpleName();
    }

    static {
        bvhj = !nqk.class.desiredAssertionStatus();
        bvhh = new nql();
    }
}

