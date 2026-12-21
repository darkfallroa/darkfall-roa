// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class dsw
extends cgf {
    protected drk zcn = null;
    protected drj zco = null;
    protected boolean zcp = false;
    protected SFChatConstants$ChatNotificationType hcf = null;

    public final drk jnj() {
        return this.zcn;
    }

    public final void aaa(drk drk2) {
        this.zcn = drk2;
    }

    public final drj jnk() {
        return this.zco;
    }

    public final void aaa(drj drj2) {
        this.zco = drj2;
    }

    public final void jnl() {
        this.zcp = true;
    }

    public abstract SFMessageBase aso(boolean var1);

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (this.zcn != null);
        assert (this.zco != null);
        super.initialize();
        this.jnh();
    }

    protected final void bcu(SFGUID sFGUID) {
        assert (sFGUID != null);
        fwm fwm2 = (fwm)this.MessageDelegator.aap(7971, this.GUID, sFGUID);
        fwm2.acom = true;
        this.MessageDelegator.abd(fwm2);
    }

    protected final void aaa(SFGUID sFGUID, dsd dsd2) {
        assert (sFGUID != null);
        assert (dsd2 != null);
        assert (dsd2.GUID != null);
        assert (dsd2.odl != null);
        fvt fvt2 = (fvt)this.MessageDelegator.aap(7952, this.GUID, sFGUID);
        fvt2.aihv = new SFGUID[]{dsd2.GUID};
        fvt2.osj = new ngg[]{dsd2.odl};
        this.MessageDelegator.abd(fvt2);
    }

    protected final void ach(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        fvu fvu2 = (fvu)this.MessageDelegator.aap(7949, this.GUID, sFGUID);
        fvu2.acom = true;
        fvu2.aihv = new SFGUID[]{sFGUID2};
        this.MessageDelegator.abd(fvu2);
    }

    protected final void aab(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null && sFGUIDArray.length > 0);
        fvu fvu2 = (fvu)this.MessageDelegator.aap(7949, this.GUID, sFGUID);
        fvu2.acom = true;
        fvu2.aihv = sFGUIDArray;
        this.MessageDelegator.abd(fvu2);
    }

    protected final void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, int n3) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n > 0);
        assert (n2 > 0);
        assert (n3 > 0);
        fwd fwd2 = (fwd)this.MessageDelegator.aap(7988, this.GUID, sFGUID);
        fwd2.acom = true;
        fwd2.gpb = sFGUID2;
        fwd2.zbj = n;
        fwd2.zbk = n2;
        fwd2.gdu = n3;
        this.MessageDelegator.abd(fwd2);
    }

    protected final void aaa(SFGUID sFGUID, int[] nArray, int[] nArray2, boolean bl) {
        assert (sFGUID != null);
        assert (nArray != null);
        assert (nArray2 != null);
        fwq fwq2 = (fwq)this.MessageDelegator.aap(7964, this.GUID, sFGUID);
        fwq2.acom = true;
        fwq2.ResourceTypes = nArray;
        fwq2.ahtg = nArray2;
        fwq2.aikc = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fwq2.aikd = bl;
        this.MessageDelegator.abd(fwq2);
    }

    protected abstract void jnh();
}

