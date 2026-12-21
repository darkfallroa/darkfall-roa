// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

public class dbe
extends eis {
    public final String Name;

    public dbe(String string, kki kki2, gwx gwx2, clk clk2, clk clk3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, hbe hbe2, String string2) {
        super(string, kki2, gwx2, null, clk2, clk3, sFInventoryConstants$InventoryType, hbe2, true);
        this.Name = string2;
    }

    @Override
    protected void c(lqj lqj2) {
        this.nk.a(this, lqj2);
        super.c(lqj2);
        lqj2.dispose();
    }
}

