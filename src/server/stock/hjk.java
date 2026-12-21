// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class hjk {
    private int gcf = 0;
    private String[] gcg = new String[10];
    private Map gcb = kvs.cgJ();
    private Map imf = kvs.cgJ();

    public hjk() {
        for (int i2 = 0; i2 < 10; ++i2) {
            this.C(i2, "Category " + (i2 + 1));
        }
    }

    public void b(fgu fgu2) {
        this.a(fgu2.gcf, fgu2.gcg, fgu2.gch, fgu2.gci);
    }

    private void a(int n2, String[] stringArray, ixa[] ixaArray, wb[] wbArray) {
        int n3;
        this.gcf = n2;
        for (n3 = 0; n3 < 10; ++n3) {
            this.gcg[n3] = stringArray != null && n3 < stringArray.length && stringArray[n3] != null ? stringArray[n3] : "";
        }
        this.gcb.clear();
        if (ixaArray != null) {
            for (n3 = 0; n3 < ixaArray.length; ++n3) {
                this.e(ixaArray[n3]);
            }
        }
        this.imf.clear();
        if (wbArray != null) {
            for (n3 = 0; n3 < wbArray.length; ++n3) {
                this.B(wbArray[n3].ResourceName, wbArray[n3].UM);
            }
        }
    }

    public void a(kdo kdo2) {
        this.a(kdo2.gcf, kdo2.gcg, kdo2.gch, kdo2.gci);
    }

    public void b(kdo kdo2) {
        kdo2.gcg = this.brb();
        kdo2.gci = this.brc();
        kdo2.gch = this.brd();
        kdo2.gcf = this.gcf;
    }

    public boolean zq(int n2) {
        if (this.gcb.isEmpty()) {
            return false;
        }
        for (ixa ixa2 : this.gcb.values()) {
            if (ixa2.bLf().aF != n2 || ixa2.bLg() <= 0) continue;
            return true;
        }
        return false;
    }

    public boolean bra() {
        if (this.gcb.isEmpty()) {
            return false;
        }
        for (ixa ixa2 : this.gcb.values()) {
            if (ixa2.bLg() <= 0) continue;
            return true;
        }
        return false;
    }

    public String[] brb() {
        String[] stringArray = new String[this.gcg.length];
        System.arraycopy(this.gcg, 0, stringArray, 0, this.gcg.length);
        return stringArray;
    }

    public String zr(int n2) {
        if (n2 < 0 || n2 >= 10) {
            assert (false);
            return "";
        }
        if (this.gcg[n2] == null) {
            return "";
        }
        return this.gcg[n2];
    }

    public boolean C(int n2, String string) {
        if (n2 < 0 || n2 >= 10) {
            assert (false);
            return false;
        }
        if (string == null) {
            string = "";
        }
        if (string.length() > 50) {
            string = string.substring(0, 50);
        }
        if (this.zr(n2).equals(string)) {
            return false;
        }
        this.gcg[n2] = string;
        return true;
    }

    public wb[] brc() {
        return this.imf.values().toArray(new wb[this.imf.size()]);
    }

    public int lN(String string) {
        if (string == null) {
            assert (false);
            return 0;
        }
        if (hsj.bvJ().hv(string) == null) {
            assert (false);
            return 0;
        }
        wb wb2 = (wb)this.imf.get(string);
        if (wb2 == null) {
            return 0;
        }
        return wb2.UM;
    }

    public boolean B(String string, int n2) {
        wb wb2;
        if (string == null) {
            assert (false);
            return false;
        }
        if (hsj.bvJ().hv(string) == null) {
            assert (false);
            return false;
        }
        if (n2 != 0) {
            if (n2 < 0) {
                n2 = 0;
            }
            if (n2 > 100000000) {
                n2 = 100000000;
            }
        }
        if ((wb2 = (wb)this.imf.get(string)) == null ? n2 == 0 : n2 == wb2.UM) {
            return false;
        }
        if (n2 == 0) {
            this.imf.remove(string);
        } else {
            this.imf.put(string, new wb(string, n2));
        }
        return true;
    }

    public ixa[] brd() {
        ixa[] ixaArray = new ixa[this.gcb.size()];
        int n2 = 0;
        for (ixa ixa2 : this.gcb.values()) {
            ixaArray[n2++] = ixa2.bLe();
        }
        return ixaArray;
    }

    public ixa c(gzx gzx2) {
        if (gzx2 == null) {
            assert (false);
            return null;
        }
        if (!gzx2.isValid()) {
            assert (false);
            return null;
        }
        ixa ixa2 = (ixa)this.gcb.get(gzx2);
        return ixa2;
    }

    public boolean e(ixa ixa2) {
        if (ixa2 == null) {
            assert (false);
            return false;
        }
        if (!ixa2.bLf().isValid()) {
            assert (false);
            return false;
        }
        if (this.gcb.containsKey(ixa2.bLf())) {
            return false;
        }
        this.gcb.put(ixa2.bLf(), ixa2);
        return true;
    }

    public boolean d(gzx gzx2) {
        if (gzx2 == null) {
            assert (false);
            return false;
        }
        if (!gzx2.isValid()) {
            assert (false);
            return false;
        }
        return this.gcb.remove(gzx2) != null;
    }

    public boolean b(gzx gzx2, int n2, int n3) {
        ixa ixa2 = this.c(gzx2);
        if (ixa2 == null) {
            return false;
        }
        ixa2.En(n3);
        ixa2.aa(n2);
        return true;
    }

    public int bre() {
        return this.gcf;
    }

    public void zs(int n2) {
        this.gcf = n2;
    }

    public void zt(int n2) {
        this.gcf += n2;
    }
}

