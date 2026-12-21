// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cvy {
    private int ResourceType;
    private int rzi = -1;
    private String AttachPointName;
    private List rzj = ner.rzj();

    public void bkk(int n) {
        this.rzj.add(n);
    }

    public final int hka() {
        return this.ResourceType;
    }

    public final void bkl(int n) {
        this.ResourceType = n;
    }

    public final int hkb() {
        return this.rzi;
    }

    public final void bkm(int n) {
        this.rzi = n;
    }

    public final String hkc() {
        return this.AttachPointName;
    }

    public final void aoy(String string) {
        this.AttachPointName = string;
    }

    public final List hkd() {
        return this.rzj;
    }

    public final void acl(List list) {
        this.rzj = list;
    }
}

