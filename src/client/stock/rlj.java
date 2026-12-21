// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import spenefett.util.SFGUID;

public class rlj {
    private boolean Enabled = false;
    private final Set cnsn = ner.rzl();

    public boolean isEnabled() {
        return this.Enabled;
    }

    public boolean aag(int n, SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return false;
        }
        switch (n) {
            case 1: {
                if (!bl || this.Enabled) {
                    return false;
                }
                this.Enabled = true;
                this.cnsn.clear();
                return true;
            }
            case 2: {
                if (!bl || !this.Enabled) {
                    return false;
                }
                this.Enabled = false;
                this.cnsn.clear();
                return true;
            }
            case 3: {
                return this.Enabled && this.cnsn.add(sFGUID);
            }
            case 4: {
                return this.Enabled && this.cnsn.remove(sFGUID);
            }
        }
        return false;
    }

    public boolean bvs(SFGUID sFGUID) {
        if (sFGUID != null) {
            this.cnsn.remove(sFGUID);
        }
        return this.Enabled;
    }

    public void reset() {
        this.Enabled = false;
        this.cnsn.clear();
    }

    public boolean bvt(SFGUID sFGUID) {
        return this.Enabled && sFGUID != null && !this.cnsn.contains(sFGUID);
    }

    public List abl(Collection collection) {
        ArrayList arrayList = ner.rzj();
        if (!this.Enabled || collection == null) {
            return arrayList;
        }
        for (SFGUID sFGUID : collection) {
            if (sFGUID == null || this.cnsn.contains(sFGUID)) continue;
            arrayList.add(sFGUID);
        }
        return arrayList;
    }
}

