// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;

public class nld {
    private Object[] btzy;
    private final int btzz;
    private Class buaa;

    public nld(int n) {
        this.btzz = n;
        this.btzy = new Object[n];
    }

    public nld(int n, Class clazz) {
        this.btzz = n;
        this.btzy = new Object[n];
        this.buaa = clazz;
    }

    public nld(Object ... objectArray) {
        this.btzz = objectArray.length;
        this.btzy = objectArray;
        this.buaa = objectArray.getClass().getComponentType();
    }

    public nld(nld nld2) {
        this.btzz = nld2.size();
        this.btzy = this.aho(nld2.slx());
        this.buaa = nld2.sly();
    }

    private nld(Class clazz, Object ... objectArray) {
        this.btzz = objectArray.length;
        this.btzy = objectArray;
        this.buaa = clazz;
    }

    public boolean acl(Object object) {
        return object instanceof nld ? Arrays.deepEquals(this.btzy, ((nld)object).slx()) : false;
    }

    public Object get(int n) {
        return this.btzy[n];
    }

    public Object[] slx() {
        return this.btzy;
    }

    public Class sly() {
        return this.buaa;
    }

    public boolean aae(Object object, int n) {
        if (n < 0 || n >= this.btzz) {
            return false;
        }
        if (object != null) {
            try {
                this.buaa.cast(object);
            }
            catch (ClassCastException classCastException) {
                return false;
            }
        }
        if (this.acm(object)) {
            return false;
        }
        this.btzy[n] = object;
        return true;
    }

    public void aaf(Class clazz) {
        this.buaa = clazz;
        for (int i = 0; i < this.btzy.length; ++i) {
            if (this.aae(this.btzy[i], i)) continue;
            this.btzy[i] = null;
        }
    }

    public int size() {
        return this.btzz;
    }

    public nld dyl(int n) {
        if (n > this.btzz || n < 0) {
            return null;
        }
        List<Object> list = Arrays.asList(this.btzy);
        list = list.subList(n, this.btzz);
        return new nld(this.buaa, new Object[]{list.toArray()});
    }

    public nld aka(int n, int n2) {
        if (n >= n2 || n < 0 || n2 > this.btzz) {
            return null;
        }
        List<Object> list = Arrays.asList(this.btzy);
        list = list.subList(n, n2);
        return new nld(this.buaa, new Object[]{list.toArray()});
    }

    public String toString() {
        return super.toString();
    }

    private boolean acm(Object object) {
        if (object instanceof nld) {
            if (!this.equals(object)) {
                return this.acm(((nld)object).slx());
            }
            return true;
        }
        if (object instanceof Object[]) {
            Object[] objectArray = (Object[])object;
            int n = 0;
            while (!this.acm(objectArray[n])) {
                if (++n < objectArray.length) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    private Object[] aho(Object[] objectArray) {
        Object[] objectArray2 = new Object[objectArray.length];
        for (int i = 0; i < objectArray.length; ++i) {
            Object object = objectArray[i];
            objectArray2[i] = object instanceof Object[] ? this.aho((Object[])object) : object;
        }
        return objectArray2;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + Arrays.hashCode(this.btzy);
        n2 = 31 * n2 + this.btzz;
        return n2;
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
        if (!Arrays.equals(this.btzy, ((nld)object).btzy)) {
            return false;
        }
        return this.btzz == ((nld)object).btzz;
    }
}

