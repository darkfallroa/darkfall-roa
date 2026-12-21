// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public final class rpw {
    private rrq cppi;
    private rrq cppj;
    private final Map cppk = new HashMap();
    private final Map cppl = new HashMap();

    public void aaa(rrq rrq2, rrq rrq3, Iterable iterable, rrr rrr2) {
        if (rrq2 == null) {
            this.clear();
            return;
        }
        if (!rrq2.equals(this.cppi) || (rrq3 == null ? this.cppj != null : !rrq3.equals(this.cppj))) {
            this.cppl.clear();
        }
        this.cppi = rrq2;
        this.cppj = rrq3;
        this.cppk.clear();
        if (iterable == null || rrr2 == null) {
            return;
        }
        for (rrk rrk2 : iterable) {
            rrq rrq4;
            if (rrk2 == null || !rrk2.cqhy || rrk2.ahvy == null || (rrq4 = rrr2.aaa(rrk2)) == null) continue;
            if (rrq4.equals(this.cppi)) {
                this.cppk.put(rrk2.ahvy, this.cppi);
                continue;
            }
            if (this.cppj == null || !rrq4.equals(this.cppj) || this.cppk.containsKey(rrk2.ahvy)) continue;
            this.cppk.put(rrk2.ahvy, this.cppj);
        }
        this.cppl.putAll(this.cppk);
    }

    public void clear() {
        this.cppi = null;
        this.cppj = null;
        this.cppk.clear();
        this.cppl.clear();
    }

    public boolean isActive() {
        return this.cppi != null;
    }

    public rrq bxc(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        rrq rrq2 = (rrq)this.cppk.get(sFGUID);
        return rrq2 != null ? rrq2 : (rrq)this.cppl.get(sFGUID);
    }

    public int xkz() {
        return this.cppl.size();
    }

    public rrq aaa(rrk rrk2, rrq rrq2, rrt rrt2) {
        boolean bl;
        rrt rrt3;
        if (this.cppi == null || rrk2 == null || !rrk2.cqhy) {
            return rrq2;
        }
        if (rrq2 != null && (rrq2.equals(this.cppi) || rrq2.equals(this.cppj))) {
            return rrq2;
        }
        rrt rrt4 = rrt3 = rrt2 == null ? rrt.cqjb : rrt2;
        if (rrq2 != null && rrt3.aan(rrq2)) {
            return rrq2;
        }
        rrq rrq3 = this.bxc(rrk2.ahvy);
        if (rrq3 != null) {
            return rrq3;
        }
        if (rrq2 == null) {
            return null;
        }
        boolean bl2 = rrt3.areAllied(rrq2, this.cppi);
        boolean bl3 = bl = this.cppj != null && rrt3.areAllied(rrq2, this.cppj);
        if (bl2 != bl) {
            return bl2 ? this.cppi : this.cppj;
        }
        return rrq2;
    }

    public String toString() {
        if (this.cppi == null) {
            return "battle sides: no fold";
        }
        return "battle sides: declarer " + String.valueOf(this.cppi) + ", owner " + String.valueOf(this.cppj) + ", parties live " + this.cppk.size() + " remembered " + this.cppl.size();
    }
}

