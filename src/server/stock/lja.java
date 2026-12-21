// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public class lja
extends kot {
    protected Vector bmE = new Vector();

    @Override
    public int fa() {
        return 14;
    }

    public void c(dst dst2) {
        this.bmE.add(dst2);
    }

    public dst cmv() {
        if (!this.bmE.isEmpty()) {
            return (dst)this.bmE.remove(0);
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return this.bmE.isEmpty();
    }
}

