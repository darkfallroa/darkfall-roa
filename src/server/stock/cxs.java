// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cxs
extends chz {
    public final jav egg;
    public final List egh;
    static final /* synthetic */ boolean s;

    public cxs(jav jav2, List list) {
        super(chz.dFy);
        if (!s && jav2 == null) {
            throw new AssertionError();
        }
        if (!s && list == null) {
            throw new AssertionError();
        }
        this.egg = jav2;
        this.egh = list;
    }

    public final boolean a(cxs cxs2) {
        return this.egg == cxs2.egg && ((Object)this.egh).equals(cxs2.egh);
    }

    @Override
    protected iya Ro() {
        return new lzf(this);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof cxs) {
            return this.a((cxs)object);
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    protected String BT() {
        return "Input Bindings";
    }

    static {
        s = !lzf.class.desiredAssertionStatus();
    }
}

