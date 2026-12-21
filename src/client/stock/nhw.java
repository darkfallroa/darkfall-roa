// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class nhw {
    private final String btjg;

    public nhw(String string) {
        this.btjg = string;
    }

    public final void acc(int n, String string) {
        this.aab(n, string, 1);
    }

    public void aab(int n, String string, int n2) {
        nhv.aav(n, this.btjg, string + "        " + nfe.dwr(n2 + 2));
        if (n == 5) assert (nfe.dwt(n));
    }

    public final void brm(String string) {
    }

    public final void brn(String string) {
        this.aab(0, string, 1);
    }

    public final void bro(String string) {
        this.aab(5, string, 1);
    }

    public final void brp(String string) {
        this.aab(2, string, 1);
    }

    public final void aac(Throwable throwable) {
        nhv.aad(this.btjg, throwable);
    }

    public final void dxq(int n) {
        List list = nfe.dws(2);
        for (String string : list) {
            nhv.aav(n, this.btjg, "    " + string);
        }
    }

    public final void brq(String string) {
        this.aab(3, string, 1);
    }

    public final void brr(String string) {
        this.aab(1, string, 1);
    }

    public final void brs(String string) {
        this.aab(4, string, 1);
    }

    public final void abm(String string, int n) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < n; ++i) {
            stringBuffer.append(nfe.dwr(i + 2));
            if (i >= n - 1) continue;
            stringBuffer.append("\n\t");
        }
        this.acc(1, string + "   " + stringBuffer.toString());
    }

    public void brt(String string) {
        this.abm(string, 5);
    }

    public boolean aae(Object object, String string) {
        return object == null;
    }

    public boolean aaa(String string, Object ... objectArray) {
        for (Object object : objectArray) {
            if (object != null) continue;
            return true;
        }
        return false;
    }

    public boolean aaf(boolean bl, String string) {
        if (bl) {
            this.bro(string);
        }
        return bl;
    }

    public boolean aag(boolean bl, String string) {
        if (!bl) {
            this.bro(string);
        }
        return bl;
    }
}

