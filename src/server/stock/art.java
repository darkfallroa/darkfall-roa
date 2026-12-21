// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class art
extends cmz {
    private lrp aYT = null;

    public lrp Ct() {
        return this.aYT;
    }

    @Override
    public void a(lrp lrp2) {
        assert (this.aYT == null);
        assert (lrp2 != null);
        this.aYT = lrp2;
    }

    @Override
    public boolean Cu() {
        assert (this.aYT != null);
        return this.aYT.lsQ;
    }

    @Override
    public lrp bD(SFGUID sFGUID) {
        assert (this.aYT != null);
        assert (sFGUID != null);
        if (!this.aYT.bp.equals(sFGUID)) {
            return null;
        }
        return this.aYT;
    }

    @Override
    public void bE(SFGUID sFGUID) {
        assert (this.aYT != null);
        assert (sFGUID != null);
        if (!this.aYT.bp.equals(sFGUID)) {
            return;
        }
        this.aYT.lsQ = true;
    }

    @Override
    public void bF(SFGUID sFGUID) {
        assert (this.aYT != null);
        assert (sFGUID != null);
        if (!this.aYT.bp.equals(sFGUID)) {
            return;
        }
        this.aYT = null;
    }
}

