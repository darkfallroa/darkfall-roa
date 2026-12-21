// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Array;
import spenefett.util.SFPersistence;

public class nic
extends SFPersistence {
    public final nkg btjq;

    public nic(nkg nkg2) {
        assert (nkg2 != null);
        this.btjq = nkg2;
    }

    @Override
    public Object onPersistObject(String string, Object objectArray, Class clazz) {
        String string2;
        assert (nle.btf(string));
        assert (!clazz.isAssignableFrom(ndu.class));
        nkg nkg2 = this.bru(string);
        if (nkg2 == null) {
            return objectArray;
        }
        if (this.btjq.size() == 0) {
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
            int n = objectArray2.length;
            nic nic2 = new nic(nkg2);
            if ((n = nic2.persist("Count", n)) != objectArray2.length) {
                Object[] objectArray3 = objectArray2;
                objectArray = objectArray2 = (Object[])Array.newInstance(clazz2, n);
                int n2 = Math.min(n, objectArray2.length);
                for (int i = 0; i < n2; ++i) {
                    objectArray2[i] = objectArray3[i];
                }
            }
            for (int i = 0; i < n; ++i) {
                objectArray2[i] = ((SFPersistence)nic2).onPersistObject("Element" + i, objectArray2[i], clazz2);
            }
            return objectArray;
        }
        if (nkg2.size() == 0) {
            string2 = null;
        } else {
            nkg nkg3 = (nkg)nkg2.get(0);
            if (nkg2.size() != 1) {
                throw new Error("\"" + string + "\"/\"" + nkg3.btxs + "\" is not a name-value pair because value has children!");
            }
            if (nkg3.size() != 0) {
                throw new Error("\"" + string + "\"/\"" + nkg3.btxs + "\" is not a name-value pair because value has siblings!");
            }
            string2 = nkg3.btxs;
        }
        if (objectArray instanceof String) {
            objectArray = string2;
        } else if (objectArray instanceof Boolean) {
            objectArray = Boolean.valueOf(string2);
        } else if (objectArray instanceof Integer) {
            try {
                objectArray = Integer.valueOf(string2);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPersistenceInputFromTreeOfTextNode", "onPersistObject() NumberFormatException: " + numberFormatException.getMessage().toString());
                return null;
            }
        } else if (objectArray instanceof Long) {
            objectArray = Long.valueOf(string2);
        } else if (objectArray instanceof Float) {
            objectArray = Float.valueOf(string2);
        } else if (objectArray instanceof Double) {
            objectArray = Double.valueOf(string2);
        } else if (objectArray instanceof Enum) {
            objectArray = this.aaf(objectArray, string2);
        } else {
            assert (false);
            return null;
        }
        return objectArray;
    }

    @Override
    public SFPersistence onNewScope(String string) {
        assert (nle.btf(string));
        nkg nkg2 = this.bru(string);
        if (nkg2 == null) {
            nkg2 = new nkg(string);
            this.btjq.add(nkg2);
        }
        return new nic(nkg2);
    }

    @Override
    public boolean onIsReading() {
        return true;
    }

    public String toString() {
        return null;
    }

    private Object aaf(Object object, String string) {
        Enum enum_ = (Enum)object;
        Class clazz = enum_.getDeclaringClass();
        return Enum.valueOf(clazz, string);
    }

    private nkg bru(String string) {
        for (nkg nkg2 : this.btjq) {
            if (!nkg2.btxs.equals(string)) continue;
            return nkg2;
        }
        return null;
    }
}

