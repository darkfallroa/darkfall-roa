// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ajs
extends ajr {
    public boolean bek() {
        return true;
    }

    protected final void ahp(int n) {
        assert (n > 0);
        gwl gwl2 = (gwl)this.MessageDelegator.aap(11037, this.GUID, this.asi());
        gwl2.acom = true;
        gwl2.ajzs = n;
        this.MessageDelegator.abd(gwl2);
    }

    protected final void aac(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n > 0);
        gwv gwv2 = (gwv)this.MessageDelegator.aap(11013, this.GUID, net.boyz);
        gwv2.del = sFGUID;
        gwv2.akaf = true;
        gwv2.dho = sFGUID2;
        gwv2.ResourceType = n;
        this.MessageDelegator.abc(gwv2);
    }

    protected final void aem(SFGUID sFGUID) {
        assert (sFGUID != null);
        gyl gyl2 = (gyl)this.MessageDelegator.aap(11046, this.GUID, net.boyz);
        gyl2.del = sFGUID;
        this.MessageDelegator.abc(gyl2);
    }
}

