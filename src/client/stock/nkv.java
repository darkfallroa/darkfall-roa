// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

public class nkv
extends ArrayList {
    public final nkv slm() {
        nkv nkv2 = (nkv)super.clone();
        for (int i = 0; i < this.size(); ++i) {
            nkv2.set(i, ((nkv)this.get(i)).slm());
        }
        return nkv2;
    }

    public final int sln() {
        int n = 1;
        for (nkv nkv2 : this) {
            n += nkv2.sln();
        }
        return n;
    }

    public final boolean aaa(nkv nkv2) {
        assert (nkv2 != null);
        if (nkv2 == this) {
            return true;
        }
        for (nkv nkv3 : this) {
            if (!nkv3.aaa(nkv2)) continue;
            return true;
        }
        return false;
    }

    public final boolean slo() {
        return this.size() == 0;
    }

    public final int aab(nkv nkv2) {
        assert (nfe.ahn(nkv2));
        assert (false);
        return 0;
    }

    public final void aaa(PrintStream printStream, String string) {
        assert (false);
        printStream.println(string + this.toString());
        for (nkv nkv2 : this) {
            nkv2.aaa(printStream, string + "    ");
        }
    }

    public final void btc(String string) {
        assert (false);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            PrintStream printStream = new PrintStream(fileOutputStream);
            this.aaa(printStream, "");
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

    @Override
    public /* synthetic */ Object clone() {
        return this.slm();
    }
}

