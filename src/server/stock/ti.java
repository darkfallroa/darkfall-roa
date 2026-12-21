// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class ti
extends gyr {
    private final List QT = new ArrayList();
    private final hvb QU;

    public ti() {
        this(new hvb());
    }

    private ti(hvb hvb2) {
        super(1, hvb2);
        this.QU = hvb2;
    }

    public final void clear() {
        this.QT.clear();
        this.nl();
        this.nm();
    }

    public final void aV(String string) {
        this.QT.add(string);
        this.nl();
        this.nm();
    }

    public final void f(int n2, String string) {
        assert (n2 >= 0) : n2;
        assert (n2 <= this.QT.size()) : n2;
        assert (false);
        this.QT.add(n2, string);
        this.nl();
        this.nm();
    }

    public final void bY(int n2) {
        assert (n2 >= 0) : n2;
        assert (n2 < this.QT.size()) : n2;
        this.QT.remove(n2);
        this.nl();
        this.nm();
    }

    public final String bZ(int n2) {
        assert (n2 >= 0) : n2;
        assert (n2 < this.QT.size()) : n2;
        return (String)this.QT.get(n2);
    }

    public String ca(int n2) {
        return (String)this.QT.get(n2);
    }

    public boolean g(int n2, String string) {
        assert (kax.bz(string, new Integer(n2)));
        return false;
    }

    public String e(String string, int n2) {
        assert (n2 == 0);
        return string;
    }

    private void nl() {
        this.QU.AX(this.QT.size());
    }

    private void nm() {
        this.pw.aKM();
    }
}

