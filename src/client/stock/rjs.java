// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class rjs {
    private final long cngc;
    private final int cngd;
    private final int cnge;
    private final List cngf = new ArrayList();

    public rjs(long l, int n, int n2) {
        this.cngc = l;
        this.cngd = n;
        this.cnge = n2;
    }

    public boolean aaa(String string, int n, long l) {
        if (string == null || n >= this.cngd || this.cngf.size() >= this.cnge) {
            return false;
        }
        this.cngf.add(new rjt(string, n, l + this.cngc));
        return true;
    }

    public List aef(long l) {
        ArrayList<rjt> arrayList = new ArrayList<rjt>();
        Iterator iterator = this.cngf.iterator();
        while (iterator.hasNext()) {
            rjt rjt2 = (rjt)iterator.next();
            if (rjt2.cngi > l) continue;
            arrayList.add(rjt2);
            iterator.remove();
        }
        return arrayList;
    }

    public int size() {
        return this.cngf.size();
    }

    public static boolean exw(int n) {
        switch (n) {
            case 1040: 
            case 1146: 
            case 1205: 
            case 1213: 
            case 2002: 
            case 2003: {
                return true;
            }
        }
        return false;
    }
}

