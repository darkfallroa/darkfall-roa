// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class ljb {
    List dli = ner.rzj();
    List bcfo = ner.rzj();
    List cxcx = ner.rzj();
    private kbr axfa;

    public ljb(kbr kbr2) {
        this.axfa = kbr2;
    }

    public void aaa(String string, ndk ndk2) {
        if (this.dli == null) {
            this.dli = new ArrayList();
        }
        if (this.bcfo == null) {
            this.bcfo = new ArrayList();
        }
        if (this.cxcx == null) {
            this.cxcx = new ArrayList();
        }
        this.dli.add(string);
        this.bcfo.add(ndk2);
        this.cxcx.add(Boolean.FALSE);
    }

    public void aab(String string, ndk ndk2) {
        this.aaa(string, ndk2);
        this.cxcx.set(this.cxcx.size() - 1, Boolean.TRUE);
    }

    public void pzv() {
        if (this.dli.isEmpty()) {
            return;
        }
        this.axfa.aaa(this.dli.toArray(new String[0]), this.bcfo.toArray(new ndk[0]));
        boolean[] blArray = new boolean[this.dli.size()];
        boolean bl = false;
        for (int i = 0; this.cxcx != null && i < blArray.length && i < this.cxcx.size(); ++i) {
            blArray[i] = this.cxcx != null && (Boolean)this.cxcx.get(i) != false;
            bl |= blArray[i];
        }
        if (bl && this.axfa.yot() != null) {
            this.axfa.yot().aar(blArray);
        }
    }

    public void cne() {
        if (this.bcfo != null) {
            this.bcfo.clear();
            this.bcfo = null;
        }
        if (this.dli != null) {
            this.dli.clear();
            this.dli = null;
        }
        this.cxcx = null;
    }
}

