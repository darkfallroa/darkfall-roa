// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

class ixu
extends rb {
    private final ArrayList jlM = new ArrayList();
    private boolean jlN;

    private ixu() {
    }

    @Override
    public int getSize() {
        return this.jlM.size();
    }

    public final lbb Es(int n2) {
        return (lbb)this.jlM.get(n2);
    }

    public final lbb Et(int n2) {
        lbb lbb2;
        if (n2 < this.jlM.size()) {
            lbb2 = (lbb)this.jlM.get(n2);
        } else {
            lbb2 = new lbb(null);
            this.jlM.add(lbb2);
            this.jlN = true;
        }
        return lbb2;
    }

    public final lbb bLB() {
        lbb lbb2 = new lbb(null);
        this.jlM.add(lbb2);
        return lbb2;
    }

    public final void Eu(int n2) {
        while (this.jlM.size() > n2) {
            this.jlM.remove(this.jlM.size() - 1);
            this.jlN = true;
        }
        if (this.jlN) {
            this.LJ.aKM();
        }
        this.jlN = false;
    }

    public final int M(Object object) {
        if (object == null) {
            return this.jlM.size();
        }
        for (int i2 = 0; i2 < this.jlM.size(); ++i2) {
            if (((lbb)this.jlM.get((int)i2)).Lm != object) continue;
            return i2;
        }
        return -1;
    }

    /* synthetic */ ixu(lqs lqs2) {
        this();
    }
}

