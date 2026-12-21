// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public abstract class ezp {
    public static final int fSS = 0;
    public static final int fST = 1;
    public static final int fSU = 2;
    public static final int fSV = 3;
    private int kq;
    private String Name;
    private boolean fSW;
    private Object gc;
    private Class fSX;
    private hbe LG;
    public final SFPlayerAccessLevelType fSY;

    public ezp(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, boolean bl2, Object object, Class clazz, hbe hbe2) {
        assert (object == null || object.getClass() == clazz);
        this.kq = n2;
        this.Name = string;
        this.fSW = bl2;
        this.gc = object;
        this.fSX = clazz;
        this.LG = hbe2;
        this.fSY = sFPlayerAccessLevelType;
    }

    public final int Br() {
        return this.kq;
    }

    public final String getPropertyName() {
        return this.Name;
    }

    public final hbe aLc() {
        return this.LG;
    }

    public final boolean aLd() {
        return this.fSW;
    }

    public final Class aLe() {
        return this.fSX;
    }

    public final Object getDefaultValue() {
        if (this.gc == null) {
            return null;
        }
        return this.X(this.gc);
    }

    public final int W(Object object) {
        return this.Y(object);
    }

    public final String se(int n2) {
        return this.sf(n2);
    }

    public final Object iI(String string) {
        Object object = this.ep(string);
        assert (object == null || object.getClass() == this.fSX);
        return object;
    }

    public final enm aLf() {
        return this.VJ();
    }

    public final Object X(Object object) {
        assert (object == null || object.getClass() == this.fSX);
        if (object == null) {
            return null;
        }
        Object object2 = this.B(object);
        assert (this.fSX.isInstance(object2));
        return object2;
    }

    public final boolean aLg() {
        return this.VK();
    }

    public final Object g(Object object, Object object2) {
        assert (this.aLg());
        assert (object == null || object.getClass() == this.fSX);
        assert (object2 == null || object2.getClass() == this.fSX);
        if (object == null && object2 == null) {
            return null;
        }
        Object object3 = object == null ? this.B(object2) : (object2 == null ? this.B(object) : this.d(object, object2));
        assert (object3.getClass() == this.fSX);
        return object3;
    }

    public final boolean aLh() {
        return this.VL();
    }

    public final Object b(Object object, Object object2, float f2) {
        assert (this.aLh());
        assert (object == null || object.getClass() == this.fSX);
        assert (object2 == null || object2.getClass() == this.fSX);
        if (object == null && object2 == null) {
            return null;
        }
        if (object == null) {
            return object2;
        }
        if (object2 == null) {
            return object;
        }
        Object object3 = this.a(object, object2, f2);
        assert (object3.getClass() == this.fSX);
        return object3;
    }

    public final boolean aLi() {
        return this.aed();
    }

    public final Object b(Object[] objectArray, float[] fArray) {
        assert (this.aLi());
        assert (this.a(objectArray, this.fSX));
        assert (objectArray.length == fArray.length);
        assert (objectArray.length == 3 || objectArray.length == 4);
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            if (objectArray[i2] != null) continue;
            return null;
        }
        Object object = this.a(objectArray, fArray);
        assert (object == null || object.getClass() == this.fSX);
        return object;
    }

    public final boolean aLj() {
        return this.aLk();
    }

    public final Object X(Object[] objectArray) {
        assert (this.aLj());
        assert (this.a(objectArray, this.fSX));
        assert (objectArray.length == 3 || objectArray.length == 4);
        Object object = this.Y(objectArray);
        assert (object.getClass() == this.fSX);
        return object;
    }

    protected int Y(Object object) {
        if (object == null) {
            if (!this.fSW) {
                return 1;
            }
        } else if (!this.fSX.isInstance(object)) {
            return 2;
        }
        return 0;
    }

    protected String sf(int n2) {
        switch (n2) {
            case 0: {
                return "VALIDITY_OK";
            }
            case 2: {
                return "VALIDITY_WRONG_CLASS";
            }
        }
        assert (false) : n2;
        return "VALIDITY_UNKNOWN";
    }

    protected abstract Object ep(String var1);

    public abstract hbe A(Object var1);

    protected abstract enm VJ();

    protected abstract Object B(Object var1);

    protected boolean VK() {
        return false;
    }

    protected Object d(Object object, Object object2) {
        assert (false);
        return null;
    }

    protected boolean VL() {
        return false;
    }

    protected Object a(Object object, Object object2, float f2) {
        assert (false);
        return null;
    }

    protected boolean aed() {
        return false;
    }

    protected Object a(Object[] objectArray, float[] fArray) {
        assert (false);
        return null;
    }

    protected boolean aLk() {
        return false;
    }

    protected Object Y(Object[] objectArray) {
        assert (false);
        return null;
    }

    private boolean a(Object[] objectArray, Class clazz) {
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            if (objectArray[i2] == null || objectArray[i2].getClass() == clazz) continue;
            return false;
        }
        return true;
    }
}

