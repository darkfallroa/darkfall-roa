// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class cpj
extends hmr {
    private Map dSs = kvs.cgz();
    private Set dSt = kvs.cgA();
    private Set dSu = kvs.cgA();
    private Set dSv = kvs.cgA();

    @Override
    public void initialize() {
        super.initialize();
    }

    public boolean b(String string, String ... stringArray) {
        Set set = kvs.cgA();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            set.add(stringArray[i2]);
        }
        ldg ldg2 = new ldg(set, string);
        this.dSt.add(ldg2);
        Iterator iterator = ldg2.ckx();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            Set set2 = (Set)this.dSs.get(string2);
            if (set2 == null) {
                set2 = kvs.cgA();
                this.dSs.put(string2, set2);
            }
            set2.add(ldg2);
        }
        return true;
    }

    public final void f(String string, int n2, int n3) {
        assert (!this.dSv.contains(string));
        this.dSv.add(string);
        Set set = (Set)this.dSs.get(string);
        if (set == null) {
            return;
        }
        this.aiu();
    }

    public final void g(String string, int n2, int n3) {
        assert (this.dSv.contains(string));
        this.dSv.remove(string);
        Set set = (Set)this.dSs.get(string);
        if (set == null) {
            return;
        }
        this.aiu();
    }

    public final void a(String string, int n2, int n3, float f2) {
        ldg ldg2;
        Set set = (Set)this.dSs.get(string);
        if (set == null) {
            return;
        }
        Set set2 = kvs.cgA();
        set2.addAll(this.dSv);
        set2.add(string);
        Set set3 = kvs.cgA();
        while ((ldg2 = this.m(set2)) != null) {
            if (set2.contains(string)) continue;
            this.a(ldg2, f2);
            break;
        }
    }

    public final void b(String string, int n2, int n3, float f2) {
    }

    private final void aiu() {
        Object object;
        Set set = kvs.cgA();
        set.addAll(this.dSv);
        Set set2 = kvs.cgA();
        while ((object = this.m(set)) != null) {
            set2.add(object);
        }
        object = this.dSu.iterator();
        while (object.hasNext()) {
            ldg ldg2 = (ldg)object.next();
            if (set2.contains(ldg2)) continue;
            object.remove();
            this.b(ldg2);
        }
        for (ldg ldg3 : set2) {
            if (this.dSu.contains(ldg3)) continue;
            this.dSu.add(ldg3);
            this.a(ldg3);
        }
    }

    private ldg m(Set set) {
        int n2 = 0;
        ldg ldg2 = null;
        for (ldg ldg3 : this.dSt) {
            int n3;
            if (!ldg3.w(set) || (n3 = ldg3.ckw()) <= n2) continue;
            n2 = n3;
            ldg2 = ldg3;
        }
        if (ldg2 == null) {
            return null;
        }
        ldg2.x(set);
        return ldg2;
    }

    private final void a(ldg ldg2) {
        this.hIb.hPC.c(ldg2.kVu, true);
    }

    private final void b(ldg ldg2) {
        this.hIb.hPC.c(ldg2.kVu, false);
    }

    private final void a(ldg ldg2, float f2) {
        this.hIb.hPC.a(ldg2.kVu, f2);
    }
}

