// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class kmt
extends exf {
    private List cxk = null;
    private boolean kAR = false;
    private boolean dwQ = true;
    private SFGUID kAS = null;
    private int kAT = 0;

    public final boolean abl() {
        return this.dwQ;
    }

    public final void ef(boolean bl2) {
        if (this.dwQ == bl2) {
            return;
        }
        if (!bl2 || this.eDg == null) {
            this.dwQ = bl2;
            return;
        }
        assert (bl2);
        this.ccT();
        this.dwQ = true;
        this.eDg.b(this, this.getBooleanValue());
    }

    public SFGUID ccP() {
        return this.kAS;
    }

    public void lW(SFGUID sFGUID) {
        this.kAS = sFGUID;
    }

    public int ccQ() {
        return this.kAT;
    }

    public void HB(int n2) {
        this.kAT = n2;
    }

    @Override
    public final dsy FE() {
        kmt kmt2 = new kmt();
        this.b(kmt2);
        return kmt2;
    }

    @Override
    public final boolean getBooleanValue() {
        if (this.cxk != null) {
            return this.kAR;
        }
        return this.dYy;
    }

    public final boolean ccR() {
        return this.dYy;
    }

    public final void initialize() {
        this.kAR = this.dYy;
    }

    @Override
    public final void hL(boolean bl2) {
        if (this.dYy == bl2) {
            return;
        }
        if (this.eDg == null) {
            this.dYy = bl2;
            return;
        }
        boolean bl3 = this.dYy;
        this.dYy = bl2;
        if (this.cxk == null && this.dwQ) {
            this.eDg.b(this, bl3);
        }
    }

    public final void b(cfs cfs2) {
        assert (this.eDg != null);
        if (cfs2 == null) {
            dkh.c(5, "SFModifiableBooleanAttribute", "addModifier() Modifier is null for attribute '" + this.getName() + "'");
            return;
        }
        assert (cfs2.DY() == this.Type);
        if (this.cxk == null) {
            this.cxk = kvs.Il(1);
        }
        this.cxk.add(cfs2);
        if (this.Type == 1376) {
            this.kAS = null;
            this.kAT = 0;
        }
        this.ccT();
    }

    public final cfs lX(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFModifiableBooleanAttribute", "getModifier() ModifierGUID is null for attribute '" + this.getName() + "'");
            return null;
        }
        if (this.cxk != null) {
            int n2 = this.cxk.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                cfs cfs2 = (cfs)this.cxk.get(i2);
                if (!cfs2.getGUID().equals(sFGUID)) continue;
                return (cfs)this.cxk.get(i2);
            }
        }
        return null;
    }

    public final List Pa() {
        return this.cxk;
    }

    public final cfs lY(SFGUID sFGUID) {
        assert (this.eDg != null);
        if (sFGUID == null) {
            dkh.c(5, "SFModifiableBooleanAttribute", "removeModifier() ModifierGUID is null for attribute '" + this.getName() + "'");
            return null;
        }
        cfs cfs2 = null;
        if (this.cxk != null) {
            int n2 = this.cxk.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                cfs2 = (cfs)this.cxk.get(i2);
                if (!cfs2.getGUID().equals(sFGUID)) continue;
                this.cxk.remove(i2);
                this.ccT();
                break;
            }
            if (this.cxk.isEmpty()) {
                this.cxk = null;
            }
        }
        if (cfs2 == null) {
            dkh.c(5, "SFModifiableBooleanAttribute", "removeModifier() Could not find modifier " + sFGUID);
        }
        return cfs2;
    }

    private boolean ccS() {
        if (this.cxk == null) {
            return false;
        }
        int n2 = 0;
        int n3 = this.cxk.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            cfs cfs2 = (cfs)this.cxk.get(i2);
            if (cfs2.adh()) {
                ++n2;
                continue;
            }
            --n2;
        }
        if (n2 > 0) {
            return true;
        }
        if (n2 < 0) {
            return false;
        }
        return this.dYy;
    }

    private void ccT() {
        boolean bl2 = this.ccS();
        if (bl2 == this.kAR) {
            return;
        }
        boolean bl3 = this.kAR;
        this.kAR = bl2;
        if (this.dwQ) {
            this.eDg.b(this, bl3);
        }
    }
}

