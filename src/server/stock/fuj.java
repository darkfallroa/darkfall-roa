// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFGUID;

public class fuj {
    private boolean gUs = false;
    private List gUt = kvs.Il(10);

    public boolean aWB() {
        return this.gUs;
    }

    public void jf(boolean bl2) {
        this.gUs = bl2;
    }

    public void a(fzl fzl2) {
        assert (!this.gUt.contains(fzl2)) : "SFAccessControlEntry already added: " + fzl2;
        this.gUt.add(fzl2);
        Collections.sort(this.gUt);
    }

    public boolean b(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        fzl fzl2 = null;
        for (int i2 = 0; i2 < this.gUt.size(); ++i2) {
            fzl2 = (fzl)this.gUt.get(i2);
            if (!fzl2.d(sFGUID, sFGUID2, n2)) continue;
            return fzl2.aZC();
        }
        return this.gUs;
    }

    public fzl c(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        fzl fzl2 = null;
        for (int i2 = 0; i2 < this.gUt.size(); ++i2) {
            fzl2 = (fzl)this.gUt.get(i2);
            if (!fzl2.d(sFGUID, sFGUID2, n2)) continue;
            return fzl2;
        }
        return null;
    }

    public void b(fzl fzl2) {
        assert (this.gUt.contains(fzl2)) : "Unable to remove SFAccessControlEntry: " + fzl2;
        this.gUt.remove(fzl2);
        Collections.sort(this.gUt);
    }

    public List aWC() {
        return this.gUt;
    }
}

