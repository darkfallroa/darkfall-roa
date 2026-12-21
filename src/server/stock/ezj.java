// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class ezj
extends gpg {
    private Object fJw;

    public ezj(aqy aqy2, Object object) {
        super(aqy2, new ArrayList());
        assert (object != null);
        assert (object.getClass().isArray());
        assert (this.aKY().aPV.isInstance(object));
        assert (this.aKY().BS().isAssignableFrom(object.getClass().getComponentType()));
        this.fJw = object;
        int n2 = Array.getLength(object);
        chz chz2 = this.aKY().aPW;
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object2 = Array.get(object, i2);
            iya iya2 = object2 == null ? null : (chz2 instanceof hze ? ((hze)((Object)chz2)).a(this, i2) : (chz2 instanceof dvt ? ((dvt)((Object)chz2)).m(Array.get(object, i2)) : chz2.aeg()));
            this.b(i2, iya2);
        }
    }

    public final aqy aKY() {
        return (aqy)this.bhD();
    }

    public final void notifyChanged() {
        super.bLH();
    }

    public final Object getObject(int n2) {
        return Array.get(this.fJw, n2);
    }

    public final void setObject(int n2, Object object) {
        Array.set(this.fJw, n2, object);
    }

    public final boolean getBoolean(int n2) {
        return Array.getBoolean(this.fJw, n2);
    }

    public final void setBoolean(int n2, boolean bl2) {
        Array.setBoolean(this.fJw, n2, bl2);
    }

    public final int getInteger(int n2) {
        return Array.getInt(this.fJw, n2);
    }

    public final void aR(int n2, int n3) {
        Array.setInt(this.fJw, n2, n3);
    }

    public final float getFloat(int n2) {
        return Array.getFloat(this.fJw, n2);
    }

    public final void setFloat(int n2, float f2) {
        Array.setFloat(this.fJw, n2, f2);
    }

    public final long getLong(int n2) {
        return Array.getLong(this.fJw, n2);
    }

    public final void setLong(int n2, long l2) {
        Array.setLong(this.fJw, n2, l2);
    }

    public final double getDouble(int n2) {
        return Array.getDouble(this.fJw, n2);
    }

    public final void setDouble(int n2, double d2) {
        Array.setDouble(this.fJw, n2, d2);
    }

    @Override
    protected boolean a(iie iie2) {
        gpg gpg2 = (gpg)iie2;
        List list = gpg2.bEQ();
        int n2 = list.size();
        if (Array.getLength(this.fJw) != n2) {
            Object object = Array.newInstance(this.fJw.getClass().getComponentType(), n2);
            System.arraycopy(this.fJw, 0, object, 0, Math.min(Array.getLength(this.fJw), n2));
            this.fJw = object;
        }
        return super.a(iie2);
    }
}

