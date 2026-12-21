// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jvr
extends jux {
    public jvr(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "INVENTORY_PAPERDOLL", new SFSize(555, 700), sFGuiDarkfall.anoz, false, true, false, false, lll.bddc, false);
        this.aah(this.amlx.mfz().aofz.aums);
    }

    @Override
    protected boolean yog() {
        return false;
    }

    public final iok osb() {
        return (iok)this.mfl().pcu();
    }

    @Override
    protected SFComponentInventory oru() {
        return new iok(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.amlx.anrg, this.ndc(), (ndk)new hpi((hpd)this));
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers.EVENT.PAPERDOLL.triggerEvent();
    }
}

