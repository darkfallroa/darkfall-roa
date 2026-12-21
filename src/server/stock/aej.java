// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class aej {
    private final String anh;

    public aej(String string) {
        this.anh = string;
    }

    public final void j(int n2, String string) {
        this.b(n2, string, 1);
    }

    public void b(int n2, String string, int n3) {
        dkh.c(n2, this.anh, string + "        " + kax.Gk(n3 + 2));
        if (n2 == 5) assert (kax.Gm(n2));
    }

    public final void debug(String string) {
        this.b(0, string, 1);
    }

    public final void error(String string) {
        this.b(5, string, 1);
    }

    public final void info(String string) {
        this.b(2, string, 1);
    }

    public final void a(Throwable throwable) {
        dkh.log(this.anh, throwable);
    }

    public final void do(int n2) {
        List list = kax.Gl(2);
        for (String string : list) {
            dkh.c(n2, this.anh, "    " + string);
        }
    }

    public final void bI(String string) {
        this.b(3, string, 1);
    }

    public final void verbose(String string) {
        this.b(1, string, 1);
    }

    public final void warning(String string) {
        this.b(4, string, 1);
    }

    public final void g(String string, int n2) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuffer.append(kax.Gk(i2 + 2));
            if (i2 >= n2 - 1) continue;
            stringBuffer.append("\n\t");
        }
        this.j(1, string + "   " + stringBuffer.toString());
    }

    public void bJ(String string) {
        this.g(string, 5);
    }
}

