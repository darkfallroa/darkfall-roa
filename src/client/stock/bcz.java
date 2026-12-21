// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager$SFAIInventoryRequestType;
import spenefett.util.SFGUID;

public class bcz {
    public SFGUID ili = null;
    public SFAIInventoryManager$SFAIInventoryRequestType ilj = SFAIInventoryManager$SFAIInventoryRequestType.INVALID;

    public bcz(SFGUID sFGUID, SFAIInventoryManager$SFAIInventoryRequestType sFAIInventoryManager$SFAIInventoryRequestType) {
        this.ili = sFGUID;
        this.ilj = sFAIInventoryManager$SFAIInventoryRequestType;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        bcz bcz2 = (bcz)object;
        if (this.ili == null ? bcz2.ili != null : !this.ili.equals(bcz2.ili)) {
            return false;
        }
        return !(this.ilj == null ? bcz2.ilj != null : this.ilj != bcz2.ilj);
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.ili == null ? 0 : this.ili.hashCode());
        n2 = 31 * n2 + (this.ilj == null ? 0 : this.ilj.ordinal());
        return n2;
    }

    public String toString() {
        return null;
    }
}

