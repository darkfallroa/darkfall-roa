// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

public class krt
extends dbe {
    private boolean kJd;
    private float kJe;

    public krt(String string, kki kki2, gwx gwx2, clk clk2, clk clk3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, hbe hbe2, String string2) {
        super(string, kki2, gwx2, clk2, clk3, sFInventoryConstants$InventoryType, hbe2, string2);
    }

    public final float cfE() {
        assert (this.isConstructed());
        if (!this.kJd) {
            this.cfF();
        }
        return this.kJe;
    }

    @Override
    protected void aDA() {
        super.aDA();
        this.kJd = false;
    }

    private final void cfF() {
        assert (!this.kJd);
        Collection collection = this.arS();
        int n2 = 0;
        for (lqj lqj2 : collection) {
            if (!lqj2.hWb.c(aur.biL)) continue;
            clk clk2 = (clk)lqj2;
            n2 += clk2.eo();
        }
        this.kJe = n2;
        this.kJd = true;
    }
}

