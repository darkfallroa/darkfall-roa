// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class mcy
extends mcz {
    protected List ahy = ner.rzo();

    @Override
    public int qtc() {
        return 2;
    }

    public void aak(Object object) {
        if (!this.yug) {
            this.ahy.add(object);
        }
    }

    public Object qtd() {
        if (this.ahy.isEmpty()) {
            return null;
        }
        return this.ahy.remove(0);
    }

    @Override
    public boolean isEmpty() {
        return this.ahy.isEmpty();
    }
}

