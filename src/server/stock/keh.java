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

public class keh
extends AbstractSequentialList
implements Serializable,
Cloneable,
Queue {
    private transient gnz kmV = new gnz(null, null, null);
    private transient int Size = 0;
    private hos kmW = null;
    private hos kmX = null;
    private static final long serialVersionUID = 876323262645176354L;

    public keh() {
        this.kmV.hwn = this.kmV.hwo = this.kmV;
    }

    public keh(Collection collection) {
        this();
        this.addAll(collection);
    }

    public Object getFirst() {
        if (this.Size == 0) {
            throw new NoSuchElementException();
        }
        return this.kmV.hwn.hwm;
    }

    public Object getLast() {
        if (this.Size == 0) {
            throw new NoSuchElementException();
        }
        return this.kmV.hwo.hwm;
    }

    public Object removeFirst() {
        return this.b(this.kmV.hwn);
    }

    public Object removeLast() {
        return this.b(this.kmV.hwo);
    }

    public void addFirst(Object object) {
        this.a(object, this.kmV.hwn);
    }

    public void addLast(Object object) {
        this.a(object, this.kmV);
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
        this.a(object, this.kmV);
        return true;
    }

    @Override
    public boolean remove(Object object) {
        if (object == null) {
            gnz gnz2 = this.kmV.hwn;
            while (gnz2 != this.kmV) {
                if (gnz2.hwm == null) {
                    this.b(gnz2);
                    return true;
                }
                gnz2 = gnz2.hwn;
            }
        } else {
            gnz gnz3 = this.kmV.hwn;
            while (gnz3 != this.kmV) {
                if (object.equals(gnz3.hwm)) {
                    this.b(gnz3);
                    return true;
                }
                gnz3 = gnz3.hwn;
            }
        }
        return false;
    }

    @Override
    public boolean addAll(Collection collection) {
        return this.addAll(this.Size, collection);
    }

    @Override
    public boolean addAll(int n2, Collection collection) {
        if (n2 < 0 || n2 > this.Size) {
            throw new IndexOutOfBoundsException("Index: " + n2 + ", Size: " + this.Size);
        }
        Object[] objectArray = collection.toArray();
        int n3 = objectArray.length;
        if (n3 == 0) {
            return false;
        }
        gnz gnz2 = n2 == this.Size ? this.kmV : this.GW(n2);
        gnz gnz3 = gnz2.hwo;
        for (int i2 = 0; i2 < n3; ++i2) {
            gnz gnz4;
            gnz3.hwn = gnz4 = new gnz(objectArray[i2], gnz2, gnz3);
            gnz3 = gnz4;
        }
        gnz2.hwo = gnz3;
        this.Size += n3;
        return true;
    }

    @Override
    public void clear() {
        assert (this.kmW == null);
        gnz gnz2 = this.kmV.hwn;
        while (gnz2 != this.kmV) {
            gnz gnz3 = gnz2.hwn;
            gnz2.hwo = null;
            gnz2.hwn = null;
            gnz2.hwm = null;
            gnz2 = gnz3;
        }
        this.kmV.hwn = this.kmV.hwo = this.kmV;
        this.Size = 0;
    }

    @Override
    public Object get(int n2) {
        return this.GW((int)n2).hwm;
    }

    @Override
    public Object set(int n2, Object object) {
        gnz gnz2 = this.GW(n2);
        Object object2 = gnz2.hwm;
        gnz2.hwm = object;
        return object2;
    }

    @Override
    public void add(int n2, Object object) {
        this.a(object, n2 == this.Size ? this.kmV : this.GW(n2));
    }

    @Override
    public Object remove(int n2) {
        return this.b(this.GW(n2));
    }

    private gnz GW(int n2) {
        if (n2 < 0 || n2 >= this.Size) {
            throw new IndexOutOfBoundsException("Index: " + n2 + ", Size: " + this.Size);
        }
        gnz gnz2 = this.kmV;
        if (n2 < this.Size >> 1) {
            for (int i2 = 0; i2 <= n2; ++i2) {
                gnz2 = gnz2.hwn;
            }
        } else {
            for (int i3 = this.Size; i3 > n2; --i3) {
                gnz2 = gnz2.hwo;
            }
        }
        return gnz2;
    }

    @Override
    public int indexOf(Object object) {
        int n2 = 0;
        if (object == null) {
            gnz gnz2 = this.kmV.hwn;
            while (gnz2 != this.kmV) {
                if (gnz2.hwm == null) {
                    return n2;
                }
                ++n2;
                gnz2 = gnz2.hwn;
            }
        } else {
            gnz gnz3 = this.kmV.hwn;
            while (gnz3 != this.kmV) {
                if (object.equals(gnz3.hwm)) {
                    return n2;
                }
                ++n2;
                gnz3 = gnz3.hwn;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object object) {
        int n2 = this.Size;
        if (object == null) {
            gnz gnz2 = this.kmV.hwo;
            while (gnz2 != this.kmV) {
                --n2;
                if (gnz2.hwm == null) {
                    return n2;
                }
                gnz2 = gnz2.hwo;
            }
        } else {
            gnz gnz3 = this.kmV.hwo;
            while (gnz3 != this.kmV) {
                --n2;
                if (object.equals(gnz3.hwm)) {
                    return n2;
                }
                gnz3 = gnz3.hwo;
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

    private boolean a(hos hos2) {
        hos hos3 = this.kmW;
        while (hos3 != null) {
            if (hos3 == hos2) {
                return true;
            }
            hos3 = hos3.itu;
        }
        return false;
    }

    private boolean bYu() {
        hos hos2 = this.kmW;
        while (hos2 != null) {
            if (hos2 == this.kmW ? !s && hos2.itv != null : !s && hos2.itv.itu != hos2) {
                throw new AssertionError();
            }
            if (hos2 == this.kmX ? !s && hos2.itu != null : !s && hos2.itu.itv != hos2) {
                throw new AssertionError();
            }
            hos2 = hos2.itu;
        }
        return true;
    }

    private void b(hos hos2) {
        assert (!this.a(hos2));
        hos2.itv = null;
        if (this.kmW != null) {
            this.kmW.itv = hos2;
        }
        hos2.itu = this.kmW;
        this.kmW = hos2;
        if (this.kmX == null) {
            this.kmX = hos2;
        }
        assert (this.bYu());
        assert (this.a(hos2));
    }

    private void c(hos hos2) {
        assert (this.a(hos2));
        if (hos2.itu == null) {
            assert (this.kmX == hos2);
            this.kmX = hos2.itv;
        } else {
            assert (this.kmX != hos2);
            hos2.itu.itv = hos2.itv;
        }
        if (hos2.itv == null) {
            assert (this.kmW == hos2);
            this.kmW = hos2.itu;
        } else {
            assert (this.kmW != hos2);
            hos2.itv.itu = hos2.itu;
        }
        assert (this.bYu());
        assert (!this.a(hos2));
    }

    public void finalize() {
        assert (this.kmW == null);
    }

    @Override
    public ListIterator listIterator(int n2) {
        assert (n2 == 0);
        return new hos(this);
    }

    private gnz a(Object object, gnz gnz2) {
        gnz gnz3;
        gnz3.hwo.hwn = gnz3 = new gnz(object, gnz2, gnz2.hwo);
        gnz3.hwn.hwo = gnz3;
        ++this.Size;
        return gnz3;
    }

    private Object b(gnz gnz2) {
        if (gnz2 == this.kmV) {
            throw new NoSuchElementException();
        }
        Object object = this.kmW;
        while (object != null) {
            ((hos)object).a(gnz2);
            object = ((hos)object).itu;
        }
        object = gnz2.hwm;
        gnz2.hwo.hwn = gnz2.hwn;
        gnz2.hwn.hwo = gnz2.hwo;
        gnz2.hwo = null;
        gnz2.hwn = null;
        gnz2.hwm = null;
        --this.Size;
        return object;
    }

    public Object clone() {
        keh keh2 = null;
        try {
            keh2 = (keh)super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new InternalError();
        }
        keh2.kmV.hwn = keh2.kmV.hwo = (keh2.kmV = new gnz(null, null, null));
        keh2.Size = 0;
        gnz gnz2 = this.kmV.hwn;
        while (gnz2 != this.kmV) {
            keh2.add(gnz2.hwm);
            gnz2 = gnz2.hwn;
        }
        return keh2;
    }

    @Override
    public Object[] toArray() {
        Object[] objectArray = new Object[this.Size];
        int n2 = 0;
        gnz gnz2 = this.kmV.hwn;
        while (gnz2 != this.kmV) {
            objectArray[n2++] = gnz2.hwm;
            gnz2 = gnz2.hwn;
        }
        return objectArray;
    }

    @Override
    public Object[] toArray(Object[] objectArray) {
        if (objectArray.length < this.Size) {
            objectArray = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), this.Size);
        }
        int n2 = 0;
        Object[] objectArray2 = objectArray;
        gnz gnz2 = this.kmV.hwn;
        while (gnz2 != this.kmV) {
            objectArray2[n2++] = gnz2.hwm;
            gnz2 = gnz2.hwn;
        }
        if (objectArray.length > this.Size) {
            objectArray[this.Size] = null;
        }
        return objectArray;
    }

    private void a(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.Size);
        gnz gnz2 = this.kmV.hwn;
        while (gnz2 != this.kmV) {
            objectOutputStream.writeObject(gnz2.hwm);
            gnz2 = gnz2.hwn;
        }
    }

    private void a(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int n2 = objectInputStream.readInt();
        this.kmV.hwn = this.kmV.hwo = (this.kmV = new gnz(null, null, null));
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(objectInputStream.readObject(), this.kmV);
        }
    }

    static /* synthetic */ int a(keh keh2) {
        return keh2.Size;
    }

    static /* synthetic */ gnz b(keh keh2) {
        return keh2.kmV;
    }

    static /* synthetic */ void a(keh keh2, hos hos2) {
        keh2.b(hos2);
    }

    static /* synthetic */ void b(keh keh2, hos hos2) {
        keh2.c(hos2);
    }
}

