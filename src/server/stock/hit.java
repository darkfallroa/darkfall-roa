// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hit
extends cmz {
    private lrp[] ilx = null;

    public final lrp[] bqL() {
        return this.ilx;
    }

    @Override
    public final void a(lrp lrp2) {
        assert (lrp2 != null);
        if (this.ilx == null) {
            this.ilx = new lrp[]{lrp2};
        } else {
            lrp[] lrpArray = new lrp[this.ilx.length + 1];
            System.arraycopy(this.ilx, 0, lrpArray, 0, this.ilx.length);
            lrpArray[this.ilx.length] = lrp2;
            this.ilx = lrpArray;
        }
    }

    @Override
    public final boolean Cu() {
        assert (this.ilx != null);
        int n2 = this.ilx.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.ilx[i2].lsQ) continue;
            return false;
        }
        return true;
    }

    public final boolean iU(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.ilx != null) {
            int n2 = this.ilx.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.ilx[i2].bp.equals(sFGUID)) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public final lrp bD(SFGUID sFGUID) {
        assert (this.ilx != null);
        assert (sFGUID != null);
        int n2 = this.ilx.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.ilx[i2].bp.equals(sFGUID)) continue;
            return this.ilx[i2];
        }
        return null;
    }

    @Override
    public final void bE(SFGUID sFGUID) {
        assert (this.ilx != null);
        assert (sFGUID != null);
        int n2 = this.ilx.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.ilx[i2].bp.equals(sFGUID)) continue;
            this.ilx[i2].lsQ = true;
            return;
        }
    }

    @Override
    public final void bF(SFGUID sFGUID) {
        assert (this.ilx != null);
        assert (sFGUID != null);
        int n2 = this.ilx.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.ilx[i2].bp.equals(sFGUID)) continue;
            this.zn(i2);
            return;
        }
    }

    private void zn(int n2) {
        assert (n2 >= 0);
        assert (n2 < this.ilx.length);
        if (this.ilx.length == 1) {
            this.ilx = null;
            return;
        }
        lrp[] lrpArray = new lrp[this.ilx.length - 1];
        int n3 = 0;
        int n4 = this.ilx.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            if (i2 == n2) continue;
            lrpArray[n3] = this.ilx[i2];
            ++n3;
        }
        this.ilx = lrpArray;
    }
}

