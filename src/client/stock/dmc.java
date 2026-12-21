// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dmc
extends dly {
    private dog xnq = null;

    public dog iyp() {
        return this.xnq;
    }

    @Override
    public void aae(dog dog2) {
        assert (this.xnq == null);
        assert (dog2 != null);
        this.xnq = dog2;
    }

    @Override
    public boolean iym() {
        assert (this.xnq != null);
        return this.xnq.xua;
    }

    @Override
    public dog bbs(SFGUID sFGUID) {
        assert (this.xnq != null);
        assert (sFGUID != null);
        if (!this.xnq.dho.equals(sFGUID)) {
            return null;
        }
        return this.xnq;
    }

    @Override
    public void bbt(SFGUID sFGUID) {
        assert (this.xnq != null);
        assert (sFGUID != null);
        if (!this.xnq.dho.equals(sFGUID)) {
            return;
        }
        this.xnq.xua = true;
    }

    @Override
    public void bbu(SFGUID sFGUID) {
        assert (this.xnq != null);
        assert (sFGUID != null);
        if (!this.xnq.dho.equals(sFGUID)) {
            return;
        }
        this.xnq = null;
    }
}

