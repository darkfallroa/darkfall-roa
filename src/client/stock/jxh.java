// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jxh
extends jux {
    public final SFInventoryConstants$InventoryType awcq = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_RUNE_BOOK;
    private huf aoeo;
    private String avzm;

    public jxh(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "RUNEBOOK", new SFSize(755, 464), sFGuiDarkfall.anoz, false, false, true, true, null, false);
    }

    @Override
    protected void orv() {
        this.aoeo = this.ndc().mlr();
        this.avzm = "Unknown";
        super.orv();
    }

    @Override
    protected SFComponentInventory oru() {
        return new ioo(this.amlx, null, SFPoint.ZERO, SFSize.btwg, new lbb(new nkh(696, 464, "gui/runebook/rune_book_page.dds", true, false), SFColorRGBA.COLORSHIFT_NEUTRAL), this.ndc(), new hpi(this));
    }

    public final void aab(huf huf2, String string) {
        this.aoeo = huf2;
        this.avzm = string;
    }

    public String osa() {
        return this.avzm;
    }

    public final huf osh() {
        htr htr2 = this.ndc();
        if (htr2 == null) {
            return this.aoeo;
        }
        return htr2.mlr();
    }
}

