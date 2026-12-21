// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class mm
extends hdu {
    public static final mm uT;
    public final boolean uU;
    static final /* synthetic */ boolean s;

    private mm() {
        super(chz.dFy);
        this.uU = true;
    }

    protected mm(chz chz2) {
        super(chz2);
        this.uU = false;
    }

    public final List iv() {
        if (!s && this.uU) {
            throw new AssertionError();
        }
        return this.iy();
    }

    public final int ae(String string) {
        if (!s && this.uU) {
            throw new AssertionError();
        }
        if (!s && string == null) {
            throw new AssertionError();
        }
        List list = this.iv();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            if (!((gxg)list.get((int)i2)).Name.equals(string)) continue;
            return i2;
        }
        return -1;
    }

    public final dvn iw() {
        if (!s && this.uU) {
            throw new AssertionError();
        }
        return this.ix();
    }

    protected dvn ix() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    protected List iy() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected final iie iz() {
        if (!s && this.uU) {
            throw new AssertionError();
        }
        return this.ix();
    }

    @Override
    public final boolean a(hdu hdu2) {
        if (hdu2 instanceof mm) {
            return this.a((mm)hdu2);
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    public boolean a(mm mm2) {
        List list = this.iv();
        List list2 = mm2.iv();
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); ++i2) {
            chz chz2 = ((gxg)list2.get((int)i2)).bkK;
            if (((gxg)list.get((int)i2)).bkK.b(chz2)) continue;
            return false;
        }
        return true;
    }

    static {
        s = !dvn.class.desiredAssertionStatus();
        uT = new mm();
    }
}

