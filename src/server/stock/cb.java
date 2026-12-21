// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class cb
extends esw {
    protected iop de = null;
    protected cwv df = null;
    protected boolean dg = false;
    protected SFChatConstants$ChatNotificationType bG = null;

    public final iop aN() {
        return this.de;
    }

    public final void a(iop iop2) {
        this.de = iop2;
    }

    public final cwv aO() {
        return this.df;
    }

    public final void a(cwv cwv2) {
        this.df = cwv2;
    }

    public final void aP() {
        this.dg = true;
    }

    public abstract SFMessageBase a(boolean var1);

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (this.de != null);
        assert (this.df != null);
        super.initialize();
        this.f();
    }

    protected final void f(SFGUID sFGUID) {
        assert (sFGUID != null);
        ixp ixp2 = (ixp)this.MessageDelegator.a(7971, this.GUID, sFGUID);
        ixp2.jse = true;
        this.MessageDelegator.w(ixp2);
    }

    protected final void a(SFGUID sFGUID, lm lm2) {
        assert (sFGUID != null);
        assert (lm2 != null);
        assert (lm2.GUID != null);
        assert (lm2.rZ != null);
        fnm fnm2 = (fnm)this.MessageDelegator.a(7952, this.GUID, sFGUID);
        fnm2.ie = new SFGUID[]{lm2.GUID};
        fnm2.eJx = new ajo[]{lm2.rZ};
        this.MessageDelegator.w(fnm2);
    }

    protected final void a(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        vm vm2 = (vm)this.MessageDelegator.a(7949, this.GUID, sFGUID);
        vm2.jse = true;
        vm2.ie = new SFGUID[]{sFGUID2};
        this.MessageDelegator.w(vm2);
    }

    protected final void a(SFGUID sFGUID, SFGUID sFGUID2, int n2, int n3, int n4) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n2 > 0);
        assert (n3 > 0);
        assert (n4 > 0);
        acu acu2 = (acu)this.MessageDelegator.a(7988, this.GUID, sFGUID);
        acu2.jse = true;
        acu2.Mc = sFGUID2;
        acu2.ahH = n2;
        acu2.ahI = n3;
        acu2.ahJ = n4;
        this.MessageDelegator.w(acu2);
    }

    protected final void a(SFGUID sFGUID, int[] nArray, int[] nArray2, boolean bl2) {
        assert (sFGUID != null);
        assert (nArray != null);
        assert (nArray2 != null);
        fuk fuk2 = (fuk)this.MessageDelegator.a(7964, this.GUID, sFGUID);
        fuk2.jse = true;
        fuk2.ResourceTypes = nArray;
        fuk2.aMt = nArray2;
        fuk2.gUu = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fuk2.gUv = bl2;
        this.MessageDelegator.w(fuk2);
    }

    protected abstract void f();
}

