// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class fxk {
    final gct eqI;
    public final cyl gYp;
    public long gYq;
    private int[] gYr = null;
    private int[] gYs = null;
    public int[] gYt = null;
    public boolean gYu = false;
    private boolean gYv = false;
    private static Set gYw = kvs.cgK();

    private void aYe() {
        glu glu2 = this.gYp.alU();
    }

    fxk(gct gct2, cyl cyl2, boolean bl2, Collection collection, Collection collection2, long l2) {
        this.eqI = gct2;
        this.gYp = cyl2;
        if (collection != null && !collection.isEmpty()) {
            this.gYr = fxk.a(this.gYr, collection);
        }
        if (collection2 != null && !collection2.isEmpty()) {
            this.gYs = fxk.a(this.gYs, collection2);
        }
        this.gYv = bl2;
        this.gYq = l2;
    }

    fxk(gct gct2, cyl cyl2) {
        this.eqI = gct2;
        this.gYp = cyl2;
        this.gYq = 0L;
    }

    private static int[] a(int[] nArray, int n2) {
        if (nArray == null) {
            return null;
        }
        int n3 = Arrays.binarySearch(nArray, n2);
        if (n3 < 0) {
            return nArray;
        }
        if (nArray.length == 1) {
            return null;
        }
        int[] nArray2 = new int[nArray.length - 1];
        int n4 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (i2 == n3) continue;
            nArray2[n4++] = nArray[i2];
        }
        return nArray2;
    }

    private static int[] a(int[] nArray, int[] nArray2) {
        if (nArray == null) {
            nArray = (int[])nArray2.clone();
        } else {
            int n2;
            gYw.clear();
            int n3 = nArray2.length;
            for (n2 = 0; n2 < n3; ++n2) {
                gYw.add(nArray2[n2]);
            }
            n3 = nArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                gYw.add(nArray[n2]);
            }
            nArray = new int[gYw.size()];
            n2 = 0;
            for (Integer n4 : gYw) {
                nArray[n2++] = n4;
            }
        }
        return nArray;
    }

    private static int[] a(int[] nArray, Collection collection) {
        int n2;
        if (collection.isEmpty()) {
            return nArray;
        }
        gYw.clear();
        gYw.addAll(collection);
        if (nArray != null) {
            int n3 = nArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                gYw.add(nArray[n2]);
            }
        }
        nArray = new int[gYw.size()];
        n2 = 0;
        for (Integer n4 : gYw) {
            nArray[n2++] = n4;
        }
        return nArray;
    }

    public void B(int[] nArray) {
        this.gYs = fxk.a(this.gYs, nArray);
    }

    public void uM(int n2) {
        this.B(new int[]{n2});
    }

    public void i(Collection collection) {
        this.gYs = fxk.a(this.gYs, collection);
    }

    public void C(int[] nArray) {
        this.gYr = fxk.a(this.gYr, nArray);
    }

    public void uN(int n2) {
        this.C(new int[]{n2});
    }

    public void j(Collection collection) {
        this.gYr = fxk.a(this.gYr, collection);
    }

    public boolean uO(int n2) {
        if (!this.aYf()) {
            return false;
        }
        int n3 = this.gYt.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.gYt[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public void uP(int n2) {
        this.gYt = fxk.a(this.gYt, new int[]{n2});
    }

    public void k(Collection collection) {
        if (!this.aYf() || collection.isEmpty()) {
            return;
        }
        Iterator iterator = collection.iterator();
        while (iterator.hasNext()) {
            enm enm2 = (enm)iterator.next();
            if (Arrays.binarySearch(this.gYt, enm2.tj) < 0) continue;
            iterator.remove();
        }
    }

    public boolean aYf() {
        return this.gYt != null && this.gYt.length > 0;
    }

    public void uQ(int n2) {
        this.gYt = fxk.a(this.gYt, n2);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[StateObject=");
        stringBuilder.append(this.eqI.getGUID());
        stringBuilder.append("(");
        stringBuilder.append(kiv.hC(this.eqI.getObjectType()));
        stringBuilder.append(")");
        stringBuilder.append(", Subscriber=");
        stringBuilder.append(this.gYp.GUID);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public boolean aYg() {
        return this.gYv;
    }

    public void jn(boolean bl2) {
        this.gYv = bl2;
    }

    private int[] n(Set set) {
        int[] nArray = new int[set.size()];
        int n2 = 0;
        for (Integer n3 : set) {
            nArray[n2++] = n3;
        }
        return nArray;
    }

    public int[] aYh() {
        return this.gYr;
    }

    public int[] aYi() {
        return this.gYs;
    }
}

