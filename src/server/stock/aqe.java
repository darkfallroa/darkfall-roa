// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Array;
import spenefett.util.SFPersistence;

public class aqe
extends SFPersistence {
    public final lkq aOD;

    public aqe(lkq lkq2) {
        assert (lkq2 != null);
        this.aOD = lkq2;
    }

    @Override
    protected Object onPersistObject(String string, Object objectArray, Class clazz) {
        String string2;
        assert (eoq.ij(string));
        assert (!clazz.isAssignableFrom(djv.class));
        lkq lkq2 = this.cw(string);
        if (lkq2 == null) {
            return objectArray;
        }
        if (this.aOD.size() == 0) {
            return null;
        }
        if (objectArray == null) {
            try {
                objectArray = clazz.newInstance();
            }
            catch (Exception exception) {
                assert (false);
                return null;
            }
        }
        if (clazz.isArray()) {
            assert (false);
            Class<?> clazz2 = clazz.getComponentType();
            Object[] objectArray2 = objectArray;
            int n2 = objectArray2.length;
            aqe aqe2 = new aqe(lkq2);
            if ((n2 = aqe2.persist("Count", n2)) != objectArray2.length) {
                Object[] objectArray3 = objectArray2;
                objectArray = objectArray2 = (Object[])Array.newInstance(clazz2, n2);
                int n3 = Math.min(n2, objectArray2.length);
                for (int i2 = 0; i2 < n3; ++i2) {
                    objectArray2[i2] = objectArray3[i2];
                }
            }
            for (int i3 = 0; i3 < n2; ++i3) {
                objectArray2[i3] = ((SFPersistence)aqe2).onPersistObject("Element" + i3, objectArray2[i3], clazz2);
            }
            return objectArray;
        }
        if (lkq2.size() == 0) {
            string2 = null;
        } else {
            lkq lkq3 = (lkq)lkq2.get(0);
            if (lkq2.size() != 1) {
                throw new Error("\"" + string + "\"/\"" + lkq3.bD + "\" is not a name-value pair because value has children!");
            }
            if (lkq3.size() != 0) {
                throw new Error("\"" + string + "\"/\"" + lkq3.bD + "\" is not a name-value pair because value has siblings!");
            }
            string2 = lkq3.bD;
        }
        if (objectArray instanceof String) {
            objectArray = string2;
        } else if (objectArray instanceof Boolean) {
            objectArray = Boolean.valueOf(string2);
        } else if (objectArray instanceof Integer) {
            objectArray = Integer.valueOf(string2);
        } else if (objectArray instanceof Long) {
            objectArray = Long.valueOf(string2);
        } else if (objectArray instanceof Float) {
            objectArray = Float.valueOf(string2);
        } else if (objectArray instanceof Double) {
            objectArray = Double.valueOf(string2);
        } else if (objectArray instanceof Enum) {
            objectArray = this.b(objectArray, string2);
        } else {
            assert (false);
            return null;
        }
        return objectArray;
    }

    @Override
    protected SFPersistence onNewScope(String string) {
        assert (eoq.ij(string));
        lkq lkq2 = this.cw(string);
        if (lkq2 == null) {
            lkq2 = new lkq(string);
            this.aOD.add(lkq2);
        }
        return new aqe(lkq2);
    }

    @Override
    protected boolean onIsReading() {
        return true;
    }

    public String toString() {
        return null;
    }

    private Object b(Object object, String string) {
        Enum enum_ = (Enum)object;
        Class clazz = enum_.getDeclaringClass();
        return Enum.valueOf(clazz, string);
    }

    private lkq cw(String string) {
        for (lkq lkq2 : this.aOD) {
            if (!lkq2.bD.equals(string)) continue;
            return lkq2;
        }
        return null;
    }
}

