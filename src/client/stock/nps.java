// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class nps
extends npq {
    private Object bvfy;

    public nps(npt npt2, Object object) {
        super(npt2, new ArrayList());
        assert (object != null);
        assert (object.getClass().isArray());
        assert (this.ssb().bvgb.isInstance(object));
        assert (this.ssb().ssd().isAssignableFrom(object.getClass().getComponentType()));
        this.bvfy = object;
        int n = Array.getLength(object);
        nov nov2 = this.ssb().bvgc;
        for (int i = 0; i < n; ++i) {
            Object object2 = Array.get(object, i);
            now now2 = object2 == null ? null : (nov2 instanceof nos ? ((nos)((Object)nov2)).aaa(this, i) : (nov2 instanceof not ? ((not)((Object)nov2)).acn(Array.get(object, i)) : nov2.sqp()));
            this.aac(i, now2);
        }
    }

    public final npt ssb() {
        return (npt)this.srx();
    }

    public final void ssc() {
        super.srb();
    }

    public final Object eaa(int n) {
        return Array.get(this.bvfy, n);
    }

    public final void aak(int n, Object object) {
        Array.set(this.bvfy, n, object);
    }

    public final boolean eab(int n) {
        return Array.getBoolean(this.bvfy, n);
    }

    public final void acb(int n, boolean bl) {
        Array.setBoolean(this.bvfy, n, bl);
    }

    public final int eac(int n) {
        return Array.getInt(this.bvfy, n);
    }

    public final void akc(int n, int n2) {
        Array.setInt(this.bvfy, n, n2);
    }

    public final float ead(int n) {
        return Array.getFloat(this.bvfy, n);
    }

    public final void abi(int n, float f) {
        Array.setFloat(this.bvfy, n, f);
    }

    public final long eae(int n) {
        return Array.getLong(this.bvfy, n);
    }

    public final void aae(int n, long l) {
        Array.setLong(this.bvfy, n, l);
    }

    public final double eaf(int n) {
        return Array.getDouble(this.bvfy, n);
    }

    public final void aaf(int n, double d) {
        Array.setDouble(this.bvfy, n, d);
    }

    @Override
    protected boolean aaa(nrq nrq2) {
        npq npq2 = (npq)nrq2;
        List list = npq2.suc();
        int n = list.size();
        if (Array.getLength(this.bvfy) != n) {
            Object object = Array.newInstance(this.bvfy.getClass().getComponentType(), n);
            System.arraycopy(this.bvfy, 0, object, 0, Math.min(Array.getLength(this.bvfy), n));
            this.bvfy = object;
        }
        return super.aaa(nrq2);
    }
}

