// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class lms
extends nov {
    public final lnd bdku;
    public final List bdkv;
    static final /* synthetic */ boolean bdkw;

    public lms(lnd lnd2, List list) {
        super(nov.bved);
        if (!bdkw && lnd2 == null) {
            throw new AssertionError();
        }
        if (!bdkw && list == null) {
            throw new AssertionError();
        }
        this.bdku = lnd2;
        this.bdkv = list;
    }

    public final boolean aaa(lms lms2) {
        return this.bdku == lms2.bdku && this.bdkv.equals(lms2.bdkv);
    }

    @Override
    protected now qhd() {
        return new lmr(this);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof lms) {
            return this.aaa((lms)object);
        }
        if (!bdkw) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    protected String mcv() {
        return "Input Bindings";
    }

    static {
        bdkw = !lmr.class.desiredAssertionStatus();
    }
}

