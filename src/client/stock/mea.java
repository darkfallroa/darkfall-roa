// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public class mea
extends mcz {
    protected Vector bjhm = new Vector();

    @Override
    public int qtc() {
        return 14;
    }

    public void aaa(gxh gxh2) {
        this.bjhm.add(gxh2);
    }

    public gxh qtu() {
        if (!this.bjhm.isEmpty()) {
            return (gxh)this.bjhm.remove(0);
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return this.bjhm.isEmpty();
    }
}

