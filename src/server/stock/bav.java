// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class bav {
    private kfi bth = null;
    private exv MessageDelegator = null;
    private Map bti = kvs.cgz();
    private Map btj = kvs.cgz();
    private Map btk = kvs.cgz();

    public bav(kfi kfi2, exv exv2) {
        this.bth = kfi2;
        this.MessageDelegator = exv2;
    }

    public void cleanUp() {
    }

    public void HH() {
        this.HI();
    }

    public void a(jfm jfm2, List list) {
        if (this.bti.containsKey(jfm2)) {
            assert (false);
            this.a(jfm2);
        }
        this.bti.put(jfm2, list);
        Map map2 = kvs.cgz();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            hjo hjo2 = (hjo)list.get(i2);
            if (!hjo2.brn()) continue;
            this.bth.y(hjo2.DY(), hjo2.getValue());
        }
        this.HI();
    }

    public void a(jfm jfm2) {
        List list = (List)this.bti.remove(jfm2);
        if (list == null) {
            return;
        }
        if (list.isEmpty()) {
            return;
        }
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            hjo hjo2 = (hjo)list.get(i2);
            if (!hjo2.brn()) continue;
            this.bth.x(hjo2.DY(), hjo2.getValue());
        }
        this.HI();
    }

    private void HI() {
        Object object;
        Object object2;
        this.btj.clear();
        this.btk.clear();
        for (Object object3 : this.bti.values()) {
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (hjo)object2.next();
                if (((hjo)object).brn()) continue;
                if (((hjo)object).bro()) {
                    this.a(this.btk, ((hjo)object).DY(), ((hjo)object).getValue());
                    continue;
                }
                this.a(this.btj, ((hjo)object).DY(), ((hjo)object).getValue());
            }
        }
        if (this.bth.aiv() != null) {
            Object object3;
            Object object4 = new int[this.btj.size()];
            object3 = new float[this.btj.size()];
            object2 = new int[this.btk.size()];
            object = new float[this.btk.size()];
            int n2 = 0;
            for (Map.Entry entry : this.btj.entrySet()) {
                object4[n2] = (Integer)entry.getKey();
                object3[n2] = ((Float)entry.getValue()).floatValue();
                ++n2;
            }
            n2 = 0;
            for (Map.Entry entry : this.btk.entrySet()) {
                object2[n2] = (Integer)entry.getKey();
                object[n2] = ((Float)entry.getValue()).floatValue();
                ++n2;
            }
            iew iew2 = (iew)this.MessageDelegator.a(18699, this.bth.getGUID(), this.bth.aiv());
            iew2.r(this.bth.getGUID());
            iew2.T((int[])object4);
            iew2.j((float[])object3);
            iew2.S((int[])object2);
            iew2.i((float[])object);
            iew2.BQ(2);
            this.MessageDelegator.w(iew2);
        }
    }

    private void a(Map map2, int n2, float f2) {
        if (map2.containsKey(n2)) {
            if (((Float)map2.get(n2)).floatValue() < f2) {
                map2.remove(n2);
                map2.put(n2, Float.valueOf(f2));
            }
        } else {
            map2.put(n2, Float.valueOf(f2));
        }
    }
}

