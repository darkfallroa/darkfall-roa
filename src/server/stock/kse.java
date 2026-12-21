// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class kse
extends arw {
    public boolean KB() {
        return true;
    }

    protected final void HT(int n2) {
        assert (n2 > 0);
        eac eac2 = (eac)this.MessageDelegator.a(11037, this.GUID, this.kP());
        eac2.jse = true;
        eac2.faw = n2;
        this.MessageDelegator.w(eac2);
    }

    protected final void h(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n2 > 0);
        fnx fnx2 = (fnx)this.MessageDelegator.a(11013, this.GUID, bvd.cVZ);
        fnx2.HV = sFGUID;
        fnx2.gjP = true;
        fnx2.bp = sFGUID2;
        fnx2.ResourceType = n2;
        this.MessageDelegator.d(fnx2);
    }

    protected final void kg(SFGUID sFGUID) {
        assert (sFGUID != null);
        lzm lzm2 = (lzm)this.MessageDelegator.a(11046, this.GUID, bvd.cVZ);
        lzm2.HV = sFGUID;
        this.MessageDelegator.d(lzm2);
    }
}

