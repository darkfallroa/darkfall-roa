// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;

public class cgu {
    private Object[] dDO;
    private final int Size;
    private Class dDP;

    public cgu(int n2) {
        this.Size = n2;
        this.dDO = new Object[n2];
    }

    public cgu(int n2, Class clazz) {
        this.Size = n2;
        this.dDO = new Object[n2];
        this.dDP = clazz;
    }

    public cgu(Object ... objectArray) {
        this.Size = objectArray.length;
        this.dDO = objectArray;
        this.dDP = objectArray.getClass().getComponentType();
    }

    public cgu(cgu cgu2) {
        this.Size = cgu2.size();
        this.dDO = this.n(cgu2.adR());
        this.dDP = cgu2.getType();
    }

    private cgu(Class clazz, Object ... objectArray) {
        this.Size = objectArray.length;
        this.dDO = objectArray;
        this.dDP = clazz;
    }

    public boolean E(Object object) {
        return object instanceof cgu ? Arrays.deepEquals(this.dDO, ((cgu)object).adR()) : false;
    }

    public Object get(int n2) {
        return this.dDO[n2];
    }

    public Object[] adR() {
        return this.dDO;
    }

    public Class getType() {
        return this.dDP;
    }

    public boolean c(Object object, int n2) {
        if (n2 < 0 || n2 >= this.Size) {
            return false;
        }
        if (object != null) {
            try {
                this.dDP.cast(object);
            }
            catch (ClassCastException classCastException) {
                return false;
            }
        }
        if (this.F(object)) {
            return false;
        }
        this.dDO[n2] = object;
        return true;
    }

    public void setType(Class clazz) {
        this.dDP = clazz;
        for (int i2 = 0; i2 < this.dDO.length; ++i2) {
            if (this.c(this.dDO[i2], i2)) continue;
            this.dDO[i2] = null;
        }
    }

    public int size() {
        return this.Size;
    }

    public cgu lt(int n2) {
        if (n2 > this.Size || n2 < 0) {
            return null;
        }
        List<Object> list = Arrays.asList(this.dDO);
        list = list.subList(n2, this.Size);
        return new cgu(this.dDP, new Object[]{list.toArray()});
    }

    public cgu ae(int n2, int n3) {
        if (n2 >= n3 || n2 < 0 || n3 > this.Size) {
            return null;
        }
        List<Object> list = Arrays.asList(this.dDO);
        list = list.subList(n2, n3);
        return new cgu(this.dDP, new Object[]{list.toArray()});
    }

    public String toString() {
        return super.toString();
    }

    private boolean F(Object object) {
        if (object instanceof cgu) {
            if (!this.equals(object)) {
                return this.F(((cgu)object).adR());
            }
            return true;
        }
        if (object instanceof Object[]) {
            Object[] objectArray = (Object[])object;
            int n2 = 0;
            while (!this.F(objectArray[n2])) {
                if (++n2 < objectArray.length) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    private Object[] n(Object[] objectArray) {
        Object[] objectArray2 = new Object[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            Object object = objectArray[i2];
            objectArray2[i2] = object instanceof Object[] ? this.n((Object[])object) : object;
        }
        return objectArray2;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + Arrays.hashCode(this.dDO);
        n3 = 31 * n3 + this.Size;
        return n3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        if (!Arrays.equals(this.dDO, ((cgu)object).dDO)) {
            return false;
        }
        return this.Size == ((cgu)object).Size;
    }
}

