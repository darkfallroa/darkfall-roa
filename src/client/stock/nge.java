// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import spenefett.util.SFVector3;

public class nge {
    private final float btfg;
    private HashMap btfh = new HashMap();
    private HashMap btfi = new HashMap();

    public nge(float f) {
        this.btfg = f;
    }

    public void clear() {
        this.btfh.clear();
        this.btfi.clear();
    }

    public void aaa(Object object, SFVector3 sFVector3) {
        int n = this.ajz(sFVector3);
        HashMap<Object, SFVector3> hashMap = (HashMap<Object, SFVector3>)this.btfh.get(n);
        if (hashMap == null) {
            hashMap = new HashMap<Object, SFVector3>();
            this.btfh.put(n, hashMap);
        }
        assert (!hashMap.containsKey(object));
        hashMap.put(object, sFVector3);
        assert (!this.btfi.containsKey(object));
        this.btfi.put(object, n);
    }

    public boolean remove(Object object) {
        if (this.btfi.containsKey(object)) {
            int n = (Integer)this.btfi.get(object);
            this.btfi.remove(object);
            assert (this.btfh.containsKey(n));
            ((HashMap)this.btfh.get(n)).remove(object);
            return true;
        }
        return false;
    }

    public void aab(Object object, SFVector3 sFVector3) {
        this.remove(object);
        this.aaa(object, sFVector3);
    }

    public void aaa(SFVector3 sFVector3, List list) {
        int n = (int)(sFVector3.x / this.btfg - 0.5f);
        int n2 = (int)(sFVector3.x / this.btfg + 0.5f);
        int n3 = (int)(sFVector3.y / this.btfg - 0.5f);
        int n4 = (int)(sFVector3.y / this.btfg + 0.5f);
        int n5 = (int)(sFVector3.z / this.btfg - 0.5f);
        int n6 = (int)(sFVector3.z / this.btfg + 0.5f);
        for (int i = n; i <= n2; ++i) {
            for (int j = n3; j <= n4; ++j) {
                for (int k = n5; k <= n6; ++k) {
                    this.aaa(i, j, k, sFVector3, list);
                }
            }
        }
    }

    private int ajz(SFVector3 sFVector3) {
        int n = (int)(sFVector3.x / this.btfg);
        int n2 = (int)(sFVector3.y / this.btfg);
        int n3 = (int)(sFVector3.z / this.btfg);
        return this.abh(n, n2, n3);
    }

    private int abh(int n, int n2, int n3) {
        int n4 = -1918454973;
        int n5 = -669632447;
        int n6 = -887442657;
        int n7 = -1918454973 * n + -669632447 * n2 + -887442657 * n3;
        return n7;
    }

    private void aaa(int n, int n2, int n3, SFVector3 sFVector3, List list) {
        int n4 = this.abh(n, n2, n3);
        HashMap hashMap = (HashMap)this.btfh.get(n4);
        if (hashMap == null) {
            return;
        }
        for (Object k : hashMap.keySet()) {
            SFVector3 sFVector32 = (SFVector3)hashMap.get(k);
            if (!(sFVector32.distanceLength(sFVector3) <= this.btfg)) continue;
            list.add(k);
        }
    }
}

