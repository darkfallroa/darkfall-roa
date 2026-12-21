// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager$SFAIInventoryRequestType;
import spenefett.util.SFGUID;

class gcr {
    SFGUID Mb = null;
    SFAIInventoryManager$SFAIInventoryRequestType hdL = SFAIInventoryManager$SFAIInventoryRequestType.INVALID;

    gcr(SFGUID sFGUID, SFAIInventoryManager$SFAIInventoryRequestType sFAIInventoryManager$SFAIInventoryRequestType) {
        this.Mb = sFGUID;
        this.hdL = sFAIInventoryManager$SFAIInventoryRequestType;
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
        gcr gcr2 = (gcr)object;
        if (this.Mb == null ? gcr2.Mb != null : !this.Mb.equals(gcr2.Mb)) {
            return false;
        }
        return !(this.hdL == null ? gcr2.hdL != null : this.hdL != gcr2.hdL);
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.Mb == null ? 0 : this.Mb.hashCode());
        n3 = 31 * n3 + (this.hdL == null ? 0 : this.hdL.ordinal());
        return n3;
    }

    public String toString() {
        return null;
    }
}

