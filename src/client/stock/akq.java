// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class akq {
    final awk ema;
    public final akh emb;
    public long emc;
    private int[] emd = null;
    private int[] eme = null;
    public int[] emf = null;
    public boolean emg = false;
    private boolean emh = false;
    private static Set emi = ner.rzu();

    private void bgr() {
        ahy ahy2 = this.emb.bgh();
    }

    akq(awk awk2, akh akh2, boolean bl, Collection collection, Collection collection2, long l) {
        this.ema = awk2;
        this.emb = akh2;
        if (collection != null && !collection.isEmpty()) {
            this.emd = akq.aaa(this.emd, collection);
        }
        if (collection2 != null && !collection2.isEmpty()) {
            this.eme = akq.aaa(this.eme, collection2);
        }
        this.emh = bl;
        this.emc = l;
    }

    akq(awk awk2, akh akh2) {
        this.ema = awk2;
        this.emb = akh2;
        this.emc = 0L;
    }

    private static int[] aaa(int[] nArray, int n) {
        if (nArray == null) {
            return null;
        }
        int n2 = Arrays.binarySearch(nArray, n);
        if (n2 < 0) {
            return nArray;
        }
        if (nArray.length == 1) {
            return null;
        }
        int[] nArray2 = new int[nArray.length - 1];
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            if (i == n2) continue;
            nArray2[n3++] = nArray[i];
        }
        return nArray2;
    }

    private static int[] aaa(int[] nArray, int[] nArray2) {
        if (nArray == null) {
            nArray = (int[])nArray2.clone();
        } else {
            int n;
            emi.clear();
            int n2 = nArray2.length;
            for (n = 0; n < n2; ++n) {
                emi.add(nArray2[n]);
            }
            n2 = nArray.length;
            for (n = 0; n < n2; ++n) {
                emi.add(nArray[n]);
            }
            nArray = new int[emi.size()];
            n = 0;
            for (Integer n3 : emi) {
                nArray[n++] = n3;
            }
        }
        return nArray;
    }

    private static int[] aaa(int[] nArray, Collection collection) {
        int n;
        if (collection.isEmpty()) {
            return nArray;
        }
        emi.clear();
        emi.addAll(collection);
        if (nArray != null) {
            int n2 = nArray.length;
            for (n = 0; n < n2; ++n) {
                emi.add(nArray[n]);
            }
        }
        nArray = new int[emi.size()];
        n = 0;
        for (Integer n3 : emi) {
            nArray[n++] = n3;
        }
        return nArray;
    }

    public void aae(int[] nArray) {
        this.eme = akq.aaa(this.eme, nArray);
    }

    public void ahw(int n) {
        this.aae(new int[]{n});
    }

    public void aaa(Collection collection) {
        this.eme = akq.aaa(this.eme, collection);
    }

    public void aaf(int[] nArray) {
        this.emd = akq.aaa(this.emd, nArray);
    }

    public void ahx(int n) {
        this.aaf(new int[]{n});
    }

    public void aab(Collection collection) {
        this.emd = akq.aaa(this.emd, collection);
    }

    public boolean ahy(int n) {
        if (!this.bgs()) {
            return false;
        }
        int n2 = this.emf.length;
        for (int i = 0; i < n2; ++i) {
            if (this.emf[i] != n) continue;
            return true;
        }
        return false;
    }

    public void ahz(int n) {
        this.emf = akq.aaa(this.emf, new int[]{n});
    }

    public void aac(Collection collection) {
        if (!this.bgs() || collection.isEmpty()) {
            return;
        }
        Iterator iterator = collection.iterator();
        while (iterator.hasNext()) {
            asq asq2 = (asq)iterator.next();
            if (Arrays.binarySearch(this.emf, asq2.dhv) < 0) continue;
            iterator.remove();
        }
    }

    public boolean bgs() {
        return this.emf != null && this.emf.length > 0;
    }

    public void aia(int n) {
        this.emf = akq.aaa(this.emf, n);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[StateObject=");
        stringBuilder.append(this.ema.cci());
        stringBuilder.append("(");
        stringBuilder.append(bbi.aqq(this.ema.ccj()));
        stringBuilder.append(")");
        stringBuilder.append(", Subscriber=");
        stringBuilder.append(this.emb.eja);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public boolean bgt() {
        return this.emh;
    }

    public void adw(boolean bl) {
        this.emh = bl;
    }

    private int[] aaa(Set set2) {
        int[] nArray = new int[set2.size()];
        int n = 0;
        for (Integer n2 : set2) {
            nArray[n++] = n2;
        }
        return nArray;
    }

    public int[] bgu() {
        return this.emd;
    }

    public int[] bgv() {
        return this.eme;
    }
}

