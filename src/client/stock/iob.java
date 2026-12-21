// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iob
extends kvo {
    private final String arfo;
    final /* synthetic */ SFComponentInventoryEnchantingNew arfp;

    public iob(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, String string2) {
        this.arfp = sFComponentInventoryEnchantingNew;
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, nkh2);
        this.arfo = string2;
    }

    @Override
    public void mug() {
        super.mug();
        this.arfp.bbb(this.arfo);
    }

    @Override
    public void muh() {
        super.muh();
        this.arfp.neg();
    }
}

