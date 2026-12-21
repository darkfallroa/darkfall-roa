// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

public class jvq
implements IPersistor {
    public final SFGuiDarkfall avzu;
    static final /* synthetic */ boolean avzv;

    public jvq(SFGuiDarkfall sFGuiDarkfall) {
        this.avzu = sFGuiDarkfall;
    }

    public jvn aab(SFPersistence sFPersistence, jvn jvn2) {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = (SFInventoryConstants$InventoryType)sFPersistence.persist("Type", jvn2 == null ? SFInventoryConstants$InventoryType.INVENTORY_NONE : jvn2.avzl);
        if (sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_NONE) {
            return null;
        }
        if (sFPersistence.isReading()) {
            jvn2 = new jvn(this.avzu, sFInventoryConstants$InventoryType);
        } else if (!avzv && jvn2 == null) {
            throw new AssertionError();
        }
        sFPersistence.persist("Factory", jvn2);
        return jvn2;
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aab(sFPersistence, (jvn)iPersistable);
    }

    static {
        avzv = !jvn.class.desiredAssertionStatus();
    }
}

