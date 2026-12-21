// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class nky {
    private final Map btzs = new HashMap();
    private final nkw btzt = new nkw();

    public final void slr() {
        this.btzt.slp();
        this.btzs.clear();
    }

    public final void aaa(Object object, nky nky2, Object object2) {
        assert (object == null || this.abz(object)) : object;
        assert (object2 == null || nky2.abz(object2)) : object2;
        Object object3 = nky2.abw(object2);
        while (object3 != null) {
            this.aaa(object3, object, null);
            this.aaa(object3, nky2, object3);
            object3 = nky2.abx(object3);
        }
    }

    public final int sls() {
        return this.btzs.size();
    }

    public final Object slt() {
        nkz nkz2 = (nkz)this.btzt.slq();
        if (nkz2 == null) {
            return null;
        }
        return nkz2.btzv;
    }

    public final Object abw(Object object) {
        nkz nkz2;
        assert (object == null || this.abz(object)) : object;
        if (object == null) {
            nkz2 = (nkz)this.btzt.slq();
            assert (nkz2 == null || nkz2.btzp == null);
        } else {
            nkz nkz3 = this.acj(object);
            nkz2 = (nkz)nkz3.btzq;
            assert (nkz2 == null || nkz2.btzp == nkz3);
        }
        if (nkz2 == null) {
            return null;
        }
        return nkz2.btzv;
    }

    public final Object abx(Object object) {
        assert (object != null);
        assert (this.abz(object)) : object;
        nkz nkz2 = this.acj(object);
        nkz nkz3 = (nkz)nkz2.btzr;
        if (nkz3 == null) {
            return null;
        }
        assert (nkz3.btzp == nkz2.btzp);
        return nkz3.btzv;
    }

    public final Object aad(Object object, int n) {
        nkz nkz2;
        assert (object == null || this.abz(object)) : object;
        if (object == null) {
            nkz2 = (nkz)this.btzt.slq();
            assert (nkz2 == null || nkz2.btzp == null);
        } else {
            nkz nkz3 = this.acj(object);
            nkz2 = (nkz)nkz3.btzq;
            assert (nkz2 == null || nkz2.btzp == nkz3);
        }
        if (nkz2 == null) {
            return null;
        }
        for (int i = 0; i < n; ++i) {
            nkz2 = (nkz)nkz2.btzr;
            if (nkz2 != null) continue;
            return null;
        }
        return nkz2.btzv;
    }

    public final Object aby(Object object) {
        assert (object != null);
        assert (this.abz(object)) : object;
        nkz nkz2 = this.acj(object);
        nkz nkz3 = (nkz)nkz2.btzp;
        if (nkz3 == null) {
            return null;
        }
        return nkz3.btzv;
    }

    public final boolean abz(Object object) {
        assert (object != null);
        return this.aci(object) != null;
    }

    public final boolean aab(Object object, Object object2, boolean bl) {
        assert (object != null);
        nkz nkz2 = this.aci(object);
        if (nkz2 == null) {
            return false;
        }
        if (object2 == null) {
            return true;
        }
        nkz nkz3 = (nkz)nkz2.btzp;
        if (nkz3 == null) {
            return false;
        }
        if (nkz3.btzv.equals(object2)) {
            return true;
        }
        if (!bl) {
            return false;
        }
        nkz3 = (nkz)nkz3.btzp;
        while (nkz3 != null) {
            if (nkz3.btzv.equals(object2)) {
                return true;
            }
            nkz3 = (nkz)nkz3.btzp;
        }
        return false;
    }

    public final boolean aca(Object object) {
        assert (object == null || this.abz(object));
        return this.abw(object) == null;
    }

    public final int aah(Object object, Object object2) {
        assert (object == null || this.abz(object));
        assert (object2 == null || this.abz(object2) && this.aab(object, object2, true));
        if (object == null) {
            return 0;
        }
        nkz nkz2 = this.aci(object);
        nkz nkz3 = object2 == null ? null : this.aci(object2);
        int n = 0;
        while (nkz2 != null && nkz2 != nkz3) {
            nkz2 = (nkz)nkz2.btzp;
            ++n;
        }
        return n;
    }

    public final int acb(Object object) {
        assert (object != null);
        assert (this.abz(object)) : object;
        nkz nkz2 = this.aci(object);
        return this.btzt.aaa(nkz2);
    }

    public final void aaa(Object object, Object object2, Object object3) {
        assert (object != null);
        assert (!this.abz(object)) : object;
        assert (object2 == null || this.abz(object2)) : object2;
        assert (object3 == null || this.aby(object3).equals(object2)) : object3;
        nkz nkz2 = object2 == null ? null : this.acj(object2);
        nkz nkz3 = object3 == null ? null : this.acj(object3);
        nkz nkz4 = new nkz();
        nkz4.btzv = object;
        this.btzt.aaa((nkx)nkz4, nkz2, nkz3);
        this.btzs.put(object, nkz4);
    }

    public final void acc(Object object) {
        assert (object != null);
        assert (this.abz(object)) : object;
        assert (this.abw(object) == null);
        nkz nkz2 = this.acj(object);
        this.btzt.aab(nkz2);
        this.btzs.remove(object);
    }

    public final void acd(Object object) {
        Object object2;
        assert (object != null);
        assert (this.abz(object)) : object;
        while ((object2 = this.abw(object)) != null) {
            this.acd(object2);
        }
        this.acc(object);
    }

    public final void aab(Object object, Object object2, Object object3) {
        assert (object != null);
        assert (this.abz(object)) : object;
        assert (object2 == null || this.abz(object2)) : object2;
        assert (object3 == null || this.aby(object3).equals(object2)) : object3;
        nkz nkz2 = this.acj(object);
        this.btzt.aab(nkz2);
        nkz nkz3 = object2 == null ? null : this.acj(object2);
        nkz nkz4 = null;
        if (object3 != null) {
            nkz4 = this.acj(object3);
        }
        this.btzt.aaa((nkx)nkz2, nkz3, nkz4);
    }

    public final nky ace(Object object) {
        assert (object != null);
        assert (this.abz(object)) : object;
        nkz nkz2 = this.acj(object);
        nkz nkz3 = new nkz();
        nkz3.btzv = object;
        nky nky2 = new nky();
        nky2.btzt.aaa((nkx)nkz3, null, null);
        this.aaa(nkz2, nky2, nkz3);
        assert (nky2.acb(object) == this.acb(object));
        return nky2;
    }

    public final nky acf(Object object) {
        assert (object != null);
        assert (this.abz(object)) : object;
        nkz nkz2 = this.acj(object);
        this.btzt.aab(nkz2);
        this.aaa(nkz2);
        nky nky2 = new nky();
        nky2.btzt.aaa((nkx)nkz2, null, null);
        nky2.aab(nkz2);
        return nky2;
    }

    public final void aaa(nky nky2, Object object, Object object2) {
        assert (nky2 != this);
        assert (object == null || this.abz(object)) : object;
        assert (object2 == null || this.aby(object2).equals(object)) : object2;
        nkz nkz2 = (nkz)nky2.btzt.slq();
        nkz nkz3 = object == null ? null : this.acj(object);
        nkz nkz4 = null;
        if (object2 != null) {
            nkz4 = this.acj(object2);
        }
        this.btzt.aaa((nkx)nkz2, nkz3, nkz4);
        this.aab(nkz2);
    }

    public final void aai(Object object, Object object2) {
        assert (object != null);
        assert (this.abz(object)) : object;
        assert (object2 != null);
        assert (!this.abz(object2)) : object2;
        nkz nkz2 = this.acj(object);
        nkz2.btzv = object2;
        this.btzs.remove(object);
        this.btzs.put(object2, nkz2);
    }

    public final void aaa(PrintStream printStream, String string, Object object) {
        assert (false);
        Object object2 = this.abw(object);
        while (object2 != null) {
            printStream.println(string + object2.toString());
            this.aaa(printStream, string + "    ", object2);
            object2 = this.abx(object2);
        }
    }

    public final void btd(String string) {
        assert (false);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            PrintStream printStream = new PrintStream(fileOutputStream);
            this.aaa(printStream, "", null);
            fileOutputStream.close();
        }
        catch (Exception exception) {
            assert (false) : exception;
            return;
        }
    }

    public final void aaa(Object object, Comparator comparator, boolean bl) {
        nkz nkz2 = object == null ? null : this.acj(object);
        this.btzt.aaa((nkx)nkz2, new nla(comparator), bl);
    }

    public final int acg(Object object) {
        nkz nkz2 = object == null ? null : this.acj(object);
        return this.btzt.aad(nkz2);
    }

    public final ArrayList ach(Object object) {
        nkz nkz2 = object == null ? null : this.acj(object);
        ArrayList arrayList = this.btzt.aac(nkz2);
        ArrayList<Object> arrayList2 = new ArrayList<Object>(arrayList.size());
        for (int i = 0; i < arrayList.size(); ++i) {
            arrayList2.add(((nkz)arrayList.get((int)i)).btzv);
        }
        return arrayList2;
    }

    public final Object[] aac(Object object, Class clazz) {
        ArrayList arrayList = this.ach(object);
        Object[] objectArray = this.aaa(clazz, arrayList.size());
        arrayList.toArray(objectArray);
        return objectArray;
    }

    private Object[] aaa(Class clazz, int n) {
        return (Object[])Array.newInstance(clazz, n);
    }

    private nkz aci(Object object) {
        assert (object != null);
        nkz nkz2 = (nkz)this.btzs.get(object);
        assert (nkz2 == null || nkz2.btzv.equals(object)) : object;
        return nkz2;
    }

    private nkz acj(Object object) {
        if (object == null) {
            return (nkz)this.btzt.slq();
        }
        nkz nkz2 = this.aci(object);
        assert (nkz2 != null) : object;
        return nkz2;
    }

    public final void aaa(nkz nkz2) {
        assert (nkz2 != null);
        assert (this.abz(nkz2.btzv));
        nkz nkz3 = (nkz)nkz2.btzq;
        while (nkz3 != null) {
            this.aaa(nkz3);
            nkz3 = (nkz)nkz3.btzr;
        }
        this.btzs.remove(nkz2.btzv);
    }

    private void aaa(nkz nkz2, nky nky2, nkz nkz3) {
        nky2.btzs.put(nkz3.btzv, nkz3);
        nkz nkz4 = null;
        nkz nkz5 = (nkz)nkz2.btzq;
        while (nkz5 != null) {
            nkz nkz6 = new nkz();
            nkz6.btzp = nkz3;
            nkz6.btzv = nkz5.btzv;
            if (nkz4 == null) {
                assert (nkz3.btzq == null);
                nkz3.btzq = nkz6;
            } else {
                assert (nkz3.btzq != null);
                nkz4.btzr = nkz6;
            }
            this.aaa(nkz5, nky2, nkz6);
            nkz4 = nkz6;
            nkz5 = (nkz)nkz5.btzr;
        }
    }

    public final void aab(nkz nkz2) {
        assert (nkz2 != null);
        assert (!this.abz(nkz2.btzv));
        this.btzs.put(nkz2.btzv, nkz2);
        nkz nkz3 = (nkz)nkz2.btzq;
        while (nkz3 != null) {
            this.aab(nkz3);
            nkz3 = (nkz)nkz3.btzr;
        }
    }
}

