// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

public class htz
extends hua {
    private boolean aonb;
    private long aonc;
    private float aond;

    public htz(String string, njj njj2, jon jon2, hsc hsc2, hsc hsc3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, nlg nlg2, String string2) {
        super(string, njj2, jon2, hsc2, hsc3, sFInventoryConstants$InventoryType, nlg2, string2);
    }

    public final float mng() {
        assert (this.mlp());
        if (!this.aonb) {
            this.mnh();
        }
        return this.aond;
    }

    @Override
    protected void mmx() {
        super.mmx();
        this.aonb = false;
    }

    private final void mnh() {
        assert (!this.aonb);
        Collection collection = this.mmo();
        int n = 0;
        for (hrv hrv2 : collection) {
            if (!hrv2.aobs.aab(hry.aocj)) continue;
            hsc hsc2 = (hsc)hrv2;
            n += hsc2.mjz();
        }
        this.aond = n;
        this.aonb = true;
    }
}

