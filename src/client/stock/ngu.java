// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Queue;

public class ngu
extends AbstractSequentialList
implements Serializable,
Cloneable,
Queue {
    transient ngv btgp = new ngv(null, null, null);
    transient int Size = 0;
    private ngw btgq = null;
    private ngw btgr = null;
    private static final long btgs = 876323262645176354L;

    public ngu() {
        this.btgp.btgv = this.btgp.btgw = this.btgp;
    }

    public ngu(Collection collection) {
        this();
        this.addAll(collection);
    }

    public Object getFirst() {
        if (this.Size == 0) {
            throw new NoSuchElementException();
        }
        return this.btgp.btgv.btgu;
    }

    public Object getLast() {
        if (this.Size == 0) {
            throw new NoSuchElementException();
        }
        return this.btgp.btgw.btgu;
    }

    public Object removeFirst() {
        return this.aaa(this.btgp.btgv);
    }

    public Object removeLast() {
        return this.aaa(this.btgp.btgw);
    }

    public void addFirst(Object object) {
        this.aaa(object, this.btgp.btgv);
    }

    public void addLast(Object object) {
        this.aaa(object, this.btgp);
    }

    @Override
    public boolean contains(Object object) {
        return this.indexOf(object) != -1;
    }

    @Override
    public int size() {
        return this.Size;
    }

    @Override
    public boolean add(Object object) {
        this.aaa(object, this.btgp);
        return true;
    }

    @Override
    public boolean remove(Object object) {
        if (object == null) {
            ngv ngv2 = this.btgp.btgv;
            while (ngv2 != this.btgp) {
                if (ngv2.btgu == null) {
                    this.aaa(ngv2);
                    return true;
                }
                ngv2 = ngv2.btgv;
            }
        } else {
            ngv ngv3 = this.btgp.btgv;
            while (ngv3 != this.btgp) {
                if (object.equals(ngv3.btgu)) {
                    this.aaa(ngv3);
                    return true;
                }
                ngv3 = ngv3.btgv;
            }
        }
        return false;
    }

    @Override
    public boolean addAll(Collection collection) {
        return this.addAll(this.Size, collection);
    }

    @Override
    public boolean addAll(int n, Collection collection) {
        if (n < 0 || n > this.Size) {
            throw new IndexOutOfBoundsException("Index: " + n + ", Size: " + this.Size);
        }
        Object[] objectArray = collection.toArray();
        int n2 = objectArray.length;
        if (n2 == 0) {
            return false;
        }
        ngv ngv2 = n == this.Size ? this.btgp : this.dxf(n);
        ngv ngv3 = ngv2.btgw;
        for (int i = 0; i < n2; ++i) {
            ngv ngv4;
            ngv3.btgv = ngv4 = new ngv(objectArray[i], ngv2, ngv3);
            ngv3 = ngv4;
        }
        ngv2.btgw = ngv3;
        this.Size += n2;
        return true;
    }

    @Override
    public void clear() {
        assert (this.btgq == null);
        ngv ngv2 = this.btgp.btgv;
        while (ngv2 != this.btgp) {
            ngv ngv3 = ngv2.btgv;
            ngv2.btgw = null;
            ngv2.btgv = null;
            ngv2.btgu = null;
            ngv2 = ngv3;
        }
        this.btgp.btgv = this.btgp.btgw = this.btgp;
        this.Size = 0;
    }

    @Override
    public Object get(int n) {
        return this.dxf((int)n).btgu;
    }

    @Override
    public Object set(int n, Object object) {
        ngv ngv2 = this.dxf(n);
        Object object2 = ngv2.btgu;
        ngv2.btgu = object;
        return object2;
    }

    @Override
    public void add(int n, Object object) {
        this.aaa(object, n == this.Size ? this.btgp : this.dxf(n));
    }

    @Override
    public Object remove(int n) {
        return this.aaa(this.dxf(n));
    }

    private ngv dxf(int n) {
        if (n < 0 || n >= this.Size) {
            throw new IndexOutOfBoundsException("Index: " + n + ", Size: " + this.Size);
        }
        ngv ngv2 = this.btgp;
        if (n < this.Size >> 1) {
            for (int i = 0; i <= n; ++i) {
                ngv2 = ngv2.btgv;
            }
        } else {
            for (int i = this.Size; i > n; --i) {
                ngv2 = ngv2.btgw;
            }
        }
        return ngv2;
    }

    @Override
    public int indexOf(Object object) {
        int n = 0;
        if (object == null) {
            ngv ngv2 = this.btgp.btgv;
            while (ngv2 != this.btgp) {
                if (ngv2.btgu == null) {
                    return n;
                }
                ++n;
                ngv2 = ngv2.btgv;
            }
        } else {
            ngv ngv3 = this.btgp.btgv;
            while (ngv3 != this.btgp) {
                if (object.equals(ngv3.btgu)) {
                    return n;
                }
                ++n;
                ngv3 = ngv3.btgv;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object object) {
        int n = this.Size;
        if (object == null) {
            ngv ngv2 = this.btgp.btgw;
            while (ngv2 != this.btgp) {
                --n;
                if (ngv2.btgu == null) {
                    return n;
                }
                ngv2 = ngv2.btgw;
            }
        } else {
            ngv ngv3 = this.btgp.btgw;
            while (ngv3 != this.btgp) {
                --n;
                if (object.equals(ngv3.btgu)) {
                    return n;
                }
                ngv3 = ngv3.btgw;
            }
        }
        return -1;
    }

    public Object peek() {
        if (this.Size == 0) {
            return null;
        }
        return this.getFirst();
    }

    public Object element() {
        return this.getFirst();
    }

    public Object poll() {
        if (this.Size == 0) {
            return null;
        }
        return this.removeFirst();
    }

    public Object remove() {
        return this.removeFirst();
    }

    public boolean offer(Object object) {
        return this.add(object);
    }

    private boolean aaa(ngw ngw2) {
        ngw ngw3 = this.btgq;
        while (ngw3 != null) {
            if (ngw3 == ngw2) {
                return true;
            }
            ngw3 = ngw3.btgx;
        }
        return false;
    }

    private boolean sgc() {
        ngw ngw2 = this.btgq;
        while (ngw2 != null) {
            if (ngw2 == this.btgq ? !btgt && ngw2.btgy != null : !btgt && ngw2.btgy.btgx != ngw2) {
                throw new AssertionError();
            }
            if (ngw2 == this.btgr ? !btgt && ngw2.btgx != null : !btgt && ngw2.btgx.btgy != ngw2) {
                throw new AssertionError();
            }
            ngw2 = ngw2.btgx;
        }
        return true;
    }

    void aab(ngw ngw2) {
        assert (!this.aaa(ngw2));
        ngw2.btgy = null;
        if (this.btgq != null) {
            this.btgq.btgy = ngw2;
        }
        ngw2.btgx = this.btgq;
        this.btgq = ngw2;
        if (this.btgr == null) {
            this.btgr = ngw2;
        }
        assert (this.sgc());
        assert (this.aaa(ngw2));
    }

    void aac(ngw ngw2) {
        assert (this.aaa(ngw2));
        if (ngw2.btgx == null) {
            assert (this.btgr == ngw2);
            this.btgr = ngw2.btgy;
        } else {
            assert (this.btgr != ngw2);
            ngw2.btgx.btgy = ngw2.btgy;
        }
        if (ngw2.btgy == null) {
            assert (this.btgq == ngw2);
            this.btgq = ngw2.btgx;
        } else {
            assert (this.btgq != ngw2);
            ngw2.btgy.btgx = ngw2.btgx;
        }
        assert (this.sgc());
        assert (!this.aaa(ngw2));
    }

    public void finalize() {
        assert (this.btgq == null);
    }

    @Override
    public ListIterator listIterator(int n) {
        assert (n == 0);
        return new ngw(this);
    }

    private ngv aaa(Object object, ngv ngv2) {
        ngv ngv3;
        ngv3.btgw.btgv = ngv3 = new ngv(object, ngv2, ngv2.btgw);
        ngv3.btgv.btgw = ngv3;
        ++this.Size;
        return ngv3;
    }

    private Object aaa(ngv ngv2) {
        if (ngv2 == this.btgp) {
            throw new NoSuchElementException();
        }
        Object object = this.btgq;
        while (object != null) {
            ((ngw)object).aab(ngv2);
            object = ((ngw)object).btgx;
        }
        object = ngv2.btgu;
        ngv2.btgw.btgv = ngv2.btgv;
        ngv2.btgv.btgw = ngv2.btgw;
        ngv2.btgw = null;
        ngv2.btgv = null;
        ngv2.btgu = null;
        --this.Size;
        return object;
    }

    public Object clone() {
        ngu ngu2 = null;
        try {
            ngu2 = (ngu)super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new InternalError();
        }
        ngu2.btgp.btgv = ngu2.btgp.btgw = (ngu2.btgp = new ngv(null, null, null));
        ngu2.Size = 0;
        ngv ngv2 = this.btgp.btgv;
        while (ngv2 != this.btgp) {
            ngu2.add(ngv2.btgu);
            ngv2 = ngv2.btgv;
        }
        return ngu2;
    }

    @Override
    public Object[] toArray() {
        Object[] objectArray = new Object[this.Size];
        int n = 0;
        ngv ngv2 = this.btgp.btgv;
        while (ngv2 != this.btgp) {
            objectArray[n++] = ngv2.btgu;
            ngv2 = ngv2.btgv;
        }
        return objectArray;
    }

    @Override
    public Object[] toArray(Object[] objectArray) {
        if (objectArray.length < this.Size) {
            objectArray = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), this.Size);
        }
        int n = 0;
        Object[] objectArray2 = objectArray;
        ngv ngv2 = this.btgp.btgv;
        while (ngv2 != this.btgp) {
            objectArray2[n++] = ngv2.btgu;
            ngv2 = ngv2.btgv;
        }
        if (objectArray.length > this.Size) {
            objectArray[this.Size] = null;
        }
        return objectArray;
    }

    private void aaa(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.Size);
        ngv ngv2 = this.btgp.btgv;
        while (ngv2 != this.btgp) {
            objectOutputStream.writeObject(ngv2.btgu);
            ngv2 = ngv2.btgv;
        }
    }

    private void aaa(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int n = objectInputStream.readInt();
        this.btgp.btgv = this.btgp.btgw = (this.btgp = new ngv(null, null, null));
        for (int i = 0; i < n; ++i) {
            this.aaa(objectInputStream.readObject(), this.btgp);
        }
    }
}

