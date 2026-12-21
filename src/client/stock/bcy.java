// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager;

public class bcy {
    long ilh;
    int aft;

    public bcy(SFAIInventoryManager sFAIInventoryManager, long l, int n) {
        this.ilh = l;
        this.aft = n;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof bcy)) {
            return false;
        }
        bcy bcy2 = (bcy)object;
        if (this.ilh != bcy2.ilh) {
            return false;
        }
        return this.aft == bcy2.aft;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (int)(this.ilh ^ this.ilh >>> 32);
        n2 = 31 * n2 + this.aft;
        return n2;
    }
}

