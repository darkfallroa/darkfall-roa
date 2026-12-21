// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFGUID;

public class dya {
    private boolean aaml = false;
    private List aamm = ner.dwb(10);

    public boolean kdy() {
        return this.aaml;
    }

    public void ava(boolean bl) {
        this.aaml = bl;
    }

    public void aaa(dxz dxz2) {
        assert (!this.aamm.contains(dxz2)) : "SFAccessControlEntry already added: " + String.valueOf(dxz2);
        this.aamm.add(dxz2);
        Collections.sort(this.aamm);
    }

    public boolean aaj(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        dxz dxz2 = null;
        for (int i = 0; i < this.aamm.size(); ++i) {
            dxz2 = (dxz)this.aamm.get(i);
            if (!dxz2.aai(sFGUID, sFGUID2, n)) continue;
            return dxz2.kdx();
        }
        return this.aaml;
    }

    public dxz aak(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        dxz dxz2 = null;
        for (int i = 0; i < this.aamm.size(); ++i) {
            dxz2 = (dxz)this.aamm.get(i);
            if (!dxz2.aai(sFGUID, sFGUID2, n)) continue;
            return dxz2;
        }
        return null;
    }

    public void aab(dxz dxz2) {
        assert (this.aamm.contains(dxz2)) : "Unable to remove SFAccessControlEntry: " + String.valueOf(dxz2);
        this.aamm.remove(dxz2);
        Collections.sort(this.aamm);
    }

    public List kdz() {
        return this.aamm;
    }
}

