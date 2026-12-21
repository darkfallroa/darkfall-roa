// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

public class lwl
implements IPersistor {
    public final bcs Ud;
    static final /* synthetic */ boolean s;

    public lwl(bcs bcs2) {
        this.Ud = bcs2;
    }

    public iyc b(SFPersistence sFPersistence, iyc iyc2) {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = (SFInventoryConstants$InventoryType)sFPersistence.persist("Type", iyc2 == null ? SFInventoryConstants$InventoryType.INVENTORY_NONE : iyc2.jlT);
        if (sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_NONE) {
            return null;
        }
        if (sFPersistence.isReading()) {
            iyc2 = new iyc(this.Ud, sFInventoryConstants$InventoryType);
        } else if (!s && iyc2 == null) {
            throw new AssertionError();
        }
        sFPersistence.persist("Factory", iyc2);
        return iyc2;
    }

    static {
        s = !iyc.class.desiredAssertionStatus();
    }
}

