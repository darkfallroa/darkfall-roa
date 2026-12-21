// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jvf
extends jux {
    private SFComponentInventory avyw;

    public SFComponentInventory ory() {
        if (this.avyw == null) {
            this.oru();
        }
        return this.avyw;
    }

    public jvf(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "INVENTORY_BACKPACK", sFGuiDarkfall.annr.amoe, sFGuiDarkfall.anpj, false, true, false, false, lll.bdck, true);
        this.aah(sFGuiDarkfall.mfz().aofz.aumr);
    }

    @Override
    protected SFComponentInventory oru() {
        this.avyw = new SFComponentInventory(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.amlx.anrf, this.ndc(), SFComponentInventory$PercentBarType.WEIGHT);
        return this.avyw;
    }

    @Override
    protected hus mfr() {
        SFComponentInventory sFComponentInventory = this.oru();
        SFPoint sFPoint = this.amlx.annr.anff;
        SFSize sFSize = this.avyf.aau(this.avyg.aorp.axdw.axud.piq());
        hum hum2 = new hum(this.amlx, null, sFPoint, sFSize, this.avyg, true, this.avyn, this.aomz.mls(), sFComponentInventory);
        return hum2;
    }

    @Override
    protected void bax(boolean bl) {
        ActionObservers$EVENT.BACKPACK.triggerEvent();
        super.bax(bl);
    }
}

