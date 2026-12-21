// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gyg
extends ipk {
    private ipk hNw;
    private ipk hNx;

    public gyg(SFGUID sFGUID) {
        super("Character", sFGUID, sFGUID, SFInventoryConstants$InventoryType.INVENTORY_NONE, null, SFInventoryConstants$InventoryType.INVENTORY_NONE);
    }

    public final ipk blK() {
        assert (this.Initialized);
        return this.hNw;
    }

    public final ipk blL() {
        assert (this.Initialized);
        return this.hNx;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hNw = new ipk("Backpack", this.MessageDelegator.DT(), this.GUID, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK, this.GUID, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK);
        this.MessageDelegator.a(this.hNw);
        SFGUID sFGUID = this.MessageDelegator.DT();
        this.hNx = new ipk("Paperdoll", sFGUID, sFGUID, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL, this.GUID, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL);
        this.MessageDelegator.a(this.hNx);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof fdz) {
            this.a((fdz)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void a(fdz fdz2) {
        SFGUID sFGUID = fdz2.Mb;
        if (sFGUID == this.getGUID()) {
            this.hNw.activate();
        } else if (sFGUID == this.hNx.getGUID()) {
            this.hNx.activate();
        } else assert (false);
    }
}

