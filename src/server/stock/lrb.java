// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFDimension;

public class lrb
extends gyr {
    private final List QT = new ArrayList();
    private final hvb QU;

    public lrb(int n2) {
        this(n2, new hvb());
    }

    private lrb(int n2, hvb hvb2) {
        super(n2, hvb2);
        this.QU = hvb2;
    }

    public final void clear() {
        this.QT.clear();
        this.nl();
        this.nm();
    }

    public final void G(String[] stringArray) {
        assert (stringArray.length == this.a(SFDimension.HORIZONTAL).getSize()) : stringArray.length;
        this.QT.add(stringArray);
        this.nl();
        this.nm();
    }

    public final void b(int n2, String[] stringArray) {
        assert (stringArray.length == this.a(SFDimension.HORIZONTAL).getSize()) : stringArray.length;
        assert (n2 >= 0) : n2;
        assert (n2 <= this.QT.size()) : n2;
        assert (false);
        this.QT.add(n2, stringArray);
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

    public final String[] LJ(int n2) {
        assert (n2 >= 0) : n2;
        assert (n2 < this.QT.size()) : n2;
        return (String[])this.QT.get(n2);
    }

    public String[] LK(int n2) {
        return (String[])this.QT.get(n2);
    }

    public boolean c(int n2, String[] stringArray) {
        assert (kax.bz(stringArray[n2]));
        return false;
    }

    public String a(String[] stringArray, int n2) {
        return stringArray[n2];
    }

    private void nl() {
        this.QU.AX(this.QT.size());
    }

    private void nm() {
        this.pw.aKM();
    }
}

