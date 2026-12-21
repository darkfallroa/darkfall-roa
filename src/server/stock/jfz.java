// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class jfz {
    public SFGUID GUID = null;
    public int eqK = 0;
    public int eqJ = 1;
    public boolean jyI = false;
    public boolean jyJ = false;
    public boolean jyK = false;
    public boolean jyL = false;
    public List jyM = kvs.cgy();

    public boolean isLocked() {
        return this.jyJ || this.jyK;
    }

    public boolean bfI() {
        return this.GUID != null;
    }

    public boolean hV(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.GUID == null) {
            return false;
        }
        return this.GUID.equals(sFGUID);
    }

    public void reset() {
        this.GUID = null;
        this.eqK = 0;
        this.eqJ = 1;
        this.jyI = false;
        this.jyJ = false;
        this.jyK = false;
        this.jyL = false;
        this.jyM.clear();
    }
}

