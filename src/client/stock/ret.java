// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;
import spenefett.util.SFGUID;

public class ret {
    public static final double cmfc = 5.0;
    public static final double cmfd = 300.0;
    private SFGUID cmfe;
    private int cief;
    private boolean ypm;
    private boolean Finished;
    private boolean cmff;
    private double cmfg;
    private double cmfh;
    private SFGUID cmfi;
    private final Set cmfj = new HashSet();
    private final Set cmfk = new HashSet();
    private final Set cmfl = new HashSet();

    public void aaa(SFGUID sFGUID, int n, SFGUID[] sFGUIDArray, SFGUID sFGUID2) {
        this.cmfe = sFGUID;
        this.cmfi = sFGUID2;
        this.cief = n;
        this.ypm = false;
        this.Finished = false;
        this.cmff = false;
        this.cmfg = 0.0;
        this.cmfh = 0.0;
        this.cmfj.clear();
        this.cmfk.clear();
        this.cmfl.clear();
        if (sFGUIDArray != null) {
            for (SFGUID sFGUID3 : sFGUIDArray) {
                if (sFGUID3 == null) continue;
                this.cmfj.add(sFGUID3);
            }
        }
    }

    public boolean adk(SFGUID sFGUID, int n) {
        return this.cmfe != null && this.cmfe.equals(sFGUID) && this.cief == n;
    }

    public void bmb() {
        this.ypm = true;
    }

    public void fdo() {
        this.Finished = true;
    }

    public void wnd() {
        this.cmff = false;
        this.cmfg = 0.0;
        this.cmfh = 0.0;
    }

    public void buj(SFGUID sFGUID) {
        this.cmfk.add(sFGUID);
    }

    public void buk(SFGUID sFGUID) {
        this.cmfk.add(sFGUID);
        this.cmfl.add(sFGUID);
    }

    public int wne() {
        return this.cief;
    }

    public boolean bul(SFGUID sFGUID) {
        return this.cmfj.contains(sFGUID);
    }

    public SFGUID[] wnf() {
        HashSet hashSet = new HashSet(this.cmfj);
        hashSet.removeAll(this.cmfl);
        return hashSet.toArray(new SFGUID[hashSet.size()]);
    }

    public boolean isActive() {
        return this.ypm && !this.Finished;
    }

    public boolean cyn() {
        return this.Finished;
    }

    public static float acj(float f, float f2) {
        return f2 < 0.0f && f + f2 <= 0.0f ? 1.0f - f : f2;
    }

    public boolean eva() {
        return this.cmff;
    }

    public boolean alt(double d) {
        if (!this.isActive() || this.cmff) {
            return false;
        }
        this.cmff = true;
        this.cmfg = d + 5.0;
        this.cmfh = d + 300.0;
        return true;
    }

    public boolean alu(double d) {
        return this.cmff && d < this.cmfh && (!this.Finished || d < this.cmfg);
    }

    public boolean alv(double d) {
        return this.cmff && d < this.cmfg;
    }

    public boolean aaa(SFGUID sFGUID, azk azk2) {
        return this.isActive() && !this.cmff && this.bul(sFGUID) && azk2 != null && azk2.chd() && !azk2.wnc() && this.adk(azk2.hft, azk2.cief) && sFGUID.equals(azk2.hfu) && !this.cmfk.contains(sFGUID);
    }

    public boolean aaa(SFGUID sFGUID, azk azk2, boolean bl, double d) {
        if (this.cmfi != null && this.cmfi.equals(sFGUID) && (azk2 == null || azk2.cief == 0)) {
            return false;
        }
        if (!this.bul(sFGUID)) {
            return false;
        }
        if (bl && this.alu(d)) {
            return true;
        }
        if (this.cmfl.contains(sFGUID) && (azk2 == null || azk2.cief == 0)) {
            return false;
        }
        if (this.isActive() && this.cmfk.contains(sFGUID)) {
            return true;
        }
        if (this.isActive() && this.cmff) {
            return true;
        }
        if (azk2 != null && this.cmfe != null && this.cmfe.equals(azk2.hft) && azk2.cief > 0 && (azk2.cief != this.cief || this.Finished)) {
            return true;
        }
        return bl && !this.Finished && !this.aaa(sFGUID, azk2);
    }
}

