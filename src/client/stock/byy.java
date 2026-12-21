// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class byy
extends byz {
    private byz nto;
    private byz ntp;

    public byy(SFGUID sFGUID) {
        super("Character", sFGUID, sFGUID, SFInventoryConstants$InventoryType.INVENTORY_NONE, null, SFInventoryConstants$InventoryType.INVENTORY_NONE);
    }

    public final byz ffm() {
        assert (this.Initialized);
        return this.nto;
    }

    public final byz ffn() {
        assert (this.Initialized);
        return this.ntp;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.nto = new byz("Backpack", this.MessageDelegator.kbu(), this.GUID, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK, this.GUID, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK);
        this.MessageDelegator.aaa(this.nto);
        SFGUID sFGUID = this.MessageDelegator.kbu();
        this.ntp = new byz("Character", sFGUID, sFGUID, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL, this.GUID, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL);
        this.MessageDelegator.aaa(this.ntp);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof fvo) {
            this.aaa((fvo)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aaa(fvo fvo2) {
        SFGUID sFGUID = fvo2.ili;
        if (sFGUID == this.getGUID()) {
            this.nto.ffo();
        } else if (sFGUID == this.ntp.getGUID()) {
            this.ntp.ffo();
        } else assert (false);
    }
}

