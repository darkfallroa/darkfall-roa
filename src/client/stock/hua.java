// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

public class hua
extends htr {
    public final String aonf;

    public hua(String string, njj njj2, jon jon2, hsc hsc2, hsc hsc3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, nlg nlg2, String string2) {
        super(string, njj2, jon2, null, hsc2, hsc3, sFInventoryConstants$InventoryType, nlg2, true);
        this.aonf = string2;
    }

    @Override
    protected void aaf(hrv hrv2) {
        this.aolk.aaa(this, hrv2);
        super.aaf(hrv2);
        hrv2.mhs();
    }
}

