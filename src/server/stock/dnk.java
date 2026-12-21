// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

public class dnk
extends ArrayList {
    public final dnk arB() {
        dnk dnk2 = (dnk)super.clone();
        for (int i2 = 0; i2 < this.size(); ++i2) {
            dnk2.set(i2, ((dnk)this.get(i2)).arB());
        }
        return dnk2;
    }

    public final int arC() {
        int n2 = 1;
        for (dnk dnk2 : this) {
            n2 += dnk2.arC();
        }
        return n2;
    }

    public final boolean a(dnk dnk2) {
        assert (dnk2 != null);
        if (dnk2 == this) {
            return true;
        }
        for (dnk dnk3 : this) {
            if (!dnk3.a(dnk2)) continue;
            return true;
        }
        return false;
    }

    public final boolean isLeaf() {
        return this.size() == 0;
    }

    public final int b(dnk dnk2) {
        assert (kax.bz(dnk2));
        assert (false);
        return 0;
    }

    public final void a(PrintStream printStream, String string) {
        assert (false);
        printStream.println(string + this.toString());
        for (dnk dnk2 : this) {
            dnk2.a(printStream, string + "    ");
        }
    }

    public final void dump(String string) {
        assert (false);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            PrintStream printStream = new PrintStream(fileOutputStream);
            this.a(printStream, "");
            fileOutputStream.close();
        }
        catch (Exception exception) {
            assert (false) : exception;
            return;
        }
    }

    @Override
    public String toString() {
        return null;
    }
}

